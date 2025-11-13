package presentacion.command.marca;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.marca.TMarca;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarMarcas implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TMarca> res;
		try {
			res = FactoriaSA.getInstancia().crearMarcaSA().listarMarca();
			pair.setKey(Evento.LISTAR_MARCAS);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
	

}
