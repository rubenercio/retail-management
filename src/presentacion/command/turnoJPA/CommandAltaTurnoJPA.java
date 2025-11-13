package presentacion.command.turnoJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.turno.TTurno;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandAltaTurnoJPA  implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TTurno turno = (TTurno) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearTurnoSA().altaTurno(turno);
			pair.setKey(Evento.ALTA_TURNO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
