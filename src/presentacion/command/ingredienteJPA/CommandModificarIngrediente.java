package presentacion.command.ingredienteJPA;
import negocio.factoriaSA.FactoriaSA;
import negocio.ingrediente.TIngrediente;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarIngrediente implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TIngrediente ingrediente = (TIngrediente) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearIngredienteSA().modificarIngrediente(ingrediente);
			pair.setKey(Evento.MODIFICAR_INGREDIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
