package negocio.turno;

import java.util.ArrayList;
import java.util.List;

import integracion.entityManagerFactory.SingEntityManagerFactory;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.LockModeType;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import negocio.empleadoJPA.ONEmpleado;
import presentacion.controller.Evento;

public class TurnoSAImp implements TurnoSA{
	
	@Override
	public int altaTurno(TTurno tTurno) throws Exception {

		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		Query q = em.createNamedQuery("negocio.turno.ONTurno.findByTipo");
		q.setParameter("tipo", tTurno.getTipo());
		
		ONTurno t = null;
		
		try{
			t = (ONTurno) q.getSingleResult();
		}catch (NoResultException e) {
		    // Si no se encuentra un turno con el tipo, seguimos con la creación.
		    t = null;
		}
		
		if(t!=null){
			em.getTransaction().rollback();
		    em.close();
		    throw new Exception(String.valueOf(Evento.TURNO_JPA_YA_EXISTE));
		}
		else{
			ONTurno nuevoTurno = new ONTurno(tTurno);
			nuevoTurno.setActivo(true);
			em.persist(nuevoTurno);
		    em.getTransaction().commit();
		    em.close();
		    return nuevoTurno.getId();
		}
		
	}

	@Override
	public int bajaTurno(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONTurno t = em.find(ONTurno.class, id);
		
		if (t == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_EXISTE));
		}
		
		if (!t.isActivo()) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.TURNO_JPA_YA_DADO_BAJA));
		}
		
		List<ONEmpleado> empleados = t.getEmpleados();
		for (ONEmpleado emp : empleados) {
			em.lock(emp, LockModeType.OPTIMISTIC);
			
			if (emp.isActivo()) {
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.TURNO_JPA_CON_EMPLEADOS_ACTIVOS));
			}
		}
		
		t.setActivo(false);
		em.getTransaction().commit();
		em.close();
		
		return t.getId();

	}


	@Override
	public int modificarTurno(TTurno turno) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONTurno t = em.find(ONTurno.class, turno.getId());
		
		if(t!=null){
			Query q = em.createNamedQuery("negocio.turno.ONTurno.findByTipo");
			q.setParameter("tipo", turno.getTipo());
			ONTurno turn;
			
			try{
				turn = (ONTurno) q.getSingleResult();
			} catch (NoResultException e) {
				turn = null;
			}
			
			if(turn == null  || turn.getId() == turno.getId()){
				if(!turno.getTipo().isEmpty()) t.setTipo(turno.getTipo());
				if(turno.isActivo()) t.setActivo(true);
				
				em.getTransaction().commit();
				em.close();
				return turno.getId();
			}
			else{
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.TURNO_JPA_YA_EXISTE)) ;
			}
		}else {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_EXISTE));
		}
	}

	@Override
	public TTurno mostrarTurno(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONTurno turno = null;
		TTurno tT = null;
		
		turno = em.find(ONTurno.class, id);
		
		if (turno == null) {
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.TURNO_JPA_MOSTRAR_NO_EXISTE));
		}
		
		tT = new TTurno(turno.getId(), turno.getTipo(), turno.isActivo());
		em.getTransaction().commit();
		em.close();
		
		return tT;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TTurno> listarTurno() throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();	
		
		List<ONTurno> turnos = new ArrayList<ONTurno>();
		List<TTurno> tTurno = new ArrayList<TTurno>();
		
		Query q = em.createNamedQuery("negocio.turno.ONTurno.findAll");
		
		turnos = q.getResultList();
		
		for(ONTurno turn: turnos){
			tTurno.add(new TTurno(turn.getId(), turn.getTipo(), turn.isActivo()));
		}
		em.getTransaction().commit();
		em.close();
		return tTurno;
	}
	
	

}
