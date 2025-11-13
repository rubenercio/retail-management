package integracion.cliente;


import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.util.List;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.cliente.TCliente;
import negocio.cliente.TClienteMayorista;
import negocio.cliente.TClienteParticular;




public class DAOClienteTest {

	private ClienteDAO clienteDAO;
	private TransactionManager transactionManager;
	private FactoriaDAO factoriaDAO;
	private Transaction transaction;
	private TClienteMayorista tClienteMayorista;
	private TClienteParticular tClienteParticular;
	
	@Before
	public void setUp() {
		this.factoriaDAO = FactoriaDAO.getInstancia();
		this.clienteDAO = this.factoriaDAO.crearClienteDAO();
		this.tClienteMayorista = new TClienteMayorista("andetel@gmail.com", true, "Andetel");
		this.tClienteParticular = new TClienteParticular("jacinto@gmail.com", true, "Jacinto");
		this.transactionManager = TransactionManager.getInstance();
		this.transaction = this.transactionManager.createTransaction();
		this.transaction.start();

	}
	@After
	public void tearDown() {
		this.transaction.rollback();
	}
	
	@Test
	public void altaMayoristaOK() {
		assertTrue(this.clienteDAO.altaCliente(tClienteMayorista) > 0);
	}
	@Test
	public void altaParticularOK() {
		assertTrue(this.clienteDAO.altaCliente(tClienteParticular) > 0);
	}

	@Test
	public void mostrarOK() {
		int idParticular = this.clienteDAO.altaCliente(tClienteParticular);
		int idMayorista = this.clienteDAO.altaCliente(this.tClienteMayorista);

		assertNotNull(this.clienteDAO.mostrarCliente(idMayorista));
		assertNotNull(this.clienteDAO.buscarClientePorEmail(tClienteMayorista.getEmail()));
		assertNotNull(this.clienteDAO.mostrarCliente(idParticular));
		assertNotNull(this.clienteDAO.buscarClientePorEmail(tClienteParticular.getEmail()));
	}

	@Test
	public void mostrarKO() {
		TCliente tc = this.clienteDAO.mostrarCliente(-1);
		assertTrue(tc == null);
		tc = this.clienteDAO.buscarClientePorEmail(" ");
		assertTrue(tc == null);
	}

	@Test
	public void listarOK() {
		this.clienteDAO.altaCliente(tClienteParticular);
		this.clienteDAO.altaCliente(tClienteMayorista);
		List<TCliente> res = this.clienteDAO.listarClientes();
		assertTrue(res != null && res.size() == 2);
	}

	@Test
	public void modificarOK() {
		int idParticular = this.clienteDAO.altaCliente(tClienteParticular);
		int idMayorista = this.clienteDAO.altaCliente(tClienteMayorista);
		
		TCliente clienteParticular = this.clienteDAO.mostrarCliente(idParticular);
		TCliente clienteMayorista = this.clienteDAO.mostrarCliente(idMayorista);

		assertTrue(this.clienteDAO.modificarCliente(clienteParticular) > 0);
		assertTrue(this.clienteDAO.modificarCliente(clienteMayorista) > 0);
	}
	@Test
	public void modificarKO() {
		this.tClienteParticular.setID(-1);
		this.tClienteMayorista.setID(-1);
		assertTrue(this.clienteDAO.modificarCliente(tClienteParticular) < 0);
		assertTrue(this.clienteDAO.modificarCliente(tClienteMayorista) < 0);
	}
	@Test
	public void bajaOK() {
		int id = this.clienteDAO.altaCliente(tClienteParticular);
		assertTrue(this.clienteDAO.bajaCliente(id) > 0);
	}
	@Test
	public void bajaKO() {
		assertTrue(this.clienteDAO.bajaCliente(-1) < 0);
	}
}
