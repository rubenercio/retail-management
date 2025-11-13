package presentacion.command.pedido;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TPedido;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarPedidosPorEmpleado implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			List<TPedido> res = FactoriaSA.getInstancia().crearPedidoSA().listarPedidosPorEmpleado(id);
			pair.setKey(Evento.PEDIDO_LISTAR_POR_EMPLEADO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
