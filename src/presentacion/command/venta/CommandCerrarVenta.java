package presentacion.command.venta;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TCarrito;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandCerrarVenta implements Command{
	
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TCarrito carrito = (TCarrito) data;

		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearVentaSA().altaVenta(carrito);
			pair.setKey(Evento.ALTA_VENTA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
