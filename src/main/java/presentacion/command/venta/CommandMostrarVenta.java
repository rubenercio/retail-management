package presentacion.command.venta;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TVenta;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandMostrarVenta implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			TVenta res = FactoriaSA.getInstancia().crearVentaSA().mostrarVenta(id);
			pair.setKey(Evento.MOSTRAR_VENTA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
