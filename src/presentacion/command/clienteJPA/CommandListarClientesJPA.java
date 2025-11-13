package presentacion.command.clienteJPA;

import java.util.List;

import negocio.clienteJPA.TClienteJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarClientesJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TClienteJPA> res = FactoriaSA.getInstancia().crearClienteJPASA().listarClientes();
			pair.setKey(Evento.LISTAR_CLIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
