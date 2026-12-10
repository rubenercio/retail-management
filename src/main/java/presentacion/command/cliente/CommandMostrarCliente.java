package presentacion.command.cliente;

import negocio.cliente.TCliente;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandMostrarCliente implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idCliente = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TCliente res = FactoriaSA.getInstancia().crearClienteSA().mostrarCliente(idCliente);
			pair.setKey(Evento.MOSTRAR_CLIENTE);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
