package presentacion.command.productoJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.productoJPA.TProductoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandMostrarProductoJPA implements Command{

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idProducto = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TProductoJPA res = FactoriaSA.getInstancia().crearProductoJPASA().mostrarProductoJPA(idProducto);
			pair.setKey(Evento.MOSTRAR_PRODUCTO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
