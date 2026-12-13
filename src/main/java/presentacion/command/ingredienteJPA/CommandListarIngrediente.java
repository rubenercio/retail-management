package presentacion.command.ingredienteJPA;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.ingrediente.TIngrediente;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarIngrediente implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TIngrediente> res = FactoriaSA.getInstancia().crearIngredienteSA().listarIngredientes();
			pair.setKey(Evento.LISTAR_INGREDIENTES_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
