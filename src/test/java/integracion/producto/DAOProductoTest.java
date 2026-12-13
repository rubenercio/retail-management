package integracion.producto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import integracion.cliente.ClienteDAO;
import integracion.empleado.EmpleadoDAO;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.marca.MarcaDAO;
import integracion.proveedor.ProveedorDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import integracion.venta.VentaDAO;
import negocio.venta.TVenta;
import negocio.venta.TLineaVentaProducto;
import negocio.marca.TMarca;
import negocio.empleado.TEmpleado;
import negocio.cliente.TCliente;
import negocio.proveedor.TProveedor;
import negocio.producto.TProducto;

public class DAOProductoTest {
	private ProductoDAO productoDAO;
    private TransactionManager transactionManager;
    private FactoriaDAO factoriaDAO;
    private Transaction transaction;
    private TProducto tProducto;
    
    @Before
    public void setUp() {
    	transactionManager = TransactionManager.getInstance();
    	transaction = transactionManager.createTransaction();
		if (transaction == null)
			transaction = transactionManager.getTransaction();
		transaction.start();
    	
        this.factoriaDAO = FactoriaDAO.getInstancia();
        this.productoDAO = this.factoriaDAO.creaProductoDAO();
        MarcaDAO marcaDAO = this.factoriaDAO.crearMarcaDAO();
        
        TMarca tMarca = new TMarca("Marca Test");
        int idMarca = marcaDAO.altaMarca(tMarca);
        
        this.tProducto = new TProducto("Test Producto", 50.0, 100, idMarca);
    }

    @After
    public void tearDown() {
        this.transaction.rollback();
    }

    @Test
    public void altaProductoOK() {
        assertTrue(this.productoDAO.altaProducto(this.tProducto) > 0);
    }
    
    @Test
    public void bajaProductoOK() {
        int id = this.productoDAO.altaProducto(this.tProducto);
        assertTrue(this.productoDAO.bajaProducto(id) > 0);
    }

    @Test
    public void bajaProductoKO() {
        assertTrue(this.productoDAO.bajaProducto(-1) < 0);
    }
    
    @Test
    public void modificarProductoOK() {
        int idProducto = this.productoDAO.altaProducto(this.tProducto);
        TProducto producto = this.productoDAO.mostrarProducto(idProducto);
        producto.setPrecio(2.00);
        assertTrue(this.productoDAO.modificarProducto(producto) > 0);
    }

    @Test
    public void modificarProductoKO() {
        this.tProducto.setIdProducto(-1);
        assertTrue(this.productoDAO.modificarProducto(this.tProducto) < 0);
    }
    
    @Test
    public void modificarStockOK() {
        int idProducto = this.productoDAO.altaProducto(this.tProducto);
        
        //incrementar stock
        assertTrue(this.productoDAO.modificarStock(idProducto, 10, false) > 0);
        TProducto productoActualizado = this.productoDAO.mostrarProducto(idProducto);
        assertEquals(110, productoActualizado.getStock());
        
        //decrementar stock
        assertTrue(this.productoDAO.modificarStock(idProducto, 20, true) > 0);
        productoActualizado = this.productoDAO.mostrarProducto(idProducto);
        assertEquals(90, productoActualizado.getStock());
    }
    
    @Test
    public void modificarStockKO() {
        assertTrue(this.productoDAO.modificarStock(-1, 10, false) < 0);
    }

    @Test
    public void mostrarProductoOK() {
        int idProducto = this.productoDAO.altaProducto(this.tProducto);
        assertNotNull(this.productoDAO.mostrarProducto(idProducto));
    }

    @Test
    public void mostrarProductoKO() {
        TProducto tp = this.productoDAO.mostrarProducto(-1);
        assertTrue(tp == null);
    }

    @Test
    public void listarProductoOK() {
        this.productoDAO.altaProducto(this.tProducto);
        List<TProducto> res = this.productoDAO.listarProductos();
        assertTrue(res != null && res.size() >= 1);
    }

    @Test
    public void listarProductoKO() {
        assertTrue(this.productoDAO.listarProductos().size() == 0);
    }

    @Test
    public void listarProductosPorMarcaOK() {
        int idProducto = this.productoDAO.altaProducto(this.tProducto);
        List<TProducto> productos = this.productoDAO.listarProductosPorMarca(this.tProducto.getIdMarca());
        assertNotNull(productos);
        assertTrue(productos.stream().anyMatch(p -> p.getIdProducto() == idProducto));
    }

    @Test
    public void listarProductosPorMarcaKO() {
        List<TProducto> productos = this.productoDAO.listarProductosPorMarca(-1);
        assertTrue(productos.isEmpty());
    }

    @Test
    public void listarProductosPorProveedorOK() {
    	int idProducto = this.productoDAO.altaProducto(this.tProducto);
    	
    	ProveedorDAO proveedorDAO = this.factoriaDAO.crearProveedorDAO();
        TProveedor tProveedor = new TProveedor("Test Proveedor", "B12345678", "666777888");
        int idProveedor = proveedorDAO.altaProveedor(tProveedor);
    	
    	List<TProducto> productos = this.productoDAO.listarProductosPorProveedor(idProveedor);
        assertNotNull(productos);
        assertTrue(productos.stream().anyMatch(p -> p.getIdProducto() == idProducto));
    }

    @Test
    public void listarProductosPorProveedorKO() {
        List<TProducto> productos = this.productoDAO.listarProductosPorProveedor(-1);
        assertTrue(productos.isEmpty());
    }

    public void mostrarProductosPorVentaOK() throws SQLException {
        int idProducto = this.productoDAO.altaProducto(this.tProducto);
        
        EmpleadoDAO empleadoDAO = this.factoriaDAO.crearEmpleadoDAO();
        TEmpleado tEmpleado = new TEmpleado("I55566678", "Test Empleado", 4000);
        int idEmpleado = empleadoDAO.altaEmpleado(tEmpleado);
        
        ClienteDAO clienteDAO = this.factoriaDAO.crearClienteDAO();
        TCliente tCliente = new TCliente("TestCliente@gmail.com", true);
        int idCliente = clienteDAO.altaCliente(tCliente);    
        
        VentaDAO ventaDAO = this.factoriaDAO.crearVentaDAO();
        TVenta tVenta = new TVenta(new Date(), idCliente, idEmpleado);
        int idVenta = ventaDAO.crearVenta(tVenta);
        
        TLineaVentaProducto tLineaVentaProducto = new TLineaVentaProducto(idVenta, idProducto);
        int idLineaVentaProducto = ventaDAO.cerrarVenta(tLineaVentaProducto);
        
        List<TLineaVentaProducto> productos = this.productoDAO.mostrarProductosPorVentaLinea(idLineaVentaProducto);
        assertNotNull(productos);
        assertFalse(productos.isEmpty());
        assertTrue(productos.stream().anyMatch(p -> p.getIdProducto() == idProducto));
    }

    @Test
    public void mostrarProductosPorVentaKO() {
        List<TProducto> productos = this.productoDAO.mostrarProductosPorVenta(-1);
        assertTrue(productos.isEmpty());
    }
    
    public void desvincularProductoVentaOK() throws SQLException {
    	int idProducto = this.productoDAO.altaProducto(this.tProducto);
        
        EmpleadoDAO empleadoDAO = this.factoriaDAO.crearEmpleadoDAO();
        TEmpleado tEmpleado = new TEmpleado("I55566678", "Test Empleado", 4000);
        int idEmpleado = empleadoDAO.altaEmpleado(tEmpleado);
        
        ClienteDAO clienteDAO = this.factoriaDAO.crearClienteDAO();
        TCliente tCliente = new TCliente("TestCliente@gmail.com", true);
        int idCliente = clienteDAO.altaCliente(tCliente);    
        
        VentaDAO ventaDAO = this.factoriaDAO.crearVentaDAO();
        TVenta tVenta = new TVenta(new Date(), idCliente, idEmpleado);
        int idVenta = ventaDAO.crearVenta(tVenta);
        
        // Crear línea de venta y cerrar venta
        TLineaVentaProducto tLineaVentaProducto = new TLineaVentaProducto(idVenta, idProducto);
        ventaDAO.cerrarVenta(tLineaVentaProducto);

        // Verificar la desvinculación
        int stockInicial = this.productoDAO.mostrarProducto(idProducto).getStock();
        int result = this.productoDAO.desvincularProductoVenta(idVenta, idProducto, 2);
        assertTrue(result > 0);
        
        // Verificar que el stock se actualizó
        TProducto productoActualizado = this.productoDAO.mostrarProducto(idProducto);
        assertEquals(stockInicial + 2, productoActualizado.getStock());
        
        // Verificar que la línea ya no existe
        List<TLineaVentaProducto> lineasRecuperadas = this.productoDAO.mostrarProductosPorVentaLinea(idVenta);
        assertTrue(lineasRecuperadas.stream().noneMatch(l -> l.getIdProducto() == idProducto));
    }

    @Test
    public void desvincularProductoVentaKO() {
        assertTrue(this.productoDAO.desvincularProductoVenta(-1, -1, 1) < 0);
    }
    
}