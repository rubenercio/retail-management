package presentacion.command.clienteJPA;

import negocio.clienteJPA.TClienteJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandObtenerModificarClienteJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int id = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TClienteJPA res = FactoriaSA.getInstancia().crearClienteJPASA().mostrarCliente(id);
			pair.setKey(Evento.MODIFICAR_OBTENER_CLIENTE_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
