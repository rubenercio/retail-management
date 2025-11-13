package negocio.pedido;

import java.util.ArrayList;
import java.util.List;

public class TCarritoJPA {
	
	private TPedido pedido;
	List<TLineaPedido> lineasPedido;
	
	public TCarritoJPA(TPedido pedido){
		lineasPedido = new ArrayList<>();
		this.pedido = pedido;
	}

	public TPedido getPedido(){
		return pedido;
	}
	
	public void setPedido(TPedido pedido){
		this.pedido = pedido;
	}
	
	public List<TLineaPedido> getLineasPedido(){
		return lineasPedido;
	}
	
	public void setLineasPedido(List<TLineaPedido> lineasPedido){
		this.lineasPedido = lineasPedido;
	}
	
	public void addProducto(TLineaPedido lp) {
		lineasPedido.add(lp);
	}
	
	public boolean deleteProduct(int id) {
		int i = 0;
		for (TLineaPedido lp : lineasPedido) {
			if (lp.getIdProducto() == id) {
				lineasPedido.remove(i);
				return true;
			}
			i++;
		}
		return false;
	}
	
	public TLineaPedido getLineaPedidoByIdProducto(int idProducto) {
		for (TLineaPedido lp : lineasPedido)
			if (lp.getIdProducto() == idProducto)
				return lp;
		
		return null;
	}
	
}
