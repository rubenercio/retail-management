package presentacion.command.clienteJPA;

import negocio.cliente.TCliente;
import negocio.clienteJPA.TClienteJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandAltaClienteJPA  implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TClienteJPA cliente = (TClienteJPA) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearClienteJPASA().altaCliente(cliente);
			pair.setKey(Evento.ALTA_CLIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
