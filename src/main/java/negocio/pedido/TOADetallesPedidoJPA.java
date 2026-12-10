package negocio.pedido;

import java.util.List;

public class TOADetallesPedidoJPA {
	private TPedido pedido; 
	private List<TLineaPedido> lineaPedido;
	
	public TOADetallesPedidoJPA(TPedido pedido, List<TLineaPedido> lineaPedido) {
		this.pedido = pedido; 
		this.lineaPedido = lineaPedido; 
	}
	
	public TPedido getPedido() {
		return pedido;
	}
	public void setPedido(TPedido pedido) {
		this.pedido = pedido;
	}
	public List<TLineaPedido> getLineaPedido() {
		return lineaPedido;
	}
	public void setLineaPedido(List<TLineaPedido> lineaPedido) {
		this.lineaPedido = lineaPedido;
	} 
}
