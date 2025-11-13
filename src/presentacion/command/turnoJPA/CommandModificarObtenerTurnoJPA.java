package presentacion.command.turnoJPA;

import negocio.factoriaSA.FactoriaSA;
import negocio.turno.TTurno;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarObtenerTurnoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int id = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TTurno res = FactoriaSA.getInstancia().crearTurnoSA().mostrarTurno(id);
			pair.setKey(Evento.MODIFICAR_OBTENER_TURNO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
