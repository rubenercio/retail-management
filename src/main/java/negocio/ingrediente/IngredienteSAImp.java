package negocio.ingrediente;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import integracion.entityManagerFactory.SingEntityManagerFactory;

import negocio.productoJPA.ONPizza;

import presentacion.controller.Evento;

public class IngredienteSAImp implements IngredienteSA{

	@Override
	public int altaIngrediente(TIngrediente tIngrediente) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		int res = -2;
		
		try{
			//Validar que le nombre del ingrediente no esté vacío
			if(tIngrediente.getNombre() == null || tIngrediente.getNombre().isEmpty()){
				throw new Exception(String.valueOf(Evento.INGREDIENTE_NOMBRE_VACIO));
			}
			
			//Combprobar si existe un ingrediente con el mismo nombre activo
			Query query = em.createNamedQuery("negocio.ingrediente.ONIngrediente.findByNombre",
					ONIngrediente.class
			);
			query.setParameter("nombre", tIngrediente.getNombre());
			ONIngrediente ing = null;
			try{
				
				ing = (ONIngrediente) query.getSingleResult();
			}catch (NoResultException e) {
			    // Si no se encuentra un turno con el tipo, seguimos con la creación.
			    ing = null;
			}
			
			if(ing != null){
				if(ing.isActivo())
					throw new Exception(String.valueOf(Evento.INGREDIENTE_YA_DADO_DE_ALTA));
				else{
					ing.setActivo(true);
					em.merge(ing);
					em.getTransaction().commit();
					return ing.getId();
				}
			}
			
			//Crear un nuevo ingrediente
			ONIngrediente nuevoIngrediente = new ONIngrediente();
			nuevoIngrediente.setNombre(tIngrediente.getNombre());
			nuevoIngrediente.setActivo(true);
			em.persist(nuevoIngrediente);
			em.getTransaction().commit();
			res = nuevoIngrediente.getId();
			
		}
		catch(Exception e){
			if(em.getTransaction().isActive()){
				em.getTransaction().rollback();
			}
			throw e;
		}
		finally{
			em.close();
		}
		
		return res;
	}

	@Override
	public int bajaIngrediente(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		int res = -2;
		
		try{
			//Buscar ingrediente por nombre
			ONIngrediente onIngrediente = em.find(ONIngrediente.class, id);
			if(onIngrediente == null){
				throw new Exception(String.valueOf(Evento.INGREDIENTE_JPA_NO_EXISTE));
			}
			
			
			if(!onIngrediente.isActivo()){
				throw new Exception(String.valueOf(Evento.INGREDIENTE_YA_DADO_DE_BAJA));
			}
			
			//Desactivar el ingrediente
			onIngrediente.setActivo(false);
			em.merge(onIngrediente);
			em.getTransaction().commit();
			res = id;
			
		}
		catch(Exception e){
			if(em.getTransaction().isActive()){
				em.getTransaction().rollback();
			}
			throw e;
		}
		finally{
			em.close();
		}
		
		return res;
	}

	@Override
	public int modificarIngrediente(TIngrediente ingrediente) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();
	    int res = -2;
	    
        if (ingrediente.getNombre() == null || ingrediente.getNombre().isEmpty()) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.INGREDIENTE_NOMBRE_VACIO));
        }

        ONIngrediente onIngrediente = em.find(ONIngrediente.class, ingrediente.getId());
        if (onIngrediente == null) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.INGREDIENTE_NO_EXISTE));
        }

        Query query = em.createNamedQuery("negocio.ingrediente.ONIngrediente.findAll");
        List<ONIngrediente> ingredientes = query.getResultList();

        for (ONIngrediente ing : ingredientes) {
            if (ing.getNombre().equalsIgnoreCase(ingrediente.getNombre()) && ing.getId() != ingrediente.getId()) {
                em.getTransaction().rollback();
                em.close();
                throw new Exception(String.valueOf(Evento.INGREDIENTE_NOMBRE_DUPLICADO));
            }
        }

        if (onIngrediente.isActivo() && !ingrediente.isActivo()) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.INGREDIENTE_MODIFICAR_NO_ACTIVO));
        }

        onIngrediente.setNombre(ingrediente.getNombre());
        onIngrediente.setActivo(ingrediente.isActivo());

        em.merge(onIngrediente);

        em.getTransaction().commit();

        res = ingrediente.getId();
	    
	    return res;
	}

	@Override
	public TIngrediente mostrarIngrediente(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		ONIngrediente ingrediente = null;
		TIngrediente tIngrediente = null;

		ingrediente = em.find(ONIngrediente.class, id);
		if (ingrediente != null) {
			tIngrediente = new TIngrediente(ingrediente.getId(), ingrediente.getNombre(), ingrediente.isActivo());
			em.getTransaction().commit();
			em.close();
		} else {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.INGREDIENTE_JPA_MOSTRAR_NO_EXISTE));
		}

		return tIngrediente;
	}

	@Override
	public List<TIngrediente> listarIngredientes() throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		List<ONIngrediente> ingredientes = new ArrayList<ONIngrediente>();
		List<TIngrediente> tIngredientes = new ArrayList<TIngrediente>();

		Query q = em.createNamedQuery("negocio.ingrediente.ONIngrediente.findAll");

		ingredientes = q.getResultList();
		
		for (ONIngrediente ingrediente : ingredientes) {
			tIngredientes.add(new TIngrediente(ingrediente.getId(), ingrediente.getNombre(), ingrediente.isActivo()));
		}
		em.getTransaction().commit();
		em.close();
		return tIngredientes;
	}

	@Override
	public List<TIngrediente> listarIngredientesPorPizza(int idPizza) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		List<TIngrediente> tIngredientes = new ArrayList<>();
		try{
			em.getTransaction().begin();
			//Comprueba que la pizza existe
			ONPizza onPizza = em.find(ONPizza.class, idPizza);
			if(onPizza == null){
				throw new Exception(String.valueOf(Evento.INGREDIENTE_JPA_LISTAR_PIZZA_NO_EXISTE));
			}
			
			Query query = em.createQuery(
					"SELECT i FROM ONIngrediente i JOIN i.pizzas p WHERE p.id = :idPizza AND i.activo = true",
					ONIngrediente.class
			);
			query.setParameter("idPizza",  idPizza);
			List<ONIngrediente> ingredientes = query.getResultList();
			
			//Convertir ONIngrediente a TIngrediente
			for(ONIngrediente ingrediente : ingredientes){
				tIngredientes.add(new TIngrediente(ingrediente.getId(), ingrediente.getNombre(), ingrediente.isActivo()));
			}
			
			em.getTransaction().commit();
			
		}
		catch(Exception e){
			if(em.getTransaction().isActive()){
				em.getTransaction().rollback();
			}
			throw e;
		}
		finally{
			em.close();
		}
		return tIngredientes;
	}

	

}
