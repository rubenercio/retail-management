package presentacion.command.query;

import negocio.empleado.TEmpleado;
import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandEmpleadoConMasVentas implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
        
        try {
            TEmpleado res = FactoriaSA.getInstancia().crearEmpleadoSA().empleadoConMasVentas();
            pair.setKey(Evento.EMPLEADO_CON_MAS_VENTAS);
            pair.setValue(res); 
        } catch (Exception e) {
            pair.setKey(Integer.parseInt(e.getMessage()));  
        }

        return pair;
	}

}
