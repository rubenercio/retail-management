package presentacion.command.query;

import negocio.factoriaSA.FactoriaSA;
import negocio.producto.TProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandProductoMasVendido implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
        
        try {
            TProducto res = FactoriaSA.getInstancia().creaProductoSA().productoMasVendido();
            pair.setKey(Evento.PRODUCTO_MAS_VENDIDO);
            pair.setValue(res); 
        } catch (Exception e) {
            pair.setKey(Integer.parseInt(e.getMessage()));  
        }

        return pair;
	}

}
