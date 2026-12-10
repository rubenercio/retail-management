package presentacion.command.cliente;

import negocio.cliente.TCliente;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandAltaCliente implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		TCliente cliente = (TCliente) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearClienteSA().altaCliente(cliente);
			pair.setKey(Evento.ALTA_CLIENTE);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
	
}
