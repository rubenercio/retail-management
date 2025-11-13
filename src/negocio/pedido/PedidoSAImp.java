package negocio.pedido;

import java.util.ArrayList;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.LockModeType;
import javax.persistence.Query;

import integracion.entityManagerFactory.SingEntityManagerFactory;
import negocio.clienteJPA.ONCliente;
import negocio.empleadoJPA.ONEmpleado;
import negocio.empleadoJPA.ONEmpleadoTiempoCompleto;
import negocio.empleadoJPA.ONEmpleadoTiempoParcial;

import negocio.productoJPA.ONProducto;
import presentacion.controller.Evento;

public class PedidoSAImp implements PedidoSA{

	@Override
	public int altaPedido(TCarritoJPA carrito) throws Exception {
		
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		//Comprobar que el Empleado existe y está activo
		ONEmpleado empleado = em.find(ONEmpleado.class, carrito.getPedido().getIdEmpleado(), 
				LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if (empleado == null) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_EMPLEADO_NO_ENCONTRADO));
        }
		
		if (!empleado.isActivo()) {
			em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_EMPLEADO_NO_ACTIVO));
		}
		
		//Comprobar que el Cliente existe y está activo

		ONCliente cliente = em.find(ONCliente.class, carrito.getPedido().getIdCliente(), 
				LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if (cliente == null) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_CLIENTE_NO_ENCONTRADO));
        }
		
		if (!cliente.isActivo()) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_CLIENTE_NO_ACTIVO));
		}

		//Comprobar que hay lineas en el pedido

		if (carrito.getLineasPedido().isEmpty()) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_SIN_PRODUCTOS));
		}
		
		//Comprobar que no hay lineas duplicadas en el pedido


		if (carrito.getLineasPedido().stream().map(TLineaPedido::getIdProducto).distinct().count() != carrito
				.getLineasPedido().size()) {
			em.getTransaction().rollback();
			throw new Exception(String.valueOf(Evento.PEDIDO_ABRIR_PRODUCTO_DUPLICADO));
		}
		
		ONPedido onPedido;
		if (empleado instanceof ONEmpleadoTiempoCompleto) {
		    onPedido = new ONPedido(carrito, (ONEmpleadoTiempoCompleto) empleado);
		} else {
		    onPedido = new ONPedido(carrito, (ONEmpleadoTiempoParcial) empleado);
		}
        em.persist(onPedido);
        float precioTotal = 0;
        
        //Comprobar que los productos pueden ser añadidos correctamente
        for (TLineaPedido linea : carrito.getLineasPedido()) {
            //Buscar el producto
            ONProducto producto = em.find(ONProducto.class, linea.getIdProducto(),
            		LockModeType.OPTIMISTIC_FORCE_INCREMENT);
            
            //Validaciones del producto
            if (producto == null) {
                em.getTransaction().rollback();
    			em.close();
                throw new Exception(String.valueOf(Evento.PEDIDO_PRODUCTO_NO_EXISTE));
            } 
            else if (!producto.isActivo()) {
                em.getTransaction().rollback();
    			em.close();
                throw new Exception(String.valueOf(Evento.PEDIDO_PRODUCTO_NO_ACTIVO));
            }
            
            //Si no hay suficiente stock del producto
            if (producto.getStock() < linea.getCantidad()) {
                em.getTransaction().rollback();
    			em.close();
                throw new Exception(String.valueOf(Evento.PEDIDO_SIN_EXISTENCIAS));
            }

            //Actualizo Stock
            producto.setStock(producto.getStock() - linea.getCantidad());
            //Para que se guarden los cambios en producto al conectar con su entity manager
            em.merge(producto); 

         
            ONLineaPedidoEmbed lineaId = new ONLineaPedidoEmbed(onPedido.getId(), producto.getId());

            // Crear lneapedido
            ONLineaPedido onLineaPedido = new ONLineaPedido(lineaId, onPedido, producto, linea.getCantidad(), producto.getPrecio());
            em.persist(onLineaPedido);
            
            precioTotal += producto.getPrecio() * linea.getCantidad();
        }
        //Actualizo precio total 
        onPedido.setPrecioTotal(precioTotal);
        onPedido.setFecha(new java.sql.Date(System.currentTimeMillis()));
        //Para que se guarden los cambios en pedido al conectar con su entity manager
        em.merge(onPedido);

        em.getTransaction().commit();
        
        return onPedido.getId();
	}

	@Override
	public TPedido mostrarPedido(int id) throws Exception {
		
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONPedido pedidoLeido = em.find(ONPedido.class, id); 
		
		if(pedidoLeido == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_MOSTRAR_NO_ENCONTRADO));
		}
		
		TPedido pedidoEncontrado = new TPedido(pedidoLeido.getId(), pedidoLeido.getFecha(), pedidoLeido.getPrecioTotal(), pedidoLeido.getIdCliente(), pedidoLeido.getIdEmpleado());
		
		em.getTransaction().commit();
		em.close();
		
		return pedidoEncontrado;
	}

	@Override
	public List<TPedido> listarPedidos() throws Exception {
		
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		List<ONPedido> pedidos = new ArrayList<ONPedido>();
		List<TPedido> tPedidos = new ArrayList<TPedido>();
		
		Query query = em.createNamedQuery("negocio.pedido.ONPedido.findAll");
		
		pedidos = query.getResultList();
		
		for(ONPedido pedido : pedidos){
			tPedidos.add(new TPedido(pedido.getId(), pedido.getFecha(), pedido.getPrecioTotal(), pedido.getIdCliente(), pedido.getIdEmpleado()));
		}
		
		em.getTransaction().commit();
		em.close();
		
		return tPedidos;
	}

	@Override
	public List<TPedido> listarPedidosPorCliente(int idCliente) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONCliente cliente = em.find(ONCliente.class, idCliente, LockModeType.OPTIMISTIC);
		
		if(cliente == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_NO_ENCONTRADO));
		}
		
		List<ONPedido> pedidos = cliente.getPedidos();
		
		if(pedidos.isEmpty()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_SIN_PEDIDOS));
		}
		
		List<TPedido> tPedidos = new ArrayList<TPedido>();
		
		for(ONPedido pedido : pedidos){
			tPedidos.add(new TPedido(pedido.getId(), pedido.getFecha(), pedido.getPrecioTotal(), pedido.getIdCliente(), pedido.getIdEmpleado()));
		}
		
		return tPedidos;
	}
	
	@Override
	public List<TPedido> listarPedidosPorEmpleado(int idEmpleado) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONEmpleado empleado = em.find(ONEmpleado.class, idEmpleado, LockModeType.OPTIMISTIC);
		
		if(empleado == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_NO_ENCONTRADO));
		}
		
		
		List<ONPedido> pedidos = empleado.getPedidos();
		
		if(pedidos.isEmpty()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_SIN_PEDIDOS));
		}
		
		List<TPedido> tPedidos = new ArrayList<TPedido>();
		for(ONPedido pedido : pedidos){
			tPedidos.add(new TPedido(pedido.getId(), pedido.getFecha(), pedido.getPrecioTotal(), pedido.getIdEmpleado(), pedido.getIdEmpleado()));
		}
		
		return tPedidos;
	}
	
	@Override
	public List<TPedido> listarPedidosPorProducto(int idProducto) throws Exception {
	  
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();

	    ONProducto producto = em.find(ONProducto.class, idProducto, LockModeType.OPTIMISTIC);
	    if (producto == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ENCONTRADO));
	    }

	    if (!producto.isActivo()) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ACTIVO));
	    }

	 
	    List<ONLineaPedido> lineasPedido = producto.getPedidos();
	    if (lineasPedido.isEmpty()) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.PEDIDO_LISTAR_POR_PRODUCTO_EMPLEADO_SIN_PEDIDOS));
	    }

	   
	    List<TPedido> tPedidos = new ArrayList<>();
	    for (ONLineaPedido linea : lineasPedido) {
	        ONPedido pedido = linea.getPedido();
	        tPedidos.add(new TPedido(pedido.getId(), pedido.getFecha(), pedido.getPrecioTotal(),pedido.getIdCliente(), pedido.getIdEmpleado()));
	    }

	    em.getTransaction().commit();
	    em.close();

	    return tPedidos;
	}



	@Override
	public TOADetallesPedidoJPA detallesPedido(int idPedido) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONPedido pedidoLeido = em.find(ONPedido.class, idPedido); 
		
		if (pedidoLeido == null) {
			em.getTransaction().rollback();
			em.close(); 
			throw new Exception(String.valueOf(Evento.PEDIDO_NO_EXISTE)); 
		}
		
		TPedido pedidoEncontrado = new TPedido(pedidoLeido.getId(), pedidoLeido.getFecha(), pedidoLeido.getPrecioTotal(), pedidoLeido.getIdCliente(), pedidoLeido.getIdEmpleado()); 
		
		List<ONLineaPedido> lineasPedido = pedidoLeido.getLineas(); 
		
		if (lineasPedido == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_SIN_LINEA_DE_PEDIDOS)); 
		}
		
		List<TLineaPedido> lineaPedido = new ArrayList<>(); 
		for (ONLineaPedido l : lineasPedido) {
			lineaPedido.add(new TLineaPedido(l.getPedido().getId(), l.getProducto().getId(), l.getCantidad(), l.getPrecioUnitario()));
		}
		
		TOADetallesPedidoJPA detallesPedido = new TOADetallesPedidoJPA(pedidoEncontrado, lineaPedido); 
		return detallesPedido; 
	}
	
	@Override
	public int devolverPedido(TLineaPedido lineaPedido) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();

	    ONPedido pedido = em.find(ONPedido.class, lineaPedido.getIdPedido(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
	    if (pedido == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.DEVOLVER_PEDIDO_NO_ENCONTRADO));
	    }

	    ONProducto producto = em.find(ONProducto.class, lineaPedido.getIdProducto(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
	    if (producto == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.DEVOLVER_PEDIDO_PRODUCTO_NO_EXISTE));
	    }

	    if (lineaPedido.getCantidad() < 1) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.DEVOLVER_PEDIDO_CANTIDAD_MENOR_QUE_1));
	    }

	
	    List<ONLineaPedido> lineas = pedido.getLineas();
	    ONLineaPedido lineaEncontrada = null;
	    for (ONLineaPedido l : lineas) {
	        if (l.getProducto().getId() == lineaPedido.getIdProducto()) {
	            lineaEncontrada = l;
	            break;
	        }
	    }

	    if (lineaEncontrada == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.DEVOLVER_PEDIDO_PRODUCTO_NO_EN_EL_PEDIDO));
	    }

	    if (lineaEncontrada.getCantidad() < lineaPedido.getCantidad()) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.DEVOLVER_PEDIDO_CANTIDAD_EXCEDIDA));
	    }

	    producto.setStock(producto.getStock() + lineaPedido.getCantidad());
	    em.merge(producto);

	    int nuevaCantidad = lineaEncontrada.getCantidad() - lineaPedido.getCantidad();
	    if (nuevaCantidad > 0) {
	        lineaEncontrada.setCantidad(nuevaCantidad);
	        em.merge(lineaEncontrada);
	    } else {
	        em.remove(lineaEncontrada);
	        lineas.remove(lineaEncontrada);
	    }

	    float nuevoPrecioTotal = 0.0f;
	    for (ONLineaPedido l : lineas) {
	        nuevoPrecioTotal += l.getCantidad() * l.getPrecioUnitario();
	    }
	    pedido.setPrecioTotal(nuevoPrecioTotal);
	    em.merge(pedido);

	    em.getTransaction().commit();
	    em.close();

	    return producto.getId();
	}



}
