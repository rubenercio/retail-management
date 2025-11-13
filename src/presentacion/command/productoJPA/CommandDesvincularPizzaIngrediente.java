package presentacion.command.productoJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.productoJPA.TLineaPizzaIngrediente;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDesvincularPizzaIngrediente implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TLineaPizzaIngrediente lineaPizzaIngrediente = (TLineaPizzaIngrediente) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearProductoJPASA().desvincularPizzaIngrediente(lineaPizzaIngrediente);
			pair.setKey(Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
