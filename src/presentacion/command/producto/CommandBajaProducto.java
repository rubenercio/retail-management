package presentacion.command.producto;

import negocio.factoriaSA.FactoriaSA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandBajaProducto implements Command{

	@Override
	public Pair<Integer, Object> execute(Object data) {

		int id = (Integer) data;
		Pair<Integer,Object> pair = new Pair<Integer,Object>(Evento.WRONG_DATA_INPUT,null);
		int respuesta;
	
		
		pair.setKey(Evento.BAJA_PRODUCTO);
		
		try{
			respuesta = FactoriaSA.getInstancia().creaProductoSA().bajaProducto(id);
			pair.setValue(respuesta);
		} catch(Exception e){
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
