package negocio.producto;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.Before;
import org.junit.Test;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.proveedor.TProveedor;
import negocio.marca.MarcaSA;
import negocio.marca.TMarca;
import negocio.factoriaSA.FactoriaSA;
import negocio.lineaproveedorproducto.TLineaProveedorProducto;
import negocio.proveedor.*;
import presentacion.controller.Evento;
import negocio.venta.*;
import negocio.lineaproveedorproducto.*;

public class SAProductoTest {
	

	private ProductoSA ProductoSA;
	private MarcaSA MarcaSA;
	private ProveedorSA ProveedorSA;
	private VentaSA VentaSA;
	private Transaction transaction;
	private TransactionManager transactionManager;
	private LineaProveedorProductoSA LineaProveedorProductoSA;

	
	@Before
	public void setUp() {
		FactoriaSA factoriaSA = FactoriaSA.getInstancia();
		this.ProductoSA = factoriaSA.creaProductoSA();	
		this.MarcaSA = factoriaSA.crearMarcaSA();	
		this.ProveedorSA = factoriaSA.crearProveedorSA();
		this.transactionManager = TransactionManager.getInstance();
		this.transaction = this.transactionManager.createTransaction();
		this.transaction.start();
	}
	
		
	@Test
	public void altaOK() {		
		try {
			int id = this.MarcaSA.altaMarca(new TMarca(0,"Hacendado",true));
			TProducto tProductoActivo = new TProducto("aceite",8.4,1,id);
			assertTrue(this.ProductoSA.altaProducto(tProductoActivo) > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}
	
	@Test
	public void altaKO() {
		
		//MARCA NO EXISTE	   
	    try {
	    	TProducto tProdMarcaNOEXISTE = new TProducto("patatas",0.5,3,-2);
	        this.ProductoSA.altaProducto(tProdMarcaNOEXISTE);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_NO_EXISTE), e.getMessage());
	    }
	    
	    //MARCA INACTIVA	    
	    try {
	    	int id = this.MarcaSA.altaMarca(new TMarca("ko"));
	        this.MarcaSA.bajaMarca(id);
	        TProducto tProdMarcaNOACTIVA = new TProducto("patatas",0.5,3,id);
	        this.ProductoSA.altaProducto(tProdMarcaNOACTIVA);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_INACTIVA), e.getMessage());
	    }
	    
	    //NO HAY STOCK	    
	    try {
	    	int id = this.MarcaSA.altaMarca(new TMarca("ki"));
	    	TProducto tProdNoStock = new TProducto("patatas",0.5,-3,id);
	        this.ProductoSA.altaProducto(tProdNoStock);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.PRODUCTO_STOCK_NEGATIVO), e.getMessage());
	    }
	    
	    //PRECIO NEGATIVO	
	    try {
	        int id = this.MarcaSA.altaMarca(new TMarca("ku"));
		    TProducto tProdPrecioNegativo= new TProducto("patatas",-0.5,6,id);
	        this.ProductoSA.altaProducto(tProdPrecioNegativo);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.PRODUCTO_PRECIO_NEGATIVO), e.getMessage());
	    }
	
	}
	
	@Test
	public void bajaOK() {
		
		try {
			 int id = this.MarcaSA.altaMarca(new TMarca(0,"pantene",true));
			 TProducto tProductoBaja = new TProducto("cosas",1.20,4,id);	
			 int id2 = this.ProductoSA.altaProducto(tProductoBaja);
			 assertTrue(this.ProductoSA.bajaProducto(id2) > 0);
		} catch (Exception e) {
		e.printStackTrace();
		}

	}
	
	@Test
	public void bajaKO() {
		
		//PRODUCTO NO EXISTE		
		 try {
		        this.ProductoSA.bajaProducto(-1);
		        fail("Se esperaba una excepción debido a que el producto no existe, pero no se lanzó ninguna excepción.");
		    } catch (Exception e) {		        
		        assertEquals(String.valueOf(Evento.PRODUCTO_NO_EXISTE), e.getMessage());
		    }
		
		//PRODUCTO YA INACTIVO			
		try {
			TMarca marca = new TMarca("gygy2");
			int id = this.MarcaSA.altaMarca(marca);
			TProducto tProductoBaja = new TProducto("patatas",1.20,4,id);
			int id2 = this.ProductoSA.altaProducto(tProductoBaja);
			this.ProductoSA.bajaProducto(id2);
			this.ProductoSA.bajaProducto(id2);
			fail("Se esperaba una excepción, pero no se lanzó ninguna.");			
		}
		catch(Exception e) {
			 assertEquals(String.valueOf(Evento.PRODUCTO_YA_INACTIVO), e.getMessage());
		}
				
	}
	
	@Test
	public void modificarOK() {
		
		int id = 0;
		try {
			 id = this.MarcaSA.altaMarca(new TMarca(0,"Gullon",true));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		TProducto tProductoAntiguo = new TProducto(34,"patatas",1.20,4,id,true);
		try {

			int id2 = this.ProductoSA.altaProducto(tProductoAntiguo);
			TProducto tProductoNuevo = new TProducto(id2,"patatas",2.50,4,id,true);	
			assertTrue(this.ProductoSA.modificarProducto(tProductoNuevo) > 0);
		} catch (Exception e) {
			e.printStackTrace();
		}
				
	}
	
	@Test
	public void modificarKO() {
	    TMarca marcaestereotipica = new TMarca("ejemploMarca");
	    int id= 0;
	    try {
			id = MarcaSA.altaMarca(marcaestereotipica);
		} catch (Exception e) {
			e.printStackTrace();
		}
	    
		//FORMATO INCORRECTO 
	    TProducto tProdNoNombre = new TProducto(34,"",0.5,3,2);	
		try {
			this.ProductoSA.modificarProducto(tProdNoNombre);
			   fail("Se esperaba una excepción, pero no se lanzó ninguna.");
		} catch (Exception e) {
			 assertEquals(String.valueOf(Evento.PRODUCTO_FORMATO_ERRONEO), e.getMessage());
		}	
		
		//PRODUCTO NO EXISTE 
	    TProducto tProd2= new TProducto("patatas",0.5,6,id);
	    try {
	        int id2 = this.ProductoSA.altaProducto(tProd2);
	        TProducto tProd = new TProducto(0,"patatas",0.5,6,id);
	        this.ProductoSA.modificarProducto(tProd);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.PRODUCTO_NO_EXISTE), e.getMessage());
	    }
		
		//PRODUCTO STOCK NEGATIVO
	    
	    try {
	        int id2 = this.ProductoSA.altaProducto(new TProducto("patatas",0.5,6,id));
	        TProducto tProdStockNegativo2 = new TProducto(id2,"patatas",0.5,-6,id,true);
	        this.ProductoSA.modificarProducto(tProdStockNegativo2);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.PRODUCTO_STOCK_NEGATIVO), e.getMessage());
	    }
				
		//PRODUCTO PRECIO NEGATIVO
	
	    try {
	    	TMarca marca = new TMarca("huhu");
	    	int id4 = MarcaSA.altaMarca(marca);
	    	int id2 = this.ProductoSA.altaProducto(new TProducto("patatas",0.5,6,id4));
	    	TProducto tProdPrecioNegativo2 = new TProducto(id2,"patatas",-0.5,6,id4,true);
	        this.ProductoSA.modificarProducto(tProdPrecioNegativo2);	    	
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.PRODUCTO_PRECIO_NEGATIVO), e.getMessage());
	    }
	    
	    //COSAS DE MARCA 
	    TProducto tProdMarcaNOEXISTE = new TProducto(34,"patatas",0.5,3,0);	    
	    try {
	    	int id2 = this.ProductoSA.altaProducto(tProdMarcaNOEXISTE);
	    	TProducto tProdPrecioNegativo2 = new TProducto(id2,"patatas",0.5,6,-1,true);
	        this.ProductoSA.modificarProducto(tProdPrecioNegativo2);	        
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_NO_EXISTE), e.getMessage());
	    }
	    
	    //MARCA INACTIVA	    
	    
	    try {
	    	TMarca marca = new TMarca("blblabla");
	    	int id4 = MarcaSA.altaMarca(marca);
	    	MarcaSA.bajaMarca(id4);
	    	int id2 = this.ProductoSA.altaProducto(new TProducto("patatatt",0.5,6,id4));
	    	TProducto tProdMarcaNOACTIVA = new TProducto(id2,"patatas",0.5,3,id4,true);	    	
	        this.ProductoSA.modificarProducto(tProdMarcaNOACTIVA);
	        
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MARCA_INACTIVA), e.getMessage());
	    }
	    
	}
	
	@Test
	public void mostrarOK() {
       
		TProducto tProdMostrar = new TProducto(34,"patatas",0.5,3,4);
		try {
			int id = this.ProductoSA.altaProducto(tProdMostrar);
			assertNotNull(this.ProductoSA.mostrarProducto(id));			
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}
	
	@Test
	public void mostrarKO() {
		
		//PRODUCTO NO EXISTE
		try {
			assertNull(this.ProductoSA.mostrarProducto(-1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.MOSTRAR_PRODUCTO_NO_EXISTE), e.getMessage());
		}
	}
	
	
	@Test
	public void mostrarProductosPorMarcaOK() {
	   
	    TProducto tProdMostrar = new TProducto(34, "patatas", 0.5, 3, 4);
	    TProducto tProdMostrar2 = new TProducto(35, "cereales", 2.5, 4, 4);

	    try {
	       
	        this.ProductoSA.altaProducto(tProdMostrar);
	        this.ProductoSA.altaProducto(tProdMostrar2);
	        
	        this.ProductoSA.mostrarProductosPorMarca(4);	        
	        assertNotNull( this.ProductoSA.mostrarProductosPorMarca(4));
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }        
	}
	
	@Test
	public void mostrarProductosPorMarcaKO() {
			
		//MARCA NO EXISTE
		try {
			assertNull(this.ProductoSA.mostrarProductosPorMarca(-1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_MARCA_NO_EXISTE), e.getMessage());
		}		
		//MARCA INACTIVA
		try {
			TMarca Marca = new TMarca (1,"hacendado",false);
			MarcaSA.altaMarca(Marca);
			assertNull(this.ProductoSA.mostrarProductosPorMarca(1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_MARCA_INACTIVA), e.getMessage());
		}	
		
	}
	
	
	//PARA LUEGO NO SE COMO HACERLO 
	@Test
	public void mostrarProductosPorVentaOK() {
	   
	    TProducto tProd1 = new TProducto(34, "patatas", 0.5, 3, 4);
	    TProducto tProd2 = new TProducto(35, "cereales", 2.5, 4, 4);
	    TVenta venta = new TVenta(2);
	    	
	    try {
	        int id1 = this.ProductoSA.altaProducto(tProd1);
	        int id2 = this.ProductoSA.altaProducto(tProd2);
	        TLineaVentaProducto tlinea = new TLineaVentaProducto(2,id1,2);
		    TLineaVentaProducto tlinea2 = new TLineaVentaProducto(2,id2,3);
		 
	        List<TLineaVentaProducto> listaProductos = new ArrayList<>();
	        listaProductos.add(tlinea);
	        listaProductos.add(tlinea2);

	        TCarrito carrito = new TCarrito(venta, listaProductos);
	        this.VentaSA.altaVenta(carrito);
	               	        
	        assertNotNull(this.ProductoSA.mostrarProductosPorVenta(2));
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }        
	}
	
	@Test
	public void mostrarProductosPorVentaKO() {
			
		//VENTA NO EXISTE
		try {
			assertNull(this.ProductoSA.mostrarProductosPorVenta(-1));
		} catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE), e.getMessage());
		}				
	}
	
	//MOSTRAR PRODUCTOS POR VENTA DEVOLVER
	
	@Test
	public void mostrarProductosPorVentaDevolverOK() {
		
	    TProducto tProd1 = new TProducto(0, "patatas", 0.5, 3, 4);
	    TProducto tProd2 = new TProducto(0, "cereales", 2.5, 4, 4);
	    TVenta venta = new TVenta(2);
	    
	    try {
	        int id1 = this.ProductoSA.altaProducto(tProd1);
	        int id2 = this.ProductoSA.altaProducto(tProd2);
	        
	        TLineaVentaProducto tlinea1 = new TLineaVentaProducto(2, id1, 2);
	        TLineaVentaProducto tlinea2 = new TLineaVentaProducto(2, id2, 3);
	        
	        List<TLineaVentaProducto> listaProductos = new ArrayList<>();
	        listaProductos.add(tlinea1);
	        listaProductos.add(tlinea2);

	        TCarrito carrito = new TCarrito(venta, listaProductos);
	        this.VentaSA.altaVenta(carrito);

	        assertNotNull(this.ProductoSA.mostrarProductosPorVentaDevolver(2));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	
	@Test
	public void mostrarProductosPorVentaDevolverKO() {
		
	    //VENTA NO EXISTE
	    try {
	        this.ProductoSA.mostrarProductosPorVentaDevolver(-1);
	        fail("Se esperaba una excepción, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE_DEVOLVER), e.getMessage());
	    }

	    //VENTA SIN PRODUCTOS DEVOLVER
	    
	    TVenta ventaSinProductos = new TVenta(3);	    
	    try {
	        this.VentaSA.altaVenta(new TCarrito(ventaSinProductos, new ArrayList<>()));
	        this.ProductoSA.mostrarProductosPorVentaDevolver(3);
	        fail("Se esperaba una excepción por venta sin productos, pero no se lanzó ninguna.");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS_DEVOLVER), e.getMessage());
	    }
	}
	
	@Test
	public void mostrarProductosPorProveedorOK() {
	   
	    TProveedor proveedorActivo = new TProveedor(1, "NIF123", "Proveedor Activo", "Contacto1", true);

	    TProducto tProd1 = new TProducto(1, "huevos", 1.5, 10, 1, true);  
	    TProducto tProd2 = new TProducto(2, "pan", 2.0, 15, 1, true);  

	    TLineaProveedorProducto lineaProveedorProducto1 = new TLineaProveedorProducto(0, tProd1.getIdProducto(), proveedorActivo.getId());
	    TLineaProveedorProducto lineaProveedorProducto2 = new TLineaProveedorProducto(1, tProd2.getIdProducto(), proveedorActivo.getId());

	    try {
	     
	        this.ProveedorSA.altaProveedor(proveedorActivo);

	        this.ProductoSA.altaProducto(tProd1);
	        this.ProductoSA.altaProducto(tProd2);

	        this.LineaProveedorProductoSA.vincularProveedorProducto(lineaProveedorProducto1);
	        this.LineaProveedorProductoSA.vincularProveedorProducto(lineaProveedorProducto2);

	        List<TProducto> productos = this.ProductoSA.mostrarProductosPorProveedor(proveedorActivo.getId());
	        assertNotNull(productos);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Test
	public void mostrarProductosPorProveedorKO() {
		
	    TProveedor proveedorInactivo = new TProveedor(2, "NIF456", "Proveedor Inactivo", "Contacto", false);

	    TProducto tProd1 = new TProducto(2, "Producto1", 1.5, 10, 1, true);  // Producto activo
	    TProducto tProd2 = new TProducto(3, "Producto2", 2.0, 15, 1, true);  // Producto activo

	    TLineaProveedorProducto lineaProveedorProducto1 = new TLineaProveedorProducto(1, tProd1.getIdProducto(), proveedorInactivo.getId());
	    TLineaProveedorProducto lineaProveedorProducto2 = new TLineaProveedorProducto(2, tProd2.getIdProducto(), proveedorInactivo.getId());

	    // PROVEEDOR NO EXISTE
	    try {
	        List<TProducto> productos = this.ProductoSA.mostrarProductosPorProveedor(-1);  
	        fail("Se esperaba una excepción por proveedor no existente");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_NO_EXISTE), e.getMessage());
	    }

	    // PROVEEDOR INACTIVO
	    try {
	        
	        int id = this.ProveedorSA.altaProveedor(proveedorInactivo);
	        this.ProveedorSA.bajaProveedor(id);
	        this.ProductoSA.altaProducto(tProd1);
	        this.ProductoSA.altaProducto(tProd2);

	        this.LineaProveedorProductoSA.vincularProveedorProducto(lineaProveedorProducto1);
	        this.LineaProveedorProductoSA.vincularProveedorProducto(lineaProveedorProducto2);

	        List<TProducto> productos = this.ProductoSA.mostrarProductosPorProveedor(proveedorInactivo.getId());
	        fail("Se esperaba una excepción por proveedor inactivo");
	    } catch (Exception e) {
	        assertEquals(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_INACTIVO), e.getMessage());
	    }

	}
	
}
