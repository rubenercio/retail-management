package presentacion.command.empleadoJPA;

import negocio.empleadoJPA.TEmpleadoJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandObtenerModificarEmpleadoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int id = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TEmpleadoJPA res = FactoriaSA.getInstancia().crearEmpleadoJPASA().mostrarEmpleadoJPA(id);
			pair.setKey(Evento.MODIFICAR_OBTENER_EMPLEADO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}