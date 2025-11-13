package presentacion.command.pedido;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TPedido;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandMostrarPedido implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			TPedido res = FactoriaSA.getInstancia().crearPedidoSA().mostrarPedido(id);
			pair.setKey(Evento.PEDIDO_MOSTRAR);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
