package negocio.venta;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import negocio.cliente.TCliente;
import negocio.empleado.EmpleadoSA;
import negocio.empleado.TEmpleado;
import negocio.factoriaSA.FactoriaSA;
import presentacion.controller.Evento;

public class SAVentaTest {
private VentaSA ventaSA;


	
	@Before
	public void setUp() {
		FactoriaSA factoriaSA = FactoriaSA.getInstancia();
		this.ventaSA = factoriaSA.crearVentaSA();
	}
	
	@Test
	public void altaOK() {
		TCarrito tCarrito = new TCarrito();
		tCarrito.addProducto(new TLineaVentaProducto(1, 0, 5, 10.5));
		tCarrito.addProducto(new TLineaVentaProducto(2, 0, 3, 15.0));
		try {
			assertTrue(this.ventaSA.altaVenta(tCarrito) > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Test
	public void altaKO() {
		//No existe cliente
		try {
			TCarrito tCarrito = new TCarrito();
			TVenta venta = new TVenta(1, -1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_CLIENTE_NO_EXISTE), e.getMessage());
		}
		
		//Cliente inactivo
		try {
			TCarrito tCarrito = new TCarrito();
			TVenta venta = new TVenta(1, 2);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_CLIENTE_INACTIVO), e.getMessage());
		}
		//Empleado no existe
		try {
			TCarrito tCarrito = new TCarrito();
			TVenta venta = new TVenta(-1, 1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_EMPLEADO_NO_EXISTE), e.getMessage());
		}
		//Empleado inactivo
		try {
			TCarrito tCarrito = new TCarrito();
			TVenta venta = new TVenta(2, 1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_EMPLEADO_INACTIVO), e.getMessage());
		}
		//Producto no existe
		try {
			TCarrito tCarrito = new TCarrito();
			tCarrito.addProducto(new TLineaVentaProducto(1, -1, 10));
			TVenta venta = new TVenta(1, 1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_PRODUCTO_NO_EXISTE), e.getMessage());
		}
		
		//Producto inactivo
		try {
			TCarrito tCarrito = new TCarrito();
			tCarrito.addProducto(new TLineaVentaProducto(1, 1, 10));
			TVenta venta = new TVenta(1, 1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.ALTA_VENTA_PRODUCTO_INACTIVO), e.getMessage());
		}
		
		//Sin existencias suficientes
		try {
			TCarrito tCarrito = new TCarrito();
			tCarrito.addProducto(new TLineaVentaProducto(1, 2, 100));
			TVenta venta = new TVenta(1, 1);
			tCarrito.setVenta(venta);
			this.ventaSA.altaVenta(tCarrito);
			fail("Se esperaba una excepcion, pero no se lanzo ninguna");
		} catch (Exception e) {
			System.out.println(e.getMessage());
			assertEquals(String.valueOf(Evento.ALTA_VENTA_SIN_EXISTENCIAS), e.getMessage());
		}
		
	}
	
	
	@Test
	public void mostrarOK() {
		TCarrito tCarrito = new TCarrito();
		tCarrito.addProducto(new TLineaVentaProducto(1, 0, 5, 10.5));
		tCarrito.addProducto(new TLineaVentaProducto(2, 0, 3, 15.0));
		try {
			int idVenta = this.ventaSA.altaVenta(tCarrito);
			assertNotNull(this.ventaSA.mostrarVenta(idVenta));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test
	public void mostrarKO() {
		try {
			assertNull(this.ventaSA.mostrarVenta(-1));
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.VENTA_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test
	public void detallesOK(){
		TCarrito tCarrito = new TCarrito();
		tCarrito.addProducto(new TLineaVentaProducto(1, 0, 5, 10.5));
		tCarrito.addProducto(new TLineaVentaProducto(2, 0, 3, 15.0));
		
		try{
			int idVenta = this.ventaSA.altaVenta(tCarrito);
			TOADetallesVenta detallesVenta = this.ventaSA.detallesVenta(idVenta);
			assertNotNull(detallesVenta);
			List<TLineaVentaProducto> productos = detallesVenta.getLineasVentaProducto();
			assertEquals(2, productos.size());
			TLineaVentaProducto producto1 = productos.get(0);
			assertEquals(1, producto1.idProducto);
			assertEquals(0, producto1.idVenta);
			assertEquals(5, producto1.cantidad);
			assertEquals(10.5, producto1.precioUnitario, 0.01);
			TLineaVentaProducto producto2 = productos.get(1);
			assertEquals(2, producto2.idProducto);
			assertEquals(0, producto2.idVenta);
			assertEquals(3, producto2.cantidad);
			assertEquals(15.0, producto2.precioUnitario, 0.01);
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Test
	public void detallesKO(){
		try{
			assertNull(this.ventaSA.detallesVenta(-1));
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		}
		catch(Exception e){
			assertEquals(String.valueOf(Evento.VENTA_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test
	public void listarOK() {
		TCarrito tCarrito = new TCarrito();
		tCarrito.addProducto(new TLineaVentaProducto(1, 0, 5, 10.5));
		tCarrito.addProducto(new TLineaVentaProducto(2, 0, 3, 15.0));
		try {
			this.ventaSA.altaVenta(tCarrito);
			List<TVenta> res = this.ventaSA.listarVentas();
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test 
	public void listarPorEmpleadoOK(){
		try {
			List<TVenta> res = this.ventaSA.listarVentasPorEmpleado(1);
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test 
	public void listarPorEmpleadoKO(){
		try {
			List<TVenta> res = this.ventaSA.listarVentasPorEmpleado(-1);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.VENTA_LISTAR_POR_EMPLEADO_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test 
	public void listarPorClienteOK(){
		try {
			List<TVenta> res = this.ventaSA.listarVentasPorCliente(1);
			assertTrue(res != null && !res.isEmpty());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Test 
	public void listarPorClienteKO(){
		try {
			List<TVenta> res = this.ventaSA.listarVentasPorCliente(-1);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			assertEquals(String.valueOf(Evento.VENTA_LISTAR_POR_CLIENTE_NO_EXISTE), e.getMessage());
		}
	}
	
	@Test 
	public void devolverVentaOK(){
		
		try{
			TLineaVentaProducto lineaVentaProducto = new TLineaVentaProducto(1, 1, 2, 10.5);
			int idProductoDevolucion = this.ventaSA.devolverVenta(lineaVentaProducto);
			assertEquals(1, idProductoDevolucion);
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	@Test
	public void devolverVentaKO(){
		//Cantidad menor que 1
		try{
			TLineaVentaProducto lineaVentaProducto = new TLineaVentaProducto(1, 1, 0, 10.5);
			this.ventaSA.devolverVenta(lineaVentaProducto);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		}
		catch(Exception e){
			assertEquals(String.valueOf(Evento.DEVOLVER_VENTA_CANTIDAD_MENOR_QUE_1), e.getMessage());
		}
		
		//Producto no existe
		try{
			TLineaVentaProducto lineaVentaProducto = new TLineaVentaProducto(-1, 1, 2, 10.5);
			this.ventaSA.devolverVenta(lineaVentaProducto);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		}
		catch(Exception e){
			assertEquals(String.valueOf(Evento.DEVOLVER_VENTA_PRODUCTO_NO_EXISTE), e.getMessage());
		}
		
		//Producto no en venta
		
		try{
			TCarrito tCarrito = new TCarrito();
			tCarrito.addProducto(new TLineaVentaProducto(1, 0, 2, 10.5));
			TLineaVentaProducto prod = new TLineaVentaProducto(1, 0, 5, 10.5);
			TLineaVentaProducto lineaVentaProducto = new TLineaVentaProducto(prod.idProducto, 1, 2, 10.5);
			this.ventaSA.devolverVenta(lineaVentaProducto);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		}
		catch(Exception e){
			assertEquals(String.valueOf(Evento.DEVOLVER_VENTA_PRODUCTO_NO_EN_LA_VENTA), e.getMessage());
		}
		
		//Cantidad excedida
		
		try{
			TCarrito tCarrito = new TCarrito();
			tCarrito.addProducto(new TLineaVentaProducto(2, 1, 2, 10.5));
			TVenta venta = new TVenta(1);
			tCarrito.setVenta(venta);
			TLineaVentaProducto prod = new TLineaVentaProducto(2, 1, 3, 10.5);
			this.ventaSA.devolverVenta(prod);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		}
		catch(Exception e){
			System.out.println(e.getMessage());
			assertEquals(String.valueOf(Evento.DEVOLVER_VENTA_CANTIDAD_EXCEDIDA), e.getMessage());
		}
	}
	
}
