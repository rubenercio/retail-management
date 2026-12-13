package integracion.proveedor;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.sql.SQLException;
import java.util.List;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.lineaProveedorProducto.LineaProveedorProductoDAO;
import integracion.marca.MarcaDAO;
import integracion.producto.ProductoDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.lineaproveedorproducto.TLineaProveedorProducto;
import negocio.marca.TMarca;
import negocio.producto.TProducto;
import negocio.proveedor.TProveedor;

public class DAOProveedorTest {

	private ProveedorDAO proveedorDAO;
	private MarcaDAO marcaDAO;
	private LineaProveedorProductoDAO lineaProveedorProductoDAO;
	private TransactionManager transactionManager;
	private FactoriaDAO factoriaDAO;
	private Transaction transaction;
	private TProveedor tProveedor;
	
	@Before
	public void setUp() {
	    this.factoriaDAO = FactoriaDAO.getInstancia();
	    this.proveedorDAO = this.factoriaDAO.crearProveedorDAO();
	    this.lineaProveedorProductoDAO = this.factoriaDAO.crearLineaProveedorProductoDAO();
	    this.tProveedor = new TProveedor("Héctor", "04222111A", "644332211");
	    this.transactionManager = TransactionManager.getInstance();
	    this.transaction = this.transactionManager.createTransaction();
	    this.transaction.start();
	}
	@After
	public void tearDown() {
		this.transaction.rollback();
	}
	
	@Test
	public void altaProveedorOK() {
		assertTrue(this.proveedorDAO.altaProveedor(tProveedor) > 0);
	}

	@Test
	public void mostrarOK() {
		int idProveedor = this.proveedorDAO.altaProveedor(tProveedor);

		assertNotNull(this.proveedorDAO.mostrarProveedor(idProveedor));
		assertNotNull(this.proveedorDAO.mostrarProvNif(tProveedor.getNif()));
	}

	@Test
	public void mostrarKO() {
		TProveedor tp = this.proveedorDAO.mostrarProveedor(-1);
		assertTrue(tp == null);
		tp = this.proveedorDAO.mostrarProvNif(" ");
		assertTrue(tp == null);
	}

	@Test
	public void listarOK() {
		this.proveedorDAO.altaProveedor(tProveedor);
		List<TProveedor> res = this.proveedorDAO.listarProveedores();
		assertTrue(res != null && res.size() == 1);
	}
	@Test
	public void listarKO() {
		assertTrue(this.proveedorDAO.listarProveedores().size() == 0);
	}
	@Test
	public void modificarOK() {
		int idProveedor = this.proveedorDAO.altaProveedor(tProveedor);
		
		TProveedor proveedor = this.proveedorDAO.mostrarProveedor(idProveedor);

		assertTrue(this.proveedorDAO.modificarProveedor(proveedor) > 0);
	}
	@Test
	public void modificarKO() {
		this.tProveedor.setId(-1);
		assertTrue(this.proveedorDAO.modificarProveedor(tProveedor) < 0);
	}
	@Test
	public void bajaOK() {
		int id = this.proveedorDAO.altaProveedor(tProveedor);
		assertTrue(this.proveedorDAO.bajaProveedor(id) > 0);
	}
	@Test
	public void bajaKO() {
		assertTrue(this.proveedorDAO.bajaProveedor(-1) < 0);
	}
	
	@Test
	public void listarProveedoresPorProductoOK() throws SQLException {

	    int idProveedor = this.proveedorDAO.altaProveedor(tProveedor);
	    
	    this.marcaDAO = this.factoriaDAO.crearMarcaDAO();
	    TMarca tMarca = new TMarca("Nike"); 
	    int idMarca = this.marcaDAO.altaMarca(tMarca); 

	    TProducto producto = new TProducto("Producto Test", 50.0, 10, idMarca); 
	    ProductoDAO productoDAO = this.factoriaDAO.creaProductoDAO(); 
	    int idProducto = productoDAO.altaProducto(producto); 

	    TLineaProveedorProducto lineaProveedorProducto = new TLineaProveedorProducto(idProducto, idProveedor);
	    int idLinea = this.lineaProveedorProductoDAO.vincularProveedorProducto(lineaProveedorProducto);

	    assertTrue(idLinea > 0);

	    List<TProveedor> proveedores = this.proveedorDAO.listarProveedoresPorProducto(idProducto);
	    assertTrue(proveedores != null && !proveedores.isEmpty());
	    assertTrue(proveedores.stream().anyMatch(p -> p.getId() == idProveedor));
	}

	
}

