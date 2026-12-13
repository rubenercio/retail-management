package presentacion.command.productoJPA;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.productoJPA.TProductoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarProductoJPA implements Command{

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TProductoJPA> res = FactoriaSA.getInstancia().crearProductoJPASA().listarProductoJPA();
			pair.setKey(Evento.LISTAR_PRODUCTOS_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
