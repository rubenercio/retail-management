package presentacion.command.empleadoJPA;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandCalcularNominaPorTurno implements Command {

    @Override
    public Pair<Integer, Object> execute(Object data) {
        
        Pair<Integer, Double> pairInput = (Pair<Integer, Double>) data;
        Integer idTurno = pairInput.getKey();
        Double tarifaHorasExtra = pairInput.getValue();

        Pair<Integer, Object> pairOutput = new Pair<>(Evento.WRONG_DATA_INPUT, null);

        try {
            double respuesta = FactoriaSA.getInstancia().crearEmpleadoJPASA().calcularNominaDelTurno(idTurno, tarifaHorasExtra);

            pairOutput.setKey(Evento.CALCULAR_NOMINA_TURNO);
            pairOutput.setValue(respuesta);

        }catch(Exception e){
        	pairOutput.setKey(Integer.parseInt(e.getMessage()));
		}
		return pairOutput;
	}


}
