package integracion.venta;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.sql.SQLException;
import java.util.List;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import integracion.venta.VentaDAO;
import integracion.cliente.ClienteDAO;
import integracion.empleado.EmpleadoDAO;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.marca.MarcaDAO;
import integracion.producto.ProductoDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.venta.TVenta;
import negocio.cliente.TCliente;
import negocio.cliente.TClienteParticular;
import negocio.empleado.TEmpleado;
import negocio.empleado.TEmpleadoTiempoCompleto;
import negocio.marca.TMarca;
import negocio.producto.TProducto;
import negocio.venta.TLineaVentaProducto;

public class DAOVentaTest {
	private VentaDAO ventaDAO;
	private MarcaDAO marcaDAO;
	private ProductoDAO productoDAO;
	private EmpleadoDAO empleadoDAO;
	private ClienteDAO clienteDAO;
	private TransactionManager transactionManager;
	private FactoriaDAO factoriaDAO;
	private Transaction transaction;
	private TCliente tCliente;
	private TProducto tProducto;
	private TEmpleado tEmpleado;
	private TMarca tMarca;
	private TVenta tVenta;
	private int idMarca;
	private int idProducto;
	private int idEmpleado;
	private int idCliente;
	private TLineaVentaProducto tLineaVentaProducto;
	
	@Before
	public void setUp() throws SQLException {
	    this.factoriaDAO = FactoriaDAO.getInstancia();
	    this.ventaDAO = this.factoriaDAO.crearVentaDAO();
	    this.productoDAO = this.factoriaDAO.creaProductoDAO();
	    this.marcaDAO = this.factoriaDAO.crearMarcaDAO();
	    this.clienteDAO = this.factoriaDAO.crearClienteDAO();
	    this.empleadoDAO = this.factoriaDAO.crearEmpleadoDAO();

	    this.transactionManager = TransactionManager.getInstance();
	    this.transaction = this.transactionManager.createTransaction();
	    
	    this.transaction.start(); 

	    this.tVenta = new TVenta(new java.sql.Date(System.currentTimeMillis()), 15.5, 1, 1);
	    this.tLineaVentaProducto = new TLineaVentaProducto(1, 1, 15, 3.5);
	    
	    this.tMarca = new TMarca("Juver");
	    this.idMarca = this.marcaDAO.altaMarca(tMarca);
	    assertTrue("Marca no se insertó correctamente", idMarca > 0);
	    
	    this.tProducto = new TProducto("Zumo de naranja", 2, 3000, this.idMarca);        
	    this.idProducto = this.productoDAO.altaProducto(this.tProducto);
	    assertTrue("Producto no se insertó correctamente", idProducto > 0);

	    this.tEmpleado = new TEmpleadoTiempoCompleto("12345678A", "Marcos", 123.5, 4);        
	    this.idEmpleado = this.empleadoDAO.altaEmpleado(this.tEmpleado);
	    assertTrue("Empleado no se insertó correctamente", idEmpleado > 0);

	    this.tCliente = new TClienteParticular("Jacinto@gmail.com", true, "Jacinto");        
	    this.idCliente = this.clienteDAO.altaCliente(this.tCliente);
	    assertTrue("Cliente no se insertó correctamente", idCliente > 0);

	    this.tVenta.setIdCliente(this.idCliente);
	    this.tVenta.setIdEmpleado(this.idEmpleado);
	    this.tLineaVentaProducto.setIdProducto(this.idProducto);
	}

	@After
	public void tearDown() {
		this.transaction.rollback();
	}
	
	@Test
	public void crearVentaOK() {
		try {
			assertTrue(this.ventaDAO.crearVenta(tVenta) > 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void cerrarVentaOK() {
		try {
			int idVenta = this.ventaDAO.crearVenta(tVenta);
			tLineaVentaProducto.setIdVenta(idVenta);
			assertTrue(this.ventaDAO.cerrarVenta(tLineaVentaProducto) > 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Test
	public void mostrarOK() {
		
		try {
			int id = this.ventaDAO.crearVenta(tVenta);			
			assertNotNull(this.ventaDAO.mostrarVenta(id));

		} catch (SQLException e) {
			e.printStackTrace();
		}
		

	}

	@Test
	public void mostrarKO() {
		TVenta tVenta;
		try {
			tVenta = this.ventaDAO.mostrarVenta(-1);
			assertTrue(tVenta == null);

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Test
	public void listarOK() {
		
		try {
			int id = this.ventaDAO.crearVenta(tVenta);
			tLineaVentaProducto.setIdVenta(id);
			this.ventaDAO.cerrarVenta(tLineaVentaProducto);

			List<TVenta> resVenta = this.ventaDAO.listarVentas();
			assertTrue(resVenta != null && resVenta.size() == 1);

			List<TVenta> resEmpleado = this.ventaDAO.listarVentasPorEmpleado(tVenta.getIdEmpleado());
			assertTrue(resEmpleado != null && resEmpleado.size() == 1);
			
			List<TVenta> resCliente = this.ventaDAO.listarVentasPorCliente(tVenta.getIdCliente());
			assertTrue(resCliente != null && resCliente.size() == 1);
			
			List<TLineaVentaProducto> resLinea = this.ventaDAO.listarLineasVentaProducto(id);
			assertTrue(resLinea != null && resLinea.size() == 1);
			

		} catch (SQLException e) {
			e.printStackTrace();
		}
		
	}
	@Test
	public void listarKO() {
		try {
			assertTrue(this.ventaDAO.listarVentas().size() == 0);
			assertTrue(this.ventaDAO.listarVentasPorEmpleado(1).size() == 0);
			assertTrue(this.ventaDAO.listarVentasPorCliente(1).size() == 0);
			assertTrue(this.ventaDAO.listarLineasVentaProducto(1).size() == 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	@Test
	public void modificarOK() {
		int idParticular;
		try {
			idParticular = this.ventaDAO.crearVenta(tVenta);
			TVenta venta= this.ventaDAO.mostrarVenta(idParticular);
			assertTrue(this.ventaDAO.modificarVenta(venta) > 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}
	@Test
	public void modificarKO() {
		this.tVenta.setId(-1);
		try {
			assertTrue(this.ventaDAO.modificarVenta(tVenta) < 0);
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

}


