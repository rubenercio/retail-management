package presentacion.command.marca;

import negocio.factoriaSA.FactoriaSA;
import negocio.marca.TMarca;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandAltaMarca implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		TMarca marca = (TMarca) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearMarcaSA().altaMarca(marca);
			pair.setKey(Evento.ALTA_MARCA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		
		return pair;
	}

}
