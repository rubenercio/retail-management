package presentacion.command.ingredienteJPA;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaIngrediente implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idingrediente = (int)data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearIngredienteSA().bajaIngrediente(idingrediente);
			pair.setKey(Evento.BAJA_INGREDIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
