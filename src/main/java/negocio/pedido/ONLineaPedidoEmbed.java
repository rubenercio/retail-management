package negocio.pedido;

import java.io.Serializable;
import java.util.Objects;

import javax.persistence.Embeddable;
import javax.persistence.Version;

@Embeddable
public class ONLineaPedidoEmbed implements Serializable {
	private static final long serialVersionUID = 1L;
	
	
	private int id_pedido;
	private int id_producto;
	
	public ONLineaPedidoEmbed() {
		
	}
	
	public ONLineaPedidoEmbed(int idPedido, int idProducto) {
		this.id_pedido = idPedido;
		this.id_producto = idProducto;
	}
	
	public int getIdPedido() {
		return id_pedido;
	}
	
	public void setIdPedido(int idPedido) {
		this.id_pedido = idPedido;
	}
	
	public int getIdProducto() {
		return id_producto;
	}
	
	public void setIdProducto(int idProducto) {
		this.id_producto = idProducto;
	}
	
	@Override
	public boolean equals(Object o) {
		if (this == o) {
            return true; // Comparación por referencia.
        }
        if (o == null || getClass() != o.getClass()) {
            return false; // Comparación por tipo de clase.
        }
        ONLineaPedidoEmbed that = (ONLineaPedidoEmbed) o;
        return id_pedido == that.id_pedido && id_producto == that.id_producto;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(id_pedido, id_producto);
	}
}
