package negocio.productoJPA;

import java.util.List;
import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.LockModeType;
import javax.persistence.Query;
import javax.persistence.TypedQuery;

import integracion.entityManagerFactory.SingEntityManagerFactory;
import negocio.ingrediente.ONIngrediente;
import negocio.ingrediente.TIngrediente;
import presentacion.controller.Evento;
import negocio.pedido.ONLineaPedido;
import negocio.pedido.ONPedido;
import negocio.pedido.TLineaPedido;

public class ProductoJPASAImp implements ProductoJPASA {

	@Override
	public int altaProductoJPA(TProductoJPA tProducto) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = null;

        em = emf.createEntityManager();
        em.getTransaction().begin();

        TypedQuery<ONProducto> query = em.createQuery(
            "SELECT p FROM ONProducto p WHERE p.nombre = :nombre", ONProducto.class);
        query.setParameter("nombre", tProducto.getNombre());
        List<ONProducto> productosExistentes = query.getResultList();
        
        if (tProducto.getPrecio() <= 0) {
        	em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_PRECIO_NEGATIVO));
        }
        
        if (tProducto.getStock() <= 0) {
        	em.getTransaction().rollback();
        	em.close();
        	throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_STOCK_NEGATIVO));
        }

        if (!productosExistentes.isEmpty()) {
        	em.getTransaction().rollback();
			em.close();
            throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_YA_EXISTE));
        }

        ONProducto nuevoProducto;
        if (tProducto instanceof TPizza) {
            TPizza tPizza = (TPizza) tProducto;
            List<ONIngrediente> ingredientes = new ArrayList<>();

            nuevoProducto = new ONPizza(
                0, // el ID se genera automáticamente
                tPizza.getNombre(),
                tPizza.getPrecio(),
                tPizza.getStock(),
                tPizza.getTamano(),
                tPizza.getMasa(),
                ingredientes, // ingredientes inicial vacío
                true // activo por defecto
            );
        } else if (tProducto instanceof TBebida) {
            TBebida tBebida = (TBebida) tProducto;

            nuevoProducto = new ONBebida(
                0, // el ID se genera automáticamente
                tBebida.getNombre(),
                tBebida.getPrecio(),
                tBebida.getStock(),
                true, // activo por defecto
                tBebida.isAlcohol(),
                tBebida.getSabor(),
                tBebida.getNombre()
            );
        } else {
        	em.getTransaction().rollback();
			em.close();
            throw new Exception(String.valueOf(Evento.TIPO_PRODUCTO_JPA_DESCONOCIDO));
        }

        em.persist(nuevoProducto);
        em.getTransaction().commit();

        return nuevoProducto.getId();
	}

	@Override
	public int bajaProductoJPA(int id) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = null;
	    
	    try {
	        em = emf.createEntityManager();
	        em.getTransaction().begin();

	        ONProducto producto = em.find(ONProducto.class, id, LockModeType.OPTIMISTIC_FORCE_INCREMENT);

	        if (producto == null) {
	            em.getTransaction().rollback();
	            throw new Exception(String.valueOf(Evento.PRODUCTO_BAJA_JPA_NO_EXISTE));
	        }

	        if (!producto.isActivo()) {
	            em.getTransaction().rollback();
	            throw new Exception(String.valueOf(Evento.PRODUCTO_BAJA_JPA_YA_INACTIVO));
	        }

	        if(producto instanceof ONPizza){
	        	
		        if (tieneIngredientesActivos((ONPizza) producto)) {
		            em.getTransaction().rollback();
		            throw new Exception(String.valueOf(Evento.PRODUCTO_BAJA_JPA_CON_INGREDIENTES_ACTIVOS));
		        }
	        }


	        producto.setActivo(false);
	        em.merge(producto);

	        em.getTransaction().commit();
	        return producto.getId();
	    } catch (Exception e) {
	        if (em != null && em.getTransaction().isActive()) {
	            em.getTransaction().rollback();
	        }
	        throw e;
	    } finally {
	        if (em != null) {
	            em.close();
	        }
	    }
	}

	 // Verificar si el producto tiene pedidos activos asociados.
	private boolean tieneIngredientesActivos(ONPizza pizza) {
	    for (ONIngrediente ingrediente : pizza.getIngredientes()) {
	        if (ingrediente.isActivo()) {
	            return true;
	        }
	    }
	    return false;
	}

	@Override
	public int modificarProductoJPA(TProductoJPA tProductoJPA) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = null;

        em = emf.createEntityManager();
        em.getTransaction().begin();

        if (tProductoJPA.getPrecio() <= 0) {
        	em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_PRECIO_NEGATIVO));
        }
        
        if (tProductoJPA.getStock() <= 0) {
        	em.getTransaction().rollback();
        	em.close();
        	throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_STOCK_NEGATIVO));
        }
        
        ONProducto productoExistente = em.find(ONProducto.class, tProductoJPA.getId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);

        if (productoExistente == null) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_NO_EXISTE));
        }

        
        Query query = em.createNamedQuery("negocio.productoJPA.ONProducto.findAll");
        List<ONProducto> productos = query.getResultList();

        for (ONProducto prod : productos) {
            if (prod.getNombre().equalsIgnoreCase(tProductoJPA.getNombre()) && prod.getId() != tProductoJPA.getId()) {
                em.getTransaction().rollback();
                em.close();
                throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_NOMBRE_DUPLICADO));
            }
        }
        // Actualizar los atributos comunes
        productoExistente.setNombre(tProductoJPA.getNombre());
        productoExistente.setPrecio(tProductoJPA.getPrecio());
        productoExistente.setStock(tProductoJPA.getStock());
        productoExistente.setActivo(tProductoJPA.isActivo());

        // Verificar tipo para actualizar atributos específicos
        if (productoExistente instanceof ONPizza && tProductoJPA instanceof TPizza) {
            ONPizza pizza = (ONPizza) productoExistente;
            TPizza tPizza = (TPizza) tProductoJPA;

            pizza.setTamano(tPizza.getTamano());
            pizza.setMasa(tPizza.getMasa());
            List<ONIngrediente> ingredientesON = new ArrayList<>();
            for (TIngrediente tIngrediente : tPizza.getIngredientes()) {
                ingredientesON.add(new ONIngrediente(
                    tIngrediente.getId(),
                    tIngrediente.getNombre()
                ));
            }
            pizza.setIngredientes(ingredientesON);
            
        } else if (productoExistente instanceof ONBebida && tProductoJPA instanceof TBebida) {
            ONBebida bebida = (ONBebida) productoExistente;
            TBebida tBebida = (TBebida) tProductoJPA;

            bebida.setAlcohol(tBebida.isAlcohol());
            bebida.setSabor(tBebida.getSabor());
            bebida.setNombreBebida(tBebida.getNombreBebida());
        } else {
            em.getTransaction().rollback();
            throw new Exception(String.valueOf(Evento.TIPO_PRODUCTO_JPA_DESCONOCIDO));
        }

        em.merge(productoExistente);
        em.getTransaction().commit();

        return productoExistente.getId();

	}

	@Override
	public TProductoJPA mostrarProductoJPA(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		ONProducto producto = em.find(ONProducto.class, id);

		if (producto == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.MOSTRAR_PRODUCTO_JPA_NO_EXISTE));
		}
		
		if (producto instanceof ONPizza) {
			ONPizza pizza = (ONPizza) producto;

			return new TPizza(pizza.getId(), pizza.getNombre(), pizza.getPrecio(), pizza.getStock(), pizza.getTamano(),
					pizza.getMasa(), pizza.isActivo());

		} else if (producto instanceof ONBebida) {
			ONBebida bebida = (ONBebida) producto;
			return new TBebida(bebida.getId(), bebida.getNombre(), bebida.getPrecio(), bebida.getStock(),
					bebida.isActivo(), bebida.getAlcohol(), bebida.getSabor(), bebida.getNombreBebida());
		} else {
			throw new Exception(String.valueOf(Evento.MOSTRAR_TIPO_PRODUCTO_JPA_DESCONOCIDO));
		}
	}

	@Override
	public List<TProductoJPA> listarProductoJPA() throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		List<ONProducto> productos;
		List<TProductoJPA> tProductos = new ArrayList<>();

		TypedQuery<ONProducto> q = em.createNamedQuery("negocio.productoJPA.ONProducto.findAll", ONProducto.class);
		productos = q.getResultList();

		for (ONProducto producto : productos) {
			if (producto instanceof ONPizza) {
				ONPizza pizza = (ONPizza) producto;
				List<TIngrediente> ingredientes = new ArrayList<>();

				for (ONIngrediente ingrediente : pizza.getIngredientes()) {
					ingredientes.add(new TIngrediente(ingrediente.getId(), ingrediente.getNombre()));
				}

				tProductos.add(new TPizza(pizza.getId(), pizza.getNombre(), pizza.getPrecio(), pizza.getStock(),
						pizza.getTamano(), pizza.getMasa(), ingredientes, pizza.isActivo()));
			} else if (producto instanceof ONBebida) {
				ONBebida bebida = (ONBebida) producto;
				tProductos.add(new TBebida(bebida.getId(), bebida.getNombre(), bebida.getPrecio(), bebida.getStock(),
						bebida.isActivo(), bebida.getAlcohol(), bebida.getSabor(), bebida.getNombreBebida()));
			} else {
				tProductos.add(new TProductoJPA(producto.getId(), producto.getNombre(), producto.getPrecio(),
						producto.getStock(), producto.isActivo()));
			}
		}

		em.getTransaction().commit();
		em.close();

		return tProductos;
	}

	@Override
	public List<TProductoJPA> listarProductosJPAPorPedido(int idPedido) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		
		List<TProductoJPA> tProductos = new ArrayList<>();


		ONPedido onPedido = em.find(ONPedido.class, idPedido);
		if (onPedido == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PEDIDO_NO_EXISTE));
		}

		TypedQuery<ONProducto> query = em.createQuery(
				"SELECT p FROM ONProducto p JOIN p.lineasPedido lp WHERE lp.pedido.id = :idPedido AND p.activo = true",
				ONProducto.class);
		query.setParameter("idPedido", idPedido);
		List<ONProducto> productos = query.getResultList();

		for (ONProducto producto : productos) {
			if (producto instanceof ONPizza) {
				ONPizza pizza = (ONPizza) producto;

	

				tProductos.add(new TPizza(pizza.getId(), pizza.getNombre(), pizza.getPrecio(), pizza.getStock(),
						pizza.getTamano(), pizza.getMasa(), pizza.isActivo()));
			} else if (producto instanceof ONBebida) {
				ONBebida bebida = (ONBebida) producto;
				tProductos.add(new TBebida(bebida.getId(), bebida.getNombre(), bebida.getPrecio(), bebida.getStock(),
						bebida.isActivo(), bebida.getAlcohol(), bebida.getSabor(), bebida.getNombreBebida()));
			} else {
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.TIPO_PRODUCTO_JPA_DESCONOCIDO));
			}
		}

		em.getTransaction().commit();

		return tProductos;
	}

	@Override
	public int vincularPizzaIngrediente(TLineaPizzaIngrediente linea) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONIngrediente ingredienteLeido = em.find(ONIngrediente.class, linea.getIngredienteId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if(ingredienteLeido == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO));
		}
		
		if(!ingredienteLeido.isActivo()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO));
		}
		
		ONPizza pizzaLeida = em.find(ONPizza.class, linea.getPizzaId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if(pizzaLeida == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ENCONTRADO));
		}
		
		if(!pizzaLeida.isActivo()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ACTIVA));
		}
		
		List<ONPizza> pizzasConElIngrediente = ingredienteLeido.getLineasPizza();
		
		for(ONPizza pizza: pizzasConElIngrediente){
			if(pizza.getId() == pizzaLeida.getId()){
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_YA_ASIGNADO));
			}
		}
		
		ingredienteLeido.addPizza(pizzaLeida);
		pizzaLeida.addIngrediente(ingredienteLeido);
		
		em.getTransaction().commit();
		em.close();
		return 1;
		
	}

	@Override
	public int desvincularPizzaIngrediente(TLineaPizzaIngrediente linea) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONIngrediente ingredienteLeido = em.find(ONIngrediente.class, linea.getIngredienteId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if(ingredienteLeido == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO));
		}
		
		if(!ingredienteLeido.isActivo()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO));
		}
		
		ONPizza pizzaLeida = em.find(ONPizza.class, linea.getPizzaId(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
		
		if(pizzaLeida == null){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ENCONTRADO));
		}
		
		if(!pizzaLeida.isActivo()){
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ACTIVA));
		}
		
		List<ONPizza> pizzasConElIngrediente = ingredienteLeido.getLineasPizza();
		
		if (pizzasConElIngrediente == null || !pizzasConElIngrediente.contains(pizzaLeida)) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ASIGNADA));
		}
		
		ingredienteLeido.eliminarPizza(pizzaLeida);
		pizzaLeida.eliminarIngrediente(ingredienteLeido);

		em.getTransaction().commit();
		em.close();
		return 1;
	}
	
	@Override
	public List<TLineaPedido> mostrarProductosPorPedidoDevolver(int idPedido) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();

	    List<TLineaPedido> listaProductos = new ArrayList<>();

	    try {
	        em.getTransaction().begin();

	        // Comprobar que el pedido existe
	        ONPedido pedidoLeido = em.find(ONPedido.class, idPedido, LockModeType.OPTIMISTIC);
	        if (pedidoLeido == null) {
	            em.getTransaction().rollback();
	            throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PEDIDO_NO_EXISTE_DEVOLVER));
	        }

	        // Obtener las líneas de pedido asociadas al pedido
	        TypedQuery<ONLineaPedido> query = em.createQuery(
	            "SELECT lp FROM ONLineaPedido lp WHERE lp.pedido.id = :idPedido", ONLineaPedido.class);
	        query.setParameter("idPedido", idPedido);

	        List<ONLineaPedido> lineasPedido = query.getResultList();

	        // Comprobar que el pedido tiene productos
	        if (lineasPedido.isEmpty()) {
	            em.getTransaction().rollback();
	            throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PEDIDO_SIN_PRODUCTOS_DEVOLVER));
	        }

	        // Mapear las líneas de pedido a TLineaPedido
	        for (ONLineaPedido linea : lineasPedido) {
	            TLineaPedido tLinea = new TLineaPedido(
	                linea.getPedido().getId(),
	                linea.getProducto().getId(),
	                linea.getCantidad(),
	                linea.getPrecioUnitario()
	            );
	            listaProductos.add(tLinea);
	        }

	        em.getTransaction().commit();
	    } catch (Exception e) {
	        if (em.getTransaction().isActive()) {
	            em.getTransaction().rollback();
	        }
	        throw e;
	    } finally {
	        em.close();
	    }

	    return listaProductos;
	}

	@Override
	public List<TProductoJPA> listarPizzasPorIngrediente(int idIngrediente) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		
		List<ONPizza> pizzas;
		List<TProductoJPA> tPizzas = new ArrayList<>();
		
		ONIngrediente onIngrediente = em.find(ONIngrediente.class, idIngrediente);
		if (onIngrediente == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.INGREDIENTE_JPA_NO_EXISTE_LISTAR_PIZZAS_POR_INGREDIENTE));
		}
		
	    TypedQuery<ONPizza> query = em.createQuery(
     		"SELECT p FROM ONPizza p JOIN p.ingredientes i WHERE i.id = :idIngrediente",
    		ONPizza.class);
	    query.setParameter("idIngrediente", idIngrediente);
	    
		pizzas = query.getResultList();
		
		for (ONPizza pizza : pizzas) {
			List<TIngrediente> ingredientes = new ArrayList<>();

			for (ONIngrediente ingrediente : pizza.getIngredientes()) {
				ingredientes.add(new TIngrediente(ingrediente.getId(), ingrediente.getNombre()));
			}
			
			tPizzas.add(new TPizza(pizza.getId(), pizza.getNombre(), pizza.getPrecio(), pizza.getStock(),
					pizza.getTamano(), pizza.getMasa(), ingredientes, pizza.isActivo()));
		}
		
		em.getTransaction().commit();
		em.close();

		return tPizzas;
	}


}
