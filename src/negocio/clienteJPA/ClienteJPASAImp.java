package negocio.clienteJPA;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.LockModeType;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import integracion.entityManagerFactory.SingEntityManagerFactory;
import negocio.pedido.ONLineaPedido;
import negocio.pedido.ONPedido;
import presentacion.controller.Evento;

public class ClienteJPASAImp implements ClienteJPASA {

	@Override
	public int altaCliente(TClienteJPA tCliente) throws Exception {
	
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		Query q = em.createNamedQuery("negocio.clienteJPA.ONCliente.findByDNI");
		q.setParameter("dni", tCliente.getDni());

		ONCliente c = null;

		try {
		    c = (ONCliente) q.getSingleResult();
		} catch (NoResultException e) {
		    // Si no se encuentra un cliente con el DNI, seguimos con la creación.
		    c = null;
		}

		if (c != null) {
		    // Si ya existe un cliente con el mismo DNI, revertimos la transacción y lanzamos la excepción.
		    em.getTransaction().rollback();
		    em.close();
		    throw new Exception(String.valueOf(Evento.CLIENTESJPA_DNI_YA_EXISTE));
		} else {
		    // Solo creamos el cliente si no existe.
		    ONCliente nuevoCliente = new ONCliente(tCliente);
		    em.persist(nuevoCliente);
		    em.getTransaction().commit();
		    em.close();
		    return nuevoCliente.getId();
		}

		
		
		
	}

	@Override
	public int bajaCliente(int idCliente) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();
	    
	    ONCliente c = em.find(ONCliente.class, idCliente);

	    if (c == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.CLIENTE_JPA_NO_EXISTE));
	    }
	    
	    if (!c.isActivo()) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.CLIENTE_JPA_NO_ACTIVO));
	    }

	    c.setActivo(false);
	    em.getTransaction().commit();
	    em.close();
	    
	    return c.getId(); 
	}



	@Override
	public int modificarCliente(TClienteJPA cliente) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONCliente c = em.find(ONCliente.class, cliente.getId());
		
		if(c!=null){
			Query q = em.createNamedQuery("negocio.clienteJPA.ONCliente.findByDNI");
			q.setParameter("dni", cliente.getDni());
			ONCliente cli;
			
			try {
				cli = (ONCliente) q.getSingleResult();
			} catch (NoResultException e) {
				cli = null;
			}
			
			if (cli == null || cli.getId() == cliente.getId()){
				if (!cliente.getDni().isEmpty())
					c.setDni(cliente.getDni());
				if (!cliente.getNombre().isEmpty())
					c.setNombre(cliente.getNombre());
				if(cliente.isActivo()) c.setActivo(true);
				em.getTransaction().commit();
				em.close();
				return cliente.getId();
			} else {
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.CLIENTESJPA_DNI_YA_EXISTE)) ;
			}
		}
		
		else{
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.CLIENTESJPA_NO_EXISTE));
		}
	}

	@Override
	public TClienteJPA mostrarCliente(int idCliente) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		ONCliente cliente = null;
		TClienteJPA tCliente = null;

		cliente = em.find(ONCliente.class, idCliente);
		if (cliente != null) {
			tCliente = new TClienteJPA(cliente.getId(), cliente.getNombre(), cliente.getDni(), cliente.isActivo());
			em.getTransaction().commit();
			em.close();
		} else {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.CLIENTE_JPA_NO_EXISTE));
		}

		return tCliente;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TClienteJPA> listarClientes() throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		List<ONCliente> clientes = new ArrayList<ONCliente>();
		List<TClienteJPA> tclientes = new ArrayList<TClienteJPA>();

		Query q = em.createNamedQuery("negocio.clienteJPA.ONCliente.findAll");

		clientes = q.getResultList();
		for (ONCliente cli : clientes) {
			tclientes.add(new TClienteJPA(cli.getId(), cli.getNombre(), cli.getDni(), cli.isActivo()));
		}
		em.getTransaction().commit();
		em.close();
		return tclientes;
	}

}
