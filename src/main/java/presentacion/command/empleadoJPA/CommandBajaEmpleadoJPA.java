package presentacion.command.empleadoJPA;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaEmpleadoJPA implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {

		int id = (Integer) data;
		Pair<Integer,Object> pair = new Pair<Integer,Object>(Evento.WRONG_DATA_INPUT,null);
		int respuesta;
	
		
		pair.setKey(Evento.BAJA_EMPLEADO_JPA);
		
		try{
			respuesta = FactoriaSA.getInstancia().crearEmpleadoJPASA().bajaEmpleadoJPA(id);
			pair.setValue(respuesta);
		} catch(Exception e){
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
