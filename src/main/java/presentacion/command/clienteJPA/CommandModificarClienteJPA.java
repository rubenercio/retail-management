package presentacion.command.clienteJPA;

import negocio.clienteJPA.TClienteJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarClienteJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TClienteJPA cliente = (TClienteJPA) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearClienteJPASA().modificarCliente(cliente);
			pair.setKey(Evento.MODIFICAR_CLIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
