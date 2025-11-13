package presentacion.command.lineaproveedorproducto;

import negocio.factoriaSA.FactoriaSA;
import negocio.lineaproveedorproducto.TLineaProveedorProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDesvincularProveedorProducto implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TLineaProveedorProducto lineaProveedorProducto = (TLineaProveedorProducto) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearLineaProveedorProductoSA().desvincularProveedorProducto(lineaProveedorProducto);
			pair.setKey(Evento.DESVINCULAR_PROVEEDOR_PRODUCTO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
