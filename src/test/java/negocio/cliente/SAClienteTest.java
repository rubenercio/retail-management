package negocio.cliente;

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


public class SAClienteTest {

	
	private ClienteSA ClienteSA;


	
	@Before
	public void setUp() {
		FactoriaSA factoriaSA = FactoriaSA.getInstancia();
		this.ClienteSA = factoriaSA.crearClienteSA();
		
	}
	
	@Test
	public void altaOK() {
		TClienteMayorista tClienteMayorista = new TClienteMayorista("changeorg@gmail.com", true, "Changeorg");
		try {
			assertTrue(this.ClienteSA.altaCliente(tClienteMayorista) > 0);
		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
		TClienteParticular tClienteParticular = new TClienteParticular("MBose@gmail.com", false, "Miguel Bosé ");
		try {
			assertTrue(this.ClienteSA.altaCliente(tClienteParticular) > 0);
		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
	}
	
	@Test
	public void altaKO() {
	    TClienteMayorista tClienteMayoristaDatosErroneos = new TClienteMayorista("", true, "Changeorg");
	    TClienteParticular tClienteParticularDatosErroneos = new TClienteParticular("", false, "Miguel Bosé");

	    //Datos erróneos
	    try {
	        this.ClienteSA.altaCliente(tClienteMayoristaDatosErroneos);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.DatosErroneos), e.getMessage());
	    }

	    try {
	        this.ClienteSA.altaCliente(tClienteParticularDatosErroneos);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.DatosErroneos), e.getMessage());
	    }


	    //Email repetido
	    
	    TClienteMayorista tClienteMayoristaEmailExistente = new TClienteMayorista("andetel@gmail.com", true, "Andetel");
	    TClienteParticular tClienteParticularEmailExistente = new TClienteParticular("jacinto@gmail.com", true, "Jacinto");
        try {
			this.ClienteSA.altaCliente(tClienteMayoristaEmailExistente);
			this.ClienteSA.altaCliente(tClienteMayoristaEmailExistente);
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.EmailExistente), e.getMessage());
			
		}
        try {
			this.ClienteSA.altaCliente(tClienteParticularEmailExistente);
			this.ClienteSA.altaCliente(tClienteParticularEmailExistente);
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.EmailExistente), e.getMessage());

		}
	}

	
	@Test
	public void mostrarOK() {
		TClienteMayorista tClienteMayorista = new TClienteMayorista("fango@gmail.com", true, "Fango");
	    TClienteParticular tClienteParticular = new TClienteParticular("romulo@gmail.com", true, "Romulo");
		try {
			int idMayorista = this.ClienteSA.altaCliente(tClienteMayorista);
			int idParticular = this.ClienteSA.altaCliente(tClienteParticular);
			assertNotNull(this.ClienteSA.mostrarCliente(idMayorista));
			assertNotNull(this.ClienteSA.mostrarCliente(idParticular));
			
		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
		
	}
	
	@Test
	public void mostrarKO() {
		try {
			assertNull(this.ClienteSA.mostrarCliente(-1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MOSTRAR_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test
	public void listarOK() {
		TClienteMayorista tClienteMayorista = new TClienteMayorista("amnesia@gmail.com", true, "Amnesia");
	    TClienteParticular tClienteParticular = new TClienteParticular("aEscohotado@gmail.com", true, "Antonio Escohotado");	
		try {
			this.ClienteSA.altaCliente(tClienteMayorista);
		    this.ClienteSA.altaCliente(tClienteParticular);
			List<TCliente> res = this.ClienteSA.listarClientes();
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
	}
	@Test
	public void modificarOK() {
	    TClienteParticular tClienteParticular = new TClienteParticular("jmgimenez@gmail.com", true, "Jose Maria Jimenez");
		TClienteMayorista tClienteMayorista = new TClienteMayorista("donSimon@gmail.com", true, "Don Simon");
		try {
			int idParticular = this.ClienteSA.altaCliente(tClienteParticular);
			int idMayorista = this.ClienteSA.altaCliente(tClienteMayorista);
			
			TCliente tClienteParticularLeido = this.ClienteSA.mostrarCliente(idParticular);
			TCliente tClienteParticularMayorista = this.ClienteSA.mostrarCliente(idMayorista);
			assertTrue(this.ClienteSA.modificarCliente(tClienteParticularLeido) > 0);
			assertTrue(this.ClienteSA.modificarCliente(tClienteParticularMayorista) > 0);
		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
		
	}
	
	@Test
	public void modificarKO() {
	
		TClienteParticular tClienteParticularDatosErroneos = new TClienteParticular("", true, "Jose Maria Jimenez");
		TClienteMayorista tClienteMayoristaDatosErroneos = new TClienteMayorista("", true, "Don Simon");
		// Datos erróneos
		try {
			this.ClienteSA.modificarCliente(tClienteParticularDatosErroneos);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_DATOS_ERRONEOS), e.getMessage());
		}

		try {
			this.ClienteSA.modificarCliente(tClienteMayoristaDatosErroneos);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_DATOS_ERRONEOS), e.getMessage());
		}

		  //Cliente no existe
		TClienteParticular tClienteParticularNoExiste = new TClienteParticular("soros@gmail.com", true, "Sorso");
		TClienteMayorista tClienteMayoristaNoExiste = new TClienteMayorista("Google@google.com", true, "Bill Gates");
	    try {
	        this.ClienteSA.modificarCliente(tClienteParticularNoExiste);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_NO_EXISTE), e.getMessage());
	    }

	    try {
	        this.ClienteSA.modificarCliente(tClienteMayoristaNoExiste);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_NO_EXISTE), e.getMessage());
	    }
	    
	    //Cliente no activo
	    TClienteParticular tClienteParticularNoActivo = new TClienteParticular("gato@gmail.com", true, "Don Gato");
		TClienteMayorista tClienteMayoristaNoActivo = new TClienteMayorista("Faunia@gmail.com", true, "Faunia");
	    try {
	        int idParticular = this.ClienteSA.altaCliente(tClienteParticularNoActivo);
	        this.ClienteSA.bajaCliente(idParticular);
	        tClienteParticularNoActivo.setID(idParticular);
	        this.ClienteSA.modificarCliente(tClienteParticularNoActivo);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_NO_ACTIVO), e.getMessage());
	    }

	    try {
	    	 int idMayorista = this.ClienteSA.altaCliente(tClienteMayoristaNoActivo);
		        this.ClienteSA.bajaCliente(idMayorista);
		        tClienteMayoristaNoActivo.setID(idMayorista);

		        this.ClienteSA.modificarCliente(tClienteMayoristaNoActivo);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_NO_ACTIVO), e.getMessage());
	    }

	  //Cliente mailRepetido
	    TClienteParticular tClienteParticularMailRepetido = new TClienteParticular("raybanjc@gmail.com", true, "Rayban jc");
	    TClienteParticular tClienteParticularMailRepetido2 = new TClienteParticular("mrego@gmail.com", true, "Mr Ego");

		
	    try {
	        int idParticular = this.ClienteSA.altaCliente(tClienteParticularMailRepetido);
	        this.ClienteSA.altaCliente(tClienteParticularMailRepetido2);
	        tClienteParticularMailRepetido2.setID(idParticular);
	        tClienteParticularMailRepetido2.setActivo(true);
	        this.ClienteSA.modificarCliente(tClienteParticularMailRepetido2);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.CLIENTE_MODIFICAR_MAIL_REPETIDO), e.getMessage());
	    }

	}
	
	
	@Test
	public void bajaOK() {
		TClienteParticular tClienteParticular = new TClienteParticular("Obama@gmail.com", true, "Obama");
		TClienteMayorista tClienteMayorista = new TClienteMayorista("trumpistas@gmail.com", true, "Trump");
		
		
		try {
			int idMayorista = this.ClienteSA.altaCliente(tClienteMayorista);
			int idParticular = this.ClienteSA.altaCliente(tClienteParticular);
			assertTrue(this.ClienteSA.bajaCliente(idMayorista) == idMayorista);
			assertTrue(this.ClienteSA.bajaCliente(idParticular) == idParticular);

		} catch (Exception e) {
			fail("No se esperaba una excepción");
		}
	}
	
	@Test
	public void bajaKO() {

		// Cliente no existe
		
		try {
			this.ClienteSA.bajaCliente(-1);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.CLIENTE_BAJA_NO_EXISTE), e.getMessage());
		}


		// Cliente no activo
		TClienteParticular tClienteParticularNoActivo = new TClienteParticular("kamala@gmail.com", true, "Kamala");
		TClienteMayorista tClienteMayoristaNoActivo = new TClienteMayorista("Biden@google.com", true, "Biden Gates");
		try {
			int idParticular = this.ClienteSA.altaCliente(tClienteParticularNoActivo);
			this.ClienteSA.bajaCliente(idParticular);
			this.ClienteSA.bajaCliente(idParticular);

			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.CLIENTE_BAJA_NO_ACTIVO), e.getMessage());
		}

		try {
			int idMayorista = this.ClienteSA.altaCliente(tClienteMayoristaNoActivo);
			this.ClienteSA.bajaCliente(idMayorista);
			this.ClienteSA.bajaCliente(idMayorista);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.CLIENTE_BAJA_NO_ACTIVO), e.getMessage());
		}

	}
	
}
