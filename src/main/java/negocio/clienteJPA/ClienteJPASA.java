package negocio.clienteJPA;

import java.util.List;

public interface ClienteJPASA {
	
	public int altaCliente(TClienteJPA cliente) throws Exception;
	public int bajaCliente(int idCliente) throws Exception;
	public int modificarCliente(TClienteJPA cliente) throws Exception;
	public TClienteJPA mostrarCliente(int idCliente) throws Exception;
	public List<TClienteJPA> listarClientes() throws Exception;
}
