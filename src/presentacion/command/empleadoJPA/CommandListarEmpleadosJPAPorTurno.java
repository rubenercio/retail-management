package presentacion.command.empleadoJPA;

import java.util.List;

import negocio.empleadoJPA.TEmpleadoJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarEmpleadosJPAPorTurno implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int id = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TEmpleadoJPA> res = FactoriaSA.getInstancia().crearEmpleadoJPASA().listarEmpleadosJPAPorTurno(id);
			pair.setKey(Evento.LISTAR_EMPLEADOS_JPA_POR_ID_TURNO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}