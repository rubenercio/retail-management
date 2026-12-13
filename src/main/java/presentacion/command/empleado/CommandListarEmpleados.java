package presentacion.command.empleado;

import java.util.List;

import negocio.empleado.TEmpleado;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarEmpleados implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TEmpleado> res;
		try {
			res = FactoriaSA.getInstancia().crearEmpleadoSA().listarEmpleado();
			pair.setKey(Evento.LISTAR_EMPLEADOS);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
}
