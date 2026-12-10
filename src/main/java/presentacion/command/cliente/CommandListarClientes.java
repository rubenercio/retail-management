package presentacion.command.cliente;

import java.util.List;

import negocio.cliente.TCliente;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarClientes implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TCliente> res = FactoriaSA.getInstancia().crearClienteSA().listarClientes();
			pair.setKey(Evento.LISTAR_CLIENTES);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
