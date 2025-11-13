package presentacion.command.marca;

import negocio.factoriaSA.FactoriaSA;
import negocio.marca.TMarca;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarObtenerMarca implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		int id = (int) data;
		try {
			TMarca res = FactoriaSA.getInstancia().crearMarcaSA().mostrarMarca(id);
			pair.setKey(Evento.MODIFICAR_OBTENER_MARCA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
