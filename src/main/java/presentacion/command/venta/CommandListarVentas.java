package presentacion.command.venta;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TVenta;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarVentas implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TVenta> res;
		try {
			res = FactoriaSA.getInstancia().crearVentaSA().listarVentas();
			pair.setKey(Evento.LISTAR_VENTAS);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
