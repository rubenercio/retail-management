package negocio.pedido;

import java.util.List;

public interface PedidoSA {
	
	public int altaPedido(TCarritoJPA carrito) throws Exception;
	public TPedido mostrarPedido(int id) throws Exception;
	public List<TPedido> listarPedidos() throws Exception;
	public List<TPedido> listarPedidosPorCliente(int idCliente) throws Exception;
	public List<TPedido> listarPedidosPorEmpleado(int idEmpleado) throws Exception;
	public List<TPedido> listarPedidosPorProducto(int idProducto) throws Exception;
	public TOADetallesPedidoJPA detallesPedido(int idPedido) throws Exception; 
	public int devolverPedido(TLineaPedido lineaPedido) throws Exception;

}
