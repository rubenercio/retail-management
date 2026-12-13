package integracion.cliente;

import java.util.List;

import negocio.cliente.TCliente;

public interface ClienteDAO {
	
	public int altaCliente(TCliente cliente);
	
	public TCliente buscarClientePorEmail(String email);
	public int bajaCliente(int idCliente);
	
	public TCliente mostrarCliente(int idCliente);
	
	public int modificarCliente(TCliente tCliente);
	
	public List<TCliente> listarClientes();

}
