package presentacion.command.pedido;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TLineaPedido;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDevolverPedido implements Command{
	
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TLineaPedido lineaPedidoProducto = (TLineaPedido) data;

		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearPedidoSA().devolverPedido(lineaPedidoProducto);
			pair.setKey(Evento.DEVOLVER_PEDIDO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
