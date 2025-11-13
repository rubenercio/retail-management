package negocio.empleado;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.List;

import org.junit.Before;
import org.junit.Test;


import negocio.factoriaSA.FactoriaSA;
import presentacion.controller.Evento;


public class SAEmpleadoTest {
	
	private EmpleadoSA EmpleadoSA;
	
	
	@Before
	public void setUp(){
		FactoriaSA factoriaSA = FactoriaSA.getInstancia();
		this.EmpleadoSA = factoriaSA.crearEmpleadoSA();
	}
	
	@Test
	public void altaOK(){
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("71755118V", "Alejandro", 3500.87, 12);
		try{
			assertTrue(this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto) > 0);
		} catch(Exception e){
			e.printStackTrace();
		}
		TEmpleadoTiempoParcial tEmpleadoParcial = new TEmpleadoTiempoParcial("12345678L", "Hugo", 345.67, 15);
		try{
			assertTrue(this.EmpleadoSA.altaEmpleado(tEmpleadoParcial) > 0);
		} catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Test
	public void altaKO(){
		
		TEmpleadoTiempoCompleto tEmpleadoCompletoDatosErroneos = new TEmpleadoTiempoCompleto("", "Alejandro", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialDatosErroneos = new TEmpleadoTiempoParcial("", "Hugo", 45.87, 3);
		
		//Datos erroneos
		try{
			this.EmpleadoSA.altaEmpleado(tEmpleadoCompletoDatosErroneos);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.DatosErroneos), e.getMessage());
		}
		
		try{
			this.EmpleadoSA.altaEmpleado(tEmpleadoParcialDatosErroneos);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_ALTA_FORMATO_ERRONEO), e.getMessage());
		}
		
		//DNI repetido
		TEmpleadoTiempoCompleto tEmpleadoCompletoDNIrepe = new TEmpleadoTiempoCompleto("71755918V", "Luis", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialDNIrepe = new TEmpleadoTiempoParcial("12345978L", "Coke", 45.87, 3);
		
		try{
			this.EmpleadoSA.altaEmpleado(tEmpleadoCompletoDNIrepe);
			this.EmpleadoSA.altaEmpleado(tEmpleadoCompletoDNIrepe);
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_ALTA_DNI_REPETIDO), e.getMessage());
		}
		try{
			this.EmpleadoSA.altaEmpleado(tEmpleadoParcialDNIrepe);
			this.EmpleadoSA.altaEmpleado(tEmpleadoParcialDNIrepe);
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_ALTA_DNI_REPETIDO), e.getMessage());
		}
	}
	
	
	@Test
	public void mostrarOK(){
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("71155118V", "Paco", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcial = new TEmpleadoTiempoParcial("12341678L", "Mario", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto);
			int idParcial = this.EmpleadoSA.altaEmpleado(tEmpleadoParcial);
			assertNotNull(this.EmpleadoSA.mostrarEmpleado(idCompleto));
			assertNotNull(this.EmpleadoSA.mostrarEmpleado(idParcial));
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Test
	public void mostrarKO(){
		try{
			assertNull(this.EmpleadoSA.mostrarEmpleado(-1));
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MOSTRAR_NO_EXISTE), e.getMessage());
		}
	}
	
	
	@Test
	public void listarOK(){
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("73755118V", "Manuel", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcial = new TEmpleadoTiempoParcial("14345678L", "Miguel", 45.87, 3);
		
		try{
			this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto);
			this.EmpleadoSA.altaEmpleado(tEmpleadoParcial);
			List<TEmpleado> res = this.EmpleadoSA.listarEmpleado();
			assertTrue(res != null && !res.isEmpty());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	@Test
	public void modificarOK(){
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("71755318V", "Diego", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcial = new TEmpleadoTiempoParcial("12345678O", "Alvaro", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto);
			int idParcial = this.EmpleadoSA.altaEmpleado(tEmpleadoParcial);
			
			TEmpleado tEmpleadoCompletoLeido = this.EmpleadoSA.mostrarEmpleado(idCompleto);
			TEmpleado tEmpleadoParcialLeido = this.EmpleadoSA.mostrarEmpleado(idParcial);
			assertTrue(this.EmpleadoSA.modificarEmpleado(tEmpleadoCompletoLeido) > 0);
			assertTrue(this.EmpleadoSA.modificarEmpleado(tEmpleadoParcialLeido) > 0);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	@Test
	public void modificarKO(){
		TEmpleadoTiempoCompleto tEmpleadoCompletoDatosErroneos = new TEmpleadoTiempoCompleto("", "Paula", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialDatosErroneos = new TEmpleadoTiempoParcial("", "Marta", 45.87, 3);
		
		//DatosErroneos
		try{
			this.EmpleadoSA.modificarEmpleado(tEmpleadoCompletoDatosErroneos);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_FORMATO_ERRONEO), e.getMessage());
		}
		
		try{
			this.EmpleadoSA.modificarEmpleado(tEmpleadoParcialDatosErroneos);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_FORMATO_ERRONEO), e.getMessage());
		}
		
		//Empleado no existe
		TEmpleadoTiempoCompleto tEmpleadoCompletoNoExiste = new TEmpleadoTiempoCompleto("98765432R", "Juan", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialNoExiste = new TEmpleadoTiempoParcial("29536921F", "Ana", 45.87, 3);
		
		try{
			this.EmpleadoSA.modificarEmpleado(tEmpleadoCompletoNoExiste);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_EXISTENTE), e.getMessage());
		}
		try{
			this.EmpleadoSA.modificarEmpleado(tEmpleadoParcialNoExiste);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_EXISTENTE), e.getMessage());
		}
		
		//Empleado no activo
		TEmpleadoTiempoCompleto tEmpleadoCompletoNoActivo = new TEmpleadoTiempoCompleto("98765432R", "Lola", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialNoActivo = new TEmpleadoTiempoParcial("29536921F", "Puri", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompletoNoActivo);
			this.EmpleadoSA.bajaEmpleado(idCompleto);
			tEmpleadoCompletoNoActivo.setID(idCompleto);
			this.EmpleadoSA.modificarEmpleado(tEmpleadoCompletoNoActivo);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_ACTIVO), e.getMessage());
		}
		
		try{
			int idParcial = this.EmpleadoSA.altaEmpleado(tEmpleadoParcialNoActivo);
			this.EmpleadoSA.bajaEmpleado(idParcial);
			tEmpleadoParcialNoActivo.setID(idParcial);
			this.EmpleadoSA.modificarEmpleado(tEmpleadoParcialNoActivo);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_ACTIVO), e.getMessage());
		}
		
		//Empleado DNI repetido
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("111111111V", "Nacho", 345.87, 30);
		TEmpleadoTiempoCompleto tEmpleadoCompletorepe = new TEmpleadoTiempoCompleto("56789012V", "Alex", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto);
			this.EmpleadoSA.altaEmpleado(tEmpleadoCompletorepe);
			tEmpleadoCompletorepe.setID(idCompleto);
			tEmpleadoCompleto.setActivo(true);
			this.EmpleadoSA.modificarEmpleado(tEmpleadoCompletorepe);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_MODIFICAR_DNI_INVALIDO), e.getMessage());
		}
	}
	
	
	@Test
	public void bajaOK(){
		TEmpleadoTiempoCompleto tEmpleadoCompleto = new TEmpleadoTiempoCompleto("98722432R", "Carmen", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcial = new TEmpleadoTiempoParcial("29522921F", "Antonio", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompleto);
			int idParcial = this.EmpleadoSA.altaEmpleado(tEmpleadoParcial);
			assertTrue(this.EmpleadoSA.bajaEmpleado(idCompleto) == idCompleto);
			assertTrue(this.EmpleadoSA.bajaEmpleado(idParcial) == idParcial);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	
	@Test
	public void bajaKO(){
		
		//Empleado no existe
		
		try{
			this.EmpleadoSA.bajaEmpleado(-1);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_BAJA_NO_EXISTE), e.getMessage());
		}
		
		//Empleado no activo
		TEmpleadoTiempoCompleto tEmpleadoCompletoNoActivo = new TEmpleadoTiempoCompleto("77777777H", "Martin", 345.87, 30);
		TEmpleadoTiempoParcial tEmpleadoParcialNoActivo = new TEmpleadoTiempoParcial("66666666S", "Angel", 45.87, 3);
		
		try{
			int idCompleto = this.EmpleadoSA.altaEmpleado(tEmpleadoCompletoNoActivo);
			this.EmpleadoSA.bajaEmpleado(idCompleto);
			this.EmpleadoSA.bajaEmpleado(idCompleto);
			fail("Se experaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_BAJA_NO_ACTIVO), e.getMessage());
		}
		
		try{
			int idParcial = this.EmpleadoSA.altaEmpleado(tEmpleadoParcialNoActivo);
			this.EmpleadoSA.bajaEmpleado(idParcial);
			this.EmpleadoSA.bajaEmpleado(idParcial);
			fail("Se experaba una excepcion, pero no se lanzo ninguna");
		}catch(Exception e){
			assertEquals(String.valueOf(Evento.EMPLEADO_BAJA_NO_ACTIVO), e.getMessage());
		}
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
