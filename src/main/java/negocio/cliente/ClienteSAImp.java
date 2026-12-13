package negocio.cliente;

import java.util.List;

import integracion.cliente.ClienteDAO;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import presentacion.controller.Evento;

public class ClienteSAImp implements ClienteSA {

	@Override
	public int altaCliente(TCliente cliente) throws Exception {
		int idCliente;
		Transaction transaction = TransactionManager.getInstance().createTransaction();
        transaction.start();
        
        ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
        
       
        if (cliente.getEmail().equals("")) {
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.DatosErroneos));
        }
        
        // buscar cliente por email
        TCliente clienteEmail = clienteDAO.buscarClientePorEmail(cliente.getEmail());        
        
        if (clienteEmail == null){
        	idCliente = clienteDAO.altaCliente(cliente);
        	transaction.commit();
        }
        else {
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.EmailExistente));
	    }

        return idCliente;
	}

	@Override
	public int bajaCliente(int idCliente) throws Exception {
        int res = 0;
		
        Transaction transaction = TransactionManager.getInstance().createTransaction();
        transaction.start();

        ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
        
        TCliente clienteLeido = clienteDAO.mostrarCliente(idCliente);

        if (clienteLeido == null) {
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.CLIENTE_BAJA_NO_EXISTE));
        }

        if (!clienteLeido.isActivo()) {
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.CLIENTE_BAJA_NO_ACTIVO));
        }
        
        res = clienteDAO.bajaCliente(idCliente);
        transaction.commit();

        return res;
	}

	@Override
	public int modificarCliente(TCliente cliente) throws Exception {
		int res = -1;

        Transaction transaction = TransactionManager.getInstance().createTransaction();
        transaction.start();
        
        ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
        TCliente clienteLeido = clienteDAO.mostrarCliente(cliente.getId());
        
        if (cliente.getEmail().equals("")) {
        	transaction.rollback();
        	throw new Exception(String.valueOf(Evento.CLIENTE_MODIFICAR_DATOS_ERRONEOS));
        }
        
        if(clienteLeido == null){
        	res = -2;
            transaction.rollback();
            throw new Exception(String.valueOf(Evento.CLIENTE_MODIFICAR_NO_EXISTE));
        }
        
        TCliente clienteEmail = clienteDAO.buscarClientePorEmail(cliente.getEmail());
        
        if(clienteEmail != null && clienteEmail.getId() != cliente.getId()){
        	transaction.rollback();
    		throw new Exception(String.valueOf(Evento.CLIENTE_MODIFICAR_MAIL_REPETIDO));
        }
        
        clienteDAO.modificarCliente(cliente);
        res = clienteLeido.getId();
        transaction.commit();
        
		return res;
	}

	@Override
	public TCliente mostrarCliente(int idCliente) throws Exception {
		ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		TCliente clienteLeido = null;
		clienteLeido = clienteDAO.mostrarCliente(idCliente);
		
		if (clienteLeido != null) {
			transaction.commit();
		} else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.CLIENTE_MOSTRAR_NO_EXISTE));
		}
		return clienteLeido;
	}

	@Override
	public List<TCliente> listarClientes() throws Exception {
		List<TCliente> listaClientes = null;
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
        transaction.start();
        
        ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
        listaClientes = clienteDAO.listarClientes();
        if (listaClientes != null) {
            transaction.commit();
        } else {
            transaction.rollback();
        }
        
		return listaClientes;
	}

}
