package presentacion.command.empleado;

import negocio.factoriaSA.FactoriaSA;
import negocio.empleado.TEmpleado;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandMostrarEmpleado implements Command {

    @Override
    public Pair<Integer, Object> execute(Object data) {
        Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
        int id = (int) data;  
        
        try {
            TEmpleado res = FactoriaSA.getInstancia().crearEmpleadoSA().mostrarEmpleado(id);  
            pair.setKey(Evento.MOSTRAR_EMPLEADO);  
            pair.setValue(res);  
        } catch (Exception e) {
            pair.setKey(Integer.parseInt(e.getMessage()));  
        }

        return pair;
    }
}
