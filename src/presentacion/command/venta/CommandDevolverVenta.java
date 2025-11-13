package presentacion.command.venta;

import negocio.factoriaSA.FactoriaSA;
import negocio.venta.TCarrito;
import negocio.venta.TLineaVentaProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDevolverVenta implements Command{
	
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TLineaVentaProducto lineaVentaProducto = (TLineaVentaProducto) data;

		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearVentaSA().devolverVenta(lineaVentaProducto);
			pair.setKey(Evento.DEVOLVER_VENTA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
