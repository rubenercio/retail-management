package presentacion.command.turnoJPA;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaTurnoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idTurno = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearTurnoSA().bajaTurno(idTurno);
			pair.setKey(Evento.BAJA_TURNO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
