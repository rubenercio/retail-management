package presentacion.command.ingredienteJPA;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.ingrediente.TIngrediente;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarIngredientesPorPizza implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idPizza = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TIngrediente> res = FactoriaSA.getInstancia().crearIngredienteSA().listarIngredientesPorPizza(idPizza);
			pair.setKey(Evento.LISTAR_INGREDIENTES_JPA_POR_PIZZA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}

}
