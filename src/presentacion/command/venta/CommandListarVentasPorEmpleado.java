package presentacion.command.venta;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TVenta;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarVentasPorEmpleado implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			List<TVenta> res = FactoriaSA.getInstancia().crearVentaSA().listarVentasPorEmpleado(id);
			pair.setKey(Evento.LISTAR_VENTAS_POR_EMPLEADO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
