package presentacion.command.pedido;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TPedido;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarPedidos implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TPedido> res;
		try {
			res = FactoriaSA.getInstancia().crearPedidoSA().listarPedidos();
			pair.setKey(Evento.PEDIDO_LISTAR);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
