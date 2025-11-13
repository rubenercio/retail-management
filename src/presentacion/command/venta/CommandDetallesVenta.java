package presentacion.command.venta;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TOADetallesVenta;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDetallesVenta implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			TOADetallesVenta res = FactoriaSA.getInstancia().crearVentaSA().detallesVenta(id);
			pair.setKey(Evento.DETALLES_VENTA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
