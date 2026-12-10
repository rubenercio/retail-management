package presentacion.command.empleadoJPA;


import negocio.empleadoJPA.TEmpleadoJPA;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarEmpleadoJPA implements Command{
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TEmpleadoJPA empleado = (TEmpleadoJPA) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearEmpleadoJPASA().modificarEmpleadoJPA(empleado);
			pair.setKey(Evento.MODIFICAR_EMPLEADO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}