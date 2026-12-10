package integracion.marca;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;

import negocio.marca.TMarca;




public class DAOMarcaTest {

	private MarcaDAO marcaDAO;
	private TransactionManager transactionManager;
	private FactoriaDAO factoriaDAO;
	private Transaction transaction;
	private TMarca tMarca;
	
	@Before
	public void setUp() {
		this.factoriaDAO = FactoriaDAO.getInstancia();
		this.marcaDAO = this.factoriaDAO.crearMarcaDAO();
		this.tMarca = new TMarca("Adidas");
		this.tMarca = new TMarca("Apple");
		this.tMarca = new TMarca("HP");
		this.transactionManager = TransactionManager.getInstance();
		this.transaction = this.transactionManager.createTransaction();
		this.transaction.start();
	}
	@After
	public void tearDown() {
		this.transaction.rollback();
	}
	
	@Test
	public void altaMarcaOK() {
		assertTrue(this.marcaDAO.altaMarca(tMarca) > 0);
	}

	@Test
	public void mostrarOK() {
		int idMarca = this.marcaDAO.altaMarca(tMarca);

		assertNotNull(this.marcaDAO.mostrarMarca(idMarca));
		assertNotNull(this.marcaDAO.mostrarMarcaPorNombre(tMarca.getNombre()));
	}

	@Test
	public void mostrarKO() {
		TMarca tm = this.marcaDAO.mostrarMarca(-1);
		assertTrue(tm == null);
		tm = this.marcaDAO.mostrarMarcaPorNombre(" ");
		assertTrue(tm == null);
	}

	@Test
	public void listarOK() {
		this.marcaDAO.altaMarca(tMarca);
		List<TMarca> res = this.marcaDAO.listarMarcas();
		assertTrue(res != null && res.size() > 0);
	}
	
	
	@Test
	public void modificarOK() {
		int idMarca = this.marcaDAO.altaMarca(tMarca);
		
		TMarca marca = this.marcaDAO.mostrarMarca(idMarca);

		assertTrue(this.marcaDAO.modificarMarca(marca) > 0);
	}
	@Test
	public void modificarKO() {
		this.tMarca.setId(-1);
		assertTrue(this.marcaDAO.modificarMarca(tMarca) < 0);
	}
	@Test
	public void bajaOK() {
		int id = this.marcaDAO.altaMarca(tMarca);
		assertTrue(this.marcaDAO.bajaMarca(id) > 0);
	}
	@Test
	public void bajaKO() {
		assertTrue(this.marcaDAO.bajaMarca(-1) < 0);
	}
}
