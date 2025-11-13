package integracion.empleado;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertNotNull;

import java.util.List;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.empleado.TEmpleado;
import negocio.empleado.TEmpleadoTiempoCompleto;
import negocio.empleado.TEmpleadoTiempoParcial;

public class DAOEmpleadoTest {
	
	private EmpleadoDAO empleadoDAO;
	private TransactionManager transactionManager;
	private FactoriaDAO factoriaDAO;
	private Transaction transaction;
	private TEmpleadoTiempoCompleto tEmpleadoTiempoCompleto;
	private TEmpleadoTiempoParcial tEmpleadoTiempoParcial;
	
	@Before
	public void setUp(){
		this.factoriaDAO = FactoriaDAO.getInstancia();
		this.empleadoDAO = this.factoriaDAO.crearEmpleadoDAO();
		this.tEmpleadoTiempoCompleto = new TEmpleadoTiempoCompleto("71755118V", "Alejandro", 3500.50, 12);
		this.tEmpleadoTiempoParcial = new TEmpleadoTiempoParcial("12345678L", "Hugo", 345.97, 15);
		this.transactionManager = TransactionManager.getInstance();
		this.transaction = this.transactionManager.createTransaction();
		this.transaction.start();
		
	}
	
	@After
	public void tearDown(){
		this.transaction.rollback();
	}
	
	@Test
	public void altaTiempoCompletoOK(){
		assertTrue(this.empleadoDAO.altaEmpleado(tEmpleadoTiempoCompleto) > 0);
	}
	
	@Test
	public void altaTiempoParcialOK(){
		assertTrue(this.empleadoDAO.altaEmpleado(tEmpleadoTiempoParcial) > 0);
	}
	
	@Test
	public void mostrarOK(){
		int idTiempoCompleto = this.empleadoDAO.altaEmpleado(tEmpleadoTiempoCompleto);
		int idTiempoParcial = this.empleadoDAO.altaEmpleado(tEmpleadoTiempoParcial);
		
		assertNotNull(this.empleadoDAO.mostrarEmpleadoPorId(idTiempoCompleto));
		assertNotNull(this.empleadoDAO.mostrarEmpleadoPorId(idTiempoParcial));
		assertNotNull(this.empleadoDAO.mostrarEmpleadoPorDNI(tEmpleadoTiempoCompleto.getDNI()));
		assertNotNull(this.empleadoDAO.mostrarEmpleadoPorDNI(tEmpleadoTiempoParcial.getDNI()));
		
	}
	
	@Test
	public void mostrarKO(){
		TEmpleado te = this.empleadoDAO.mostrarEmpleadoPorId(-1);
		assertTrue(te == null);
		te = this.empleadoDAO.mostrarEmpleadoPorDNI(" ");
		assertTrue(te == null);
	}
	
	@Test
	public void listarOK(){
		this.empleadoDAO.altaEmpleado(tEmpleadoTiempoCompleto);
		this.empleadoDAO.altaEmpleado(tEmpleadoTiempoParcial);
		List<TEmpleado> res = this.empleadoDAO.listarEmpleados();
		assertTrue(res != null && res.size() == 2);
	}
	
	@Test
	public void listarKO(){
		assertTrue(this.empleadoDAO.listarEmpleados().size() == 0);
	}
	
	@Test
	public void modificarOK(){
		int idTiempoCompleto = this.empleadoDAO.altaEmpleado(tEmpleadoTiempoCompleto);
		int idTiempoParcial = this.empleadoDAO.altaEmpleado(tEmpleadoTiempoParcial);
		
		TEmpleado empleadoTiempoCompleto = this.empleadoDAO.mostrarEmpleadoPorId(idTiempoCompleto);
		TEmpleado empleadoTiempoParcial = this.empleadoDAO.mostrarEmpleadoPorId(idTiempoParcial);
		
		assertTrue(this.empleadoDAO.modificarEmpleado(empleadoTiempoCompleto) > 0);
		assertTrue(this.empleadoDAO.modificarEmpleado(empleadoTiempoParcial) > 0);
	}
	
	@Test
	public void modificarKO(){
		this.tEmpleadoTiempoCompleto.setID(-1);
		this.tEmpleadoTiempoParcial.setID(-1);
		assertTrue(this.empleadoDAO.modificarEmpleado(tEmpleadoTiempoCompleto) < 0);
		assertTrue(this.empleadoDAO.modificarEmpleado(tEmpleadoTiempoParcial) < 0);
	}
	
	@Test
	public void bajaOK(){
		int id = this.empleadoDAO.altaEmpleado(tEmpleadoTiempoParcial);
		assertTrue(this.empleadoDAO.bajaEmpleado(id) > 0);
	}
	
	@Test
	public void bajaKO(){
		assertTrue(this.empleadoDAO.bajaEmpleado(-1) < 0);
	}
	
}
