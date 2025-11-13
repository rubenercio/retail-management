package negocio.productoJPA;

import java.util.List;

import negocio.pedido.TLineaPedido;

public interface ProductoJPASA {
	
	int altaProductoJPA(TProductoJPA tProductoJPA) throws Exception;
	int bajaProductoJPA(int id) throws Exception;
	int modificarProductoJPA(TProductoJPA tProductoJPA) throws Exception;
	TProductoJPA mostrarProductoJPA(int id) throws Exception;
	List<TProductoJPA> listarProductoJPA() throws Exception;
	List<TProductoJPA> listarProductosJPAPorPedido(int idPedido) throws Exception;
	List<TProductoJPA> listarPizzasPorIngrediente(int idIngrediente) throws Exception;
	public int vincularPizzaIngrediente(TLineaPizzaIngrediente linea) throws Exception;
	public int desvincularPizzaIngrediente(TLineaPizzaIngrediente linea) throws Exception;
	public List<TLineaPedido> mostrarProductosPorPedidoDevolver(int idPedido) throws Exception;

}
