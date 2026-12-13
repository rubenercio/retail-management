package negocio.proveedor;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import integracion.factoriaDAO.FactoriaDAO;
import negocio.factoriaSA.FactoriaSA;
import negocio.lineaproveedorproducto.LineaProveedorProductoSA;
import negocio.lineaproveedorproducto.TLineaProveedorProducto;
import negocio.marca.MarcaSA;
import negocio.marca.TMarca;
import negocio.producto.ProductoSA;
import negocio.producto.TProducto;
import presentacion.controller.Evento;

public class SAProveedorTest {
	
	private ProveedorSA proveedorSA;
	
	@Before
	public void setUp() {
		proveedorSA = FactoriaSA.getInstancia().crearProveedorSA();
	}
 	
	@Test
	public void altaProveedorOK() {
		TProveedor proveedor = new TProveedor("ProveedorPrueba1", "45263584X", "+34 657265895"); 
		try {
			assertTrue(proveedorSA.altaProveedor(proveedor) > 0);
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}

	@Test
	public void altaProveedorKO() {
		TProveedor proveedorNIFErroneo = new TProveedor("ProveedorPrueba2", "", "+34 657265895");
		try {
			proveedorSA.altaProveedor(proveedorNIFErroneo);
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_ALTA_FORMATO_NIF_ERRONEO), e.getMessage());
		}
		TProveedor proveedorNIFRepetido = new TProveedor("ProveedorPrueba1", "45263584X", "+34 657265895");
		try {
			proveedorSA.altaProveedor(proveedorNIFRepetido);
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_ALTA_NIF_REPETIDO), e.getMessage());
		}
	}
	
	@Test
	public void bajaProveedorOK() {
		TProveedor proveedor = new TProveedor("ProveedorPrueba3", "49785362S", "+34 655682514");
		
		try {
			int idProveedor = proveedorSA.altaProveedor(proveedor);
			assertTrue(proveedorSA.bajaProveedor(idProveedor) == idProveedor);
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}
	
	@Test
	public void bajaProveedorKO() {
		// Proveedor no existe
		try {
			proveedorSA.bajaProveedor(-1);
			fail("Se esperaba excepción, pero no se lanzço ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_BAJA_NO_EXISTE), e.getMessage());
		}
		
		// Proveedor ya inactivo
		TProveedor proveedor = new TProveedor("ProveedorPrueba4", "45263522X", "+34 657265895");
		try {
			int idProveedor = proveedorSA.altaProveedor(proveedor);
			proveedorSA.bajaProveedor(idProveedor);
			proveedorSA.bajaProveedor(idProveedor);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_BAJA_NO_ACTIVO), e.getMessage());
		}
		
		// Proveedor con productos
		try {
			TMarca marca = new TMarca("marcaProveedorPrueba");
			MarcaSA marcaSA = FactoriaSA.getInstancia().crearMarcaSA();
			int idMarca = marcaSA.altaMarca(marca);
			
			TProducto producto = new TProducto("ProductoProveedorPrueba1", 9.0, 5, idMarca);
			ProductoSA productoSA = FactoriaSA.getInstancia().creaProductoSA();
			int idProducto = productoSA.altaProducto(producto);
			
			TProveedor proveedorConProductos = new TProveedor("ProveedorPrueba5", "23263522X", "+34 657265895");
			int idProveedorConProductos = proveedorSA.altaProveedor(proveedorConProductos);
			
			LineaProveedorProductoSA lineaProveedorProductoSA = FactoriaSA.getInstancia().crearLineaProveedorProductoSA();
			TLineaProveedorProducto lpp = new TLineaProveedorProducto(idProducto, idProveedorConProductos);
			lineaProveedorProductoSA.vincularProveedorProducto(lpp);
			
			proveedorSA.bajaProveedor(idProveedorConProductos);
			
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_BAJA_CON_PRODUCTOS), e.getMessage());
		}
		
		
}
	
	@Test
	public void modificarProveedorOK() {
		TProveedor proveedor = new TProveedor("ProveedorPrueba5", "45262522X", "+34 657265895");
		try {
			int idProveedor = proveedorSA.altaProveedor(proveedor);
			TProveedor proveedorLeido = proveedorSA.mostrarProveedor(idProveedor);
			assertTrue(proveedorSA.modificarProveedor(proveedorLeido) > 0);
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}
	
	@Test
	public void modificarProveedorKO() {
		// Proveedor no existe
		TProveedor proveedorInexistente = new TProveedor(-1, "NombreFalso");
		try {
			proveedorSA.modificarProveedor(proveedorInexistente);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch(Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_MODIFICAR_NO_EXISTE), e.getMessage());
		}
		
		// Proveedor inactivo
		TProveedor proveedorInactivo = new TProveedor("ProveedorPrueba6", "45262532X", "+34 657265895");
		try {
			int idProveedor = proveedorSA.altaProveedor(proveedorInactivo);
			proveedorSA.bajaProveedor(idProveedor);
			proveedorInactivo.setId(idProveedor);
			proveedorSA.modificarProveedor(proveedorInactivo);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_MODIFICAR_NO_ACTIVO), e.getMessage());
		}
	}
	
	@Test
	public void mostrarProveedorOK() {
		TProveedor proveedor = new TProveedor("ProveedorPrueba7", "25262532X", "+34 657265895");
		try {
			int idProveedor = proveedorSA.altaProveedor(proveedor);
			assertNotNull(proveedorSA.mostrarProveedor(idProveedor));
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}

	@Test
	public void mostrarProveedorKO() {
		try {
			assertNull(proveedorSA.mostrarProveedor(-1));
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.PROVEEDOR_MOSTRAR_NO_EXISTE), e.getMessage());
		}
	}

	@Test
	public void listarProveedorOK() {
		TProveedor proveedor = new TProveedor("ProveedorPrueba8", "25266532X", "+34 657265895");
		try {
			proveedorSA.altaProveedor(proveedor);
			List<TProveedor> res = proveedorSA.listarProveedores();
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}
	
	
	@Test
	public void listarProveedoresPorProductoOK() {
		try {
			TMarca marca = new TMarca("marcaProveedorPrueba2");
			MarcaSA marcaSA = FactoriaSA.getInstancia().crearMarcaSA();
			int idMarca = marcaSA.altaMarca(marca);
			
			TProducto producto = new TProducto("ProductoProveedorPrueba2", 9.0, 5, idMarca);
			ProductoSA productoSA = FactoriaSA.getInstancia().creaProductoSA();
			int idProducto = productoSA.altaProducto(producto);
			
			TProveedor proveedorConProductos = new TProveedor("ProveedorPrueba9", "23263522X", "+34 657265895");
			int idProveedorConProductos = proveedorSA.altaProveedor(proveedorConProductos);
			
			LineaProveedorProductoSA lineaProveedorProductoSA = FactoriaSA.getInstancia().crearLineaProveedorProductoSA();
			TLineaProveedorProducto lpp = new TLineaProveedorProducto(idProducto, idProveedorConProductos);
			lineaProveedorProductoSA.vincularProveedorProducto(lpp);
			
			List<TProveedor> res = proveedorSA.listarProveedoresPorProducto(idProducto);
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			fail("Se ha producido una excepción cuando no debería: " + e.getMessage());
		}
	}
}
