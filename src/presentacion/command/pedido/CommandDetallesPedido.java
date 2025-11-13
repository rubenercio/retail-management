package presentacion.command.pedido;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TOADetallesPedidoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDetallesPedido implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			TOADetallesPedidoJPA res = FactoriaSA.getInstancia().crearPedidoSA().detallesPedido(id);
			pair.setKey(Evento.DETALLES_PEDIDO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
