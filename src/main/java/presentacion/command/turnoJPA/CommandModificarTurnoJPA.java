package presentacion.command.turnoJPA;

import negocio.clienteJPA.TClienteJPA;
import negocio.factoriaSA.FactoriaSA;
import negocio.turno.TTurno;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarTurnoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TTurno cliente = (TTurno) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearTurnoSA().modificarTurno(cliente);
			pair.setKey(Evento.MODIFICAR_TURNO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
