package presentacion.command.productoJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.productoJPA.TProductoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarProductoJPA implements Command{

	@Override
	public Pair<Integer, Object> execute(Object data) {
		TProductoJPA producto = (TProductoJPA) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearProductoJPASA().modificarProductoJPA(producto);
			pair.setKey(Evento.MODIFICAR_PRODUCTO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
