package presentacion.command.pedido;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TCarritoJPA;
import negocio.pedido.TLineaPedido;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDevolverPedidoEscogerProductos implements Command{
	
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TCarritoJPA carrito = (TCarritoJPA) data;

		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TLineaPedido> productos = FactoriaSA.getInstancia().crearProductoJPASA().mostrarProductosPorPedidoDevolver(carrito.getPedido().getId());
			Pair<TCarritoJPA, List<TLineaPedido>> res = new Pair<TCarritoJPA, List<TLineaPedido>>(carrito, productos);
			pair.setKey(Evento.MODIFICAR_PEDIDO_ESCOGER_PRODUCTOS);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
