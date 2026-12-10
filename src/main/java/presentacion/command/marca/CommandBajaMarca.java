package presentacion.command.marca;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaMarca implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idMarca = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearMarcaSA().bajaMarca(idMarca);
			pair.setKey(Evento.BAJA_MARCA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
