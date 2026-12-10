package presentacion.command.turnoJPA;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.turno.TTurno;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarTurnoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TTurno> res = FactoriaSA.getInstancia().crearTurnoSA().listarTurno();
			pair.setKey(Evento.LISTAR_TURNO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
