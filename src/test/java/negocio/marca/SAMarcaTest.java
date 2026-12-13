package negocio.marca;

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


public class SAMarcaTest {

	
	private MarcaSA MarcaSA;


	
	@Before
	public void setUp() {
		FactoriaSA factoriaSA = FactoriaSA.getInstancia();
		this.MarcaSA = factoriaSA.crearMarcaSA();
		
	}
	
	@Test
	public void altaOK() {
		TMarca tMarca = new TMarca("Zara");
		try {
			assertTrue(this.MarcaSA.altaMarca(tMarca) > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void altaKO() {
	    TMarca tMarcaDatosErroneos = new TMarca("");
	    
	    //Datos erróneos
	    try {
	        this.MarcaSA.altaMarca(tMarcaDatosErroneos);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_FORMATO_NOMBRE_ERRONEO), e.getMessage());
	    }


	    //Nombre repetido
	    
	    TMarca tMarcaNombreExistente = new TMarca("Samsung");
	     try {
			this.MarcaSA.altaMarca(tMarcaNombreExistente);
			this.MarcaSA.altaMarca(tMarcaNombreExistente);
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_CON_MISMO_NOMBRE), e.getMessage());
			
		}
       
	}

	
	@Test
	public void mostrarOK() {
		TMarca tMarca = new TMarca("Lefties");
		try {
			int idMarca = this.MarcaSA.altaMarca(tMarca);
			assertNotNull(this.MarcaSA.mostrarMarca(idMarca));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Test
	public void mostrarKO() {
		try {
			assertNull(this.MarcaSA.mostrarMarca(-1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MOSTRAR_MARCA_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test
	public void listarOK() {
		TMarca tMarca = new TMarca("HP");
		TMarca tMarca2 = new TMarca("ASUS");
		try {
			this.MarcaSA.altaMarca(tMarca);
		    this.MarcaSA.altaMarca(tMarca2);
			List<TMarca> res = this.MarcaSA.listarMarca();
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Test
	public void modificarOK() {
	    TMarca tMarca = new TMarca("Apple");
		try {
			int idMarca = this.MarcaSA.altaMarca(tMarca);
			
			TMarca tMarcaLeido = this.MarcaSA.mostrarMarca(idMarca);
			assertTrue(this.MarcaSA.modificarMarca(tMarcaLeido) > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Test
	public void modificarKO() {
	
		TMarca tMarcaDatosErroneos = new TMarca("");
		// Datos erróneos
		try {
			this.MarcaSA.modificarMarca(tMarcaDatosErroneos);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.MARCA_FORMATO_NOMBRE_ERRONEO), e.getMessage());
		}

		  //Marca no existe
		TMarca tMarcaNoExiste = new TMarca("LG");
	    try {
	        this.MarcaSA.modificarMarca(tMarcaNoExiste);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_NO_EXISTE), e.getMessage());
	    }
	   

	  //Marca NombreRepetido
	    TMarca tMarcaNombreRepetido = new TMarca("ONEMILLION");
	    TMarca tMarcaNombreRepetido2 = new TMarca("DIOR");

		
	    try {
	        int idMarca = this.MarcaSA.altaMarca(tMarcaNombreRepetido);
	        this.MarcaSA.altaMarca(tMarcaNombreRepetido2);
	        tMarcaNombreRepetido2.setId(idMarca);
	        tMarcaNombreRepetido2.setActivo(true);
	        this.MarcaSA.modificarMarca(tMarcaNombreRepetido2);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_CON_MISMO_NOMBRE), e.getMessage());
	    }

	}
	
	
	@Test
	public void bajaOK() {
		TMarca tMarca = new TMarca("Apple");
		
		
		try {
			int idMarca = this.MarcaSA.altaMarca(tMarca);
			assertTrue(this.MarcaSA.bajaMarca(idMarca) == idMarca);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void bajaKO() {

		// Marca no existe
		
		try {
			this.MarcaSA.bajaMarca(-1);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.MARCA_NO_EXISTE), e.getMessage());
		}

		    // Marca no activo
		    TMarca tMarcaNoActivo = new TMarca("LINUX");
		    try {
		        int idMarca = this.MarcaSA.altaMarca(tMarcaNoActivo);
		        this.MarcaSA.bajaMarca(idMarca);
		        this.MarcaSA.bajaMarca(idMarca);  // Intento de dar de baja nuevamente

		        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		    } catch (Exception e) {
		        System.out.println("Mensaje de error recibido: " + e.getMessage());
		        assertEquals(String.valueOf(Evento.MARCA_YA_INACTIVA), e.getMessage());
		    }
		


	}
	
}