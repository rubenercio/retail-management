package negocio.empleado;

import java.util.List;

import integracion.empleado.EmpleadoDAO;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.query.FactoriaQuery;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import integracion.venta.VentaDAO;
import negocio.venta.TVenta;
import presentacion.controller.Evento;

public class EmpleadoSAImp implements EmpleadoSA{

	@Override
	public int altaEmpleado(TEmpleado tEmpleado) throws Exception {
		int idEmpleado;

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();

        EmpleadoDAO daoEmpleado = FactoriaDAO.getInstancia().crearEmpleadoDAO();
        
        String formatoDNI = "\\d{8}[A-Z]";

        if (!tEmpleado.getDNI().matches(formatoDNI)){
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.EMPLEADO_DNI_FORMATO_ERRONEO));
        } else if (tEmpleado.getSalario() <= 0) {
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.EMPLEADO_SALARIO_NEGATIVO));
        } else if (tEmpleado.getNombre().trim().equals("")) {
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EMPLEADO_ALTA_FORMATO_ERRONEO));
        }
        
        // Validación específica para TEmpleadoTiempoCompleto
        if (tEmpleado instanceof TEmpleadoTiempoCompleto) {
            TEmpleadoTiempoCompleto empleadoTiempoCompleto = (TEmpleadoTiempoCompleto) tEmpleado;
            if (empleadoTiempoCompleto.getHorasExtra() < 0) {
                transaction.rollback();
                throw new Exception(String.valueOf(Evento.EMPLEADO_HORAS_EXTRA_NEGATIVO));
            }
        }

        // Validación específica para TEmpleadoTiempoParcial
        if (tEmpleado instanceof TEmpleadoTiempoParcial) {
            TEmpleadoTiempoParcial empleadoTiempoParcial = (TEmpleadoTiempoParcial) tEmpleado;
            if (empleadoTiempoParcial.getNumHoras() < 0) {
                transaction.rollback();
                throw new Exception(String.valueOf(Evento.EMPLEADO_NUM_HORAS_NEGATIVO));
            }
        }

        
        TEmpleado DNIEmp = daoEmpleado.mostrarEmpleadoPorDNI(tEmpleado.getDNI());
        
        if (DNIEmp != null) {
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EMPLEADO_ALTA_DNI_REPETIDO));
        }
        
        idEmpleado = daoEmpleado.altaEmpleado(tEmpleado);
        transaction.commit();

        return idEmpleado;
	}

	@Override
	public int bajaEmpleado(int idEmpleado) throws Exception {
		int res = 0;
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();

        EmpleadoDAO empleadoDAO = FactoriaDAO.getInstancia().crearEmpleadoDAO();
        VentaDAO daoSeccion = FactoriaDAO.getInstancia().crearVentaDAO();
        TEmpleado empleadoLeido = empleadoDAO.mostrarEmpleadoPorId(idEmpleado);

        if (empleadoLeido == null) {
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.EMPLEADO_BAJA_NO_EXISTE));
        }

        if (!empleadoLeido.isActivo()) {
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.EMPLEADO_BAJA_NO_ACTIVO));
        }
        
        
        res = empleadoDAO.bajaEmpleado(idEmpleado);
        transaction.commit();

        return res;
	}

	@Override
	public int modificarEmpleado(TEmpleado tEmpleado) throws Exception {
 		int res = -1;

 		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();

        EmpleadoDAO empleadoDAO = FactoriaDAO.getInstancia().crearEmpleadoDAO();
        TEmpleado empleadoLeido = empleadoDAO.mostrarEmpleadoPorId(tEmpleado.getId());
        
        String formatoDNI = "\\d{8}[A-Z]";
        
        if (!tEmpleado.getDNI().matches(formatoDNI)){
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.EMPLEADO_DNI_FORMATO_ERRONEO));
        } else if (tEmpleado.getSalario() <= 0) {
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.EMPLEADO_SALARIO_NEGATIVO));
        } else if (tEmpleado.getNombre().trim().equals("")) {
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_FORMATO_ERRONEO));
        }
        

    	if (!tEmpleado.getDNI().matches(formatoDNI) || tEmpleado.getNombre().trim().equals("") || tEmpleado.getSalario() <= 0){
    		transaction.rollback();
            throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_FORMATO_ERRONEO));
    	}
    	
    	 // Validación específica para TEmpleadoTiempoCompleto
        if (tEmpleado instanceof TEmpleadoTiempoCompleto) {
            TEmpleadoTiempoCompleto empleadoTiempoCompleto = (TEmpleadoTiempoCompleto) tEmpleado;
            if (empleadoTiempoCompleto.getHorasExtra() < 0) {
                transaction.rollback();
                throw new Exception(String.valueOf(Evento.EMPLEADO_HORAS_EXTRA_NEGATIVO));
            }
        }

        // Validación específica para TEmpleadoTiempoParcial
        if (tEmpleado instanceof TEmpleadoTiempoParcial) {
            TEmpleadoTiempoParcial empleadoTiempoParcial = (TEmpleadoTiempoParcial) tEmpleado;
            if (empleadoTiempoParcial.getNumHoras() < 0) {
                transaction.rollback();
                throw new Exception(String.valueOf(Evento.EMPLEADO_NUM_HORAS_NEGATIVO));
            }
        }
    	
    	if (empleadoLeido == null) {
    		transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_EXISTENTE));
    	}
		 
    	if (empleadoLeido.isActivo() && !tEmpleado.isActivo()) {
	      	transaction.rollback();
	      	throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_NO_ACTIVO));
	      }
       
        TEmpleado empleadoDNI = empleadoDAO.mostrarEmpleadoPorDNI(tEmpleado.getDNI());
        if (empleadoDNI != null && empleadoDNI.getId() != tEmpleado.getId()){
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EMPLEADO_MODIFICAR_DNI_INVALIDO));
        }

        //     tEmpleado.setActivo(true);
        empleadoDAO.modificarEmpleado(tEmpleado);
        res = empleadoLeido.getId();
        transaction.commit();

        return res;
	}

	@Override
	public TEmpleado mostrarEmpleado(int idEmpleado) throws Exception {

        TEmpleado respuesta = null;

        Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();

        EmpleadoDAO daoEmpleado = FactoriaDAO.getInstancia().crearEmpleadoDAO();
        respuesta = daoEmpleado.mostrarEmpleadoPorId(idEmpleado);

        if (respuesta != null) {
            transaction.commit();
        } else {
            respuesta = null;
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.EMPLEADO_MOSTRAR_NO_EXISTE));
        }

        return respuesta;
	}

	@Override
	public List<TEmpleado> listarEmpleado() throws Exception {
		
		 List<TEmpleado> listaEmpleados = null;

		 Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();

        EmpleadoDAO daoEmpleado = FactoriaDAO.getInstancia().crearEmpleadoDAO();
        listaEmpleados = daoEmpleado.listarEmpleados();

        if (listaEmpleados != null) {
            transaction.commit();
        } else {
            transaction.rollback();
        }

        return listaEmpleados;
	}

	@Override
	public TEmpleado empleadoConMasVentas() throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();
		
		TEmpleado empleado = (TEmpleado) FactoriaQuery.getInstancia().createQuery("empleadoConMasVentas").execute(null);
		transaction.commit();
		
		return empleado;
	}


}
