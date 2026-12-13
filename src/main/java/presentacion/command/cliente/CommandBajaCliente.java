package presentacion.command.cliente;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaCliente implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idCliente = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearClienteSA().bajaCliente(idCliente);
			pair.setKey(Evento.BAJA_CLIENTE);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
