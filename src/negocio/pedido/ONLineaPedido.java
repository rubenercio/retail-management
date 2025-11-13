package negocio.pedido;

import java.io.Serializable;

import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.Version;

import negocio.productoJPA.ONProducto;

@Entity
public class ONLineaPedido implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Version
	private Long version;
	
	@EmbeddedId
	private ONLineaPedidoEmbed id;
	
	@ManyToOne
	@MapsId("id_pedido")
	private ONPedido pedido;
	
	@ManyToOne
	@MapsId("id_producto")
	private ONProducto producto;
	
	private int cantidad;
	
	private double precio_unitario;
	
	public ONLineaPedido() {
		
	}
	
	public ONLineaPedido(ONLineaPedidoEmbed id, ONPedido pedido, ONProducto producto,
			int cantidad, double precioUnitario) {
		this.id = id;
		this.pedido = pedido;
		this.producto = producto;
		this.cantidad = cantidad;
		this.precio_unitario = precioUnitario;
	}
	
	public ONLineaPedidoEmbed getId() {
		return id;
	}
	
	public void setId(ONLineaPedidoEmbed id) {
		this.id = id;
	}
	
	public ONPedido getPedido() {
		return pedido;
	}
	
	public void setPedido(ONPedido pedido) {
		this.pedido = pedido;
	}
	
	public ONProducto getProducto() {
		return producto;
	}
	
	public void setProducto(ONProducto producto) {
		this.producto = producto;
	}
	
	public int getCantidad() {
		return cantidad;
	}
	
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	
	public double getPrecioUnitario() {
		return precio_unitario;
	}
	
	public void setPrecioUnitario(double precioUnitario) {
		this.precio_unitario = precioUnitario;
	}
}
