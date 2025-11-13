package negocio.empleadoJPA;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.LockModeType;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import integracion.entityManagerFactory.SingEntityManagerFactory;

import negocio.turno.ONTurno;
import presentacion.controller.Evento;

public class EmpleadoJPASAImp implements EmpleadoJPASA {

	@Override
	public int altaEmpleadoJPA(TEmpleadoJPA tEmpleadoJPA) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		String formatoDNI = "\\d{8}[A-Z]";

        if (!tEmpleadoJPA.getDNI().matches(formatoDNI)){
        	throw new Exception(String.valueOf(Evento.EMPLEADO_DNI_FORMATO_ERRONEO_JPA));
        }
		if ( tEmpleadoJPA.getSalario()<0) {
			throw new Exception(String.valueOf(Evento.EMPLEADO_SALARIO_NEGATIVO_JPA));
		}
		
		
		Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findByDni");
		q.setParameter("dni", tEmpleadoJPA.getDNI());
		
		ONEmpleado emp;
		
		try{
			emp = (ONEmpleado) q.getSingleResult();
		}catch(NoResultException ee){
			emp = null;
		}
		 
		if(emp==null){
			ONTurno tur = em.find(ONTurno.class, tEmpleadoJPA.getIdTurno(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
			if(tur==null){
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_EXISTE));
			}
			else if(!tur.isActivo()){
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_ACTIVO));
			}
			
			if(tEmpleadoJPA instanceof TEmpleadoTiempoCompletoJPA){
				ONEmpleadoTiempoCompleto emple = new ONEmpleadoTiempoCompleto((TEmpleadoTiempoCompletoJPA) tEmpleadoJPA);
				if ( ((TEmpleadoTiempoCompletoJPA) tEmpleadoJPA).getNumHoras()<0) {
					throw new Exception(String.valueOf(Evento.EMPLEADO_NUMHORAS_NEGATIVO_JPA));
				}
				emple.setActivo(true);
				em.persist(emple);
				em.getTransaction().commit();
				em.close();
				return emple.getId();
			}
			else{
				ONEmpleadoTiempoParcial emple = new ONEmpleadoTiempoParcial((TEmpleadoTiempoParcialJPA) tEmpleadoJPA);
				if ( ((TEmpleadoTiempoParcialJPA) tEmpleadoJPA).getNumHoras()<0) {
					throw new Exception(String.valueOf(Evento.EMPLEADO_NUMHORASExtra_NEGATIVO_JPA));
				}
				emple.setActivo(true);
				em.persist(emple);
				em.getTransaction().commit();
				em.close();
				return emple.getId();
			}
			
		}
		else{
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.EMPLEADO_ALTA_DNI_REPETIDO_JPA));
		}
		
	}


	
	@Override
	public int bajaEmpleadoJPA(int id) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();
	    
	    ONEmpleado e = em.find(ONEmpleado.class, id);

	    if (e == null) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.EMPLEADO_BAJA_NO_EXISTE_JPA));
	    }

	    if (!e.isActivo()) {
	        em.getTransaction().rollback();
	        em.close();
	        throw new Exception(String.valueOf(Evento.EMPLEADO_BAJA_NO_ACTIVO_JPA));
	    }

	    e.setActivo(false);
	    em.getTransaction().commit();
	    em.close();
	    
	    return e.getId(); 
	}


	@Override
	public int modificarEmpleadoJPA(TEmpleadoJPA tEmpleadoJPA) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		String formatoDNI = "\\d{8}[A-Z]";

        if (!tEmpleadoJPA.getDNI().matches(formatoDNI)){
        	throw new Exception(String.valueOf(Evento.EMPLEADO_DNI_FORMATO_ERRONEO_JPA));
        }
		if ( tEmpleadoJPA.getSalario()<0) {
			throw new Exception(String.valueOf(Evento.EMPLEADO_SALARIO_NEGATIVO_JPA));
		}
		
		
		
		ONEmpleado e = em.find(ONEmpleado.class, tEmpleadoJPA.getId());
		
		if(e!=null){
			Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findByDni");
			q.setParameter("dni", tEmpleadoJPA.getDNI());
			
			ONEmpleado emp;
			
			try{
				emp = (ONEmpleado) q.getSingleResult();
			} catch (NoResultException ee) {
				emp = null;
			}
			
			if (emp == null || emp.getId() == tEmpleadoJPA.getId()){
				
				ONTurno tur = em.find(ONTurno.class, tEmpleadoJPA.getIdTurno(), LockModeType.OPTIMISTIC_FORCE_INCREMENT);
				if(tur==null){
					em.getTransaction().rollback();
					em.close();
					throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_EXISTE));
				}
				else if(!tur.isActivo()){
					em.getTransaction().rollback();
					em.close();
					throw new Exception(String.valueOf(Evento.TURNO_JPA_NO_ACTIVO));
				}
								
				if(tEmpleadoJPA instanceof TEmpleadoTiempoCompletoJPA){
					ONEmpleadoTiempoCompleto emple = em.find(ONEmpleadoTiempoCompleto.class, tEmpleadoJPA.getId());
					if ( ((TEmpleadoTiempoCompletoJPA) tEmpleadoJPA).getNumHoras()<0) {
						throw new Exception(String.valueOf(Evento.EMPLEADO_NUMHORAS_NEGATIVO_JPA));
					}
					emple.setNumHoras(((TEmpleadoTiempoCompletoJPA) tEmpleadoJPA).getNumHoras());
					emple.setActivo(tEmpleadoJPA.isActivo());
					emple.setDni(tEmpleadoJPA.getDNI());
					emple.setNombre(tEmpleadoJPA.getNombre());
					emple.setSalario(tEmpleadoJPA.getSalario());
					emple.setIdTurno(tEmpleadoJPA.getIdTurno());
					em.getTransaction().commit();
					em.close();
					return emple.getId();
				}
				else{
					ONEmpleadoTiempoParcial emple = em.find(ONEmpleadoTiempoParcial.class, tEmpleadoJPA.getId());
					if ( ((TEmpleadoTiempoParcialJPA) tEmpleadoJPA).getNumHoras()<0) {
						throw new Exception(String.valueOf(Evento.EMPLEADO_NUMHORASExtra_NEGATIVO_JPA));
					}
					emple.setActivo(tEmpleadoJPA.isActivo());
					emple.setDni(tEmpleadoJPA.getDNI());
					emple.setNombre(tEmpleadoJPA.getNombre());
					emple.setSalario(tEmpleadoJPA.getSalario());
					emple.setIdTurno(tEmpleadoJPA.getIdTurno());
					emple.setNumHoras(((TEmpleadoTiempoParcialJPA) tEmpleadoJPA).getNumHoras());
					em.getTransaction().commit();
					em.close();
					return emple.getId();
				}
			} else {
				em.getTransaction().rollback();
				em.close();
				throw new Exception(String.valueOf(Evento.EMPLEADO_JPA_YA_EXISTE)) ;
			}
		}else{
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_EXISTE_JPA));
		}
	
	}

	@Override
	public TEmpleadoJPA mostrarEmpleadoJPA(int id) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		ONEmpleado empleado = null;
		TEmpleadoJPA tEmpleado = null;
		
		empleado = em.find(ONEmpleado.class, id);
		
		if(empleado!=null){
			if(empleado instanceof ONEmpleadoTiempoCompleto){
				ONEmpleadoTiempoCompleto et = em.find(ONEmpleadoTiempoCompleto.class, empleado.getId());
				tEmpleado = new TEmpleadoTiempoCompletoJPA(et.getId(), et.getNombre(),et.getDni(), et.getSalario(), et.getNumHoras(), et.isActivo(),  et.getIdTurno());
			}
			else{
				ONEmpleadoTiempoParcial ep = em.find(ONEmpleadoTiempoParcial.class, empleado.getId());
				tEmpleado = new TEmpleadoTiempoParcialJPA(ep.getId(), ep.getNombre(), ep.getDni(), ep.getSalario(), ep.getNumHoras(), ep.isActivo(),  ep.getIdTurno());
			}
		}
		else{
			em.getTransaction().rollback();
			em.close();
			throw new Exception(String.valueOf(Evento.EMPLEADO_JPA_NO_EXISTE));
		}
		
		return tEmpleado;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<TEmpleadoJPA> listarEmpleadoJPA() throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		List<ONEmpleado> empleados = new ArrayList<ONEmpleado>();
		List<TEmpleadoJPA> tEmpleados = new ArrayList<TEmpleadoJPA>();
		
		Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findAll");
		empleados = q.getResultList();
		
		try{
			
			for(ONEmpleado emp : empleados){
				if(emp instanceof ONEmpleadoTiempoCompleto){
					ONEmpleadoTiempoCompleto etc = em.find(ONEmpleadoTiempoCompleto.class, emp.getId());
					tEmpleados.add(new TEmpleadoTiempoCompletoJPA(etc.getId(), etc.getNombre(), etc.getDni(), etc.getSalario(), etc.getNumHoras(), etc.isActivo(), etc.getIdTurno()));
				}else{
					ONEmpleadoTiempoParcial etc = em.find(ONEmpleadoTiempoParcial.class, emp.getId());
					tEmpleados.add(new TEmpleadoTiempoParcialJPA(etc.getId(), etc.getNombre(), etc.getDni(), etc.getSalario(), etc.getNumHoras(), etc.isActivo(), etc.getIdTurno()));
				}
			}
			em.getTransaction().commit();
			return tEmpleados;
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} finally {
			em.close();
		}
	}

	@Override
	public List<TEmpleadoJPA> listarEmpleadosJPAPorTurno(int idTurno) throws Exception {
		EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();
		
		List<ONEmpleado> empleados = new ArrayList<ONEmpleado>();
		List<TEmpleadoJPA> tEmpleados = new ArrayList<TEmpleadoJPA>();
		
		Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findByTurnoId");
	//	Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findByTurnoId");
		q.setParameter("idTurno", idTurno); // Aquí el nombre debe coincidir con el de la consulta

		empleados = q.getResultList();
		
		try{
			
			for(ONEmpleado emp : empleados){
				if(emp instanceof ONEmpleadoTiempoCompleto){
					ONEmpleadoTiempoCompleto etc = em.find(ONEmpleadoTiempoCompleto.class, emp.getId());
					tEmpleados.add(new TEmpleadoTiempoCompletoJPA(etc.getId(), etc.getNombre(), etc.getDni(), etc.getSalario(), etc.getNumHoras(), etc.isActivo(), etc.getIdTurno()));
				}else{
					ONEmpleadoTiempoParcial etc = em.find(ONEmpleadoTiempoParcial.class, emp.getId());
					tEmpleados.add(new TEmpleadoTiempoParcialJPA(etc.getId(), etc.getNombre(), etc.getDni(), etc.getSalario(), etc.getNumHoras(), etc.isActivo(), etc.getIdTurno()));
				}
			}
			em.getTransaction().commit();
			return tEmpleados;
		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			throw e;
		} finally {
			em.close();
		}
	}



	@Override
	public double calcularNominaDelTurno(int idTurno, double tarifaHorasExtra) throws Exception {
	    EntityManagerFactory emf = SingEntityManagerFactory.getInstance().getEntityManagerFactory();
	    EntityManager em = emf.createEntityManager();
	    em.getTransaction().begin();

	    double nominaTotal = 0.0;

	    if(tarifaHorasExtra <= 0){
	    	em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.CALCULAR_NOMINA_NO_POSITIVO));
	    }
        ONTurno turno = em.find(ONTurno.class, idTurno);
        if (turno == null) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.CALCULAR_NOMINA_TURNO_JPA_NO_EXISTE));
        }

        if (!turno.isActivo()) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.CALCULAR_NOMINA_TURNO_JPA_NO_ACTIVO));
        }

        Query q = em.createNamedQuery("negocio.empleado.ONEmpleado.findByTurnoId");
        q.setParameter("idTurno", idTurno);

        List<ONEmpleado> empleados = q.getResultList();

        if (empleados.isEmpty()) {
            em.getTransaction().rollback();
            em.close();
            throw new Exception(String.valueOf(Evento.CALCULAR_NOMINA_TURNO_SIN_EMPLEADOS));
        }

        for (ONEmpleado emp : empleados) {
                nominaTotal += emp.calcularNomina(tarifaHorasExtra);
        }

        em.getTransaction().commit();
	   

	    return nominaTotal;
	}



}