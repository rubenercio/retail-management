package negocio.cliente;

import java.util.List;
public interface ClienteSA {
	public int altaCliente(TCliente cliente) throws Exception;
	public int bajaCliente(int idCliente) throws Exception;
	public int modificarCliente(TCliente cliente) throws Exception;
	public TCliente mostrarCliente(int idCliente) throws Exception;
	public List<TCliente> listarClientes() throws Exception;
}
