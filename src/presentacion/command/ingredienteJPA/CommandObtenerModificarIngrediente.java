package presentacion.command.ingredienteJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.ingrediente.TIngrediente;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandObtenerModificarIngrediente implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int id = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TIngrediente res = FactoriaSA.getInstancia().crearIngredienteSA().mostrarIngrediente(id);
			pair.setKey(Evento.MODIFICAR_OBTENER_INGREDIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
