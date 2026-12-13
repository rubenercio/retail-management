package presentacion.command.empleado;

import negocio.empleado.TEmpleado;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandAltaEmpleado implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TEmpleado empleado = (TEmpleado) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearEmpleadoSA().altaEmpleado(empleado);
			pair.setKey(Evento.ALTA_EMPLEADO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
