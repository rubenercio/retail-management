package presentacion.command.productoJPA;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.productoJPA.TProductoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarPizzasPorIngrediente implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idIngrediente = (int) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TProductoJPA> res = FactoriaSA.getInstancia().crearProductoJPASA().listarPizzasPorIngrediente(idIngrediente);
			pair.setKey(Evento.LISTAR_PIZZAS_POR_INGREDIENTE);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
