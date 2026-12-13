package presentacion.command.producto;

import negocio.factoriaSA.FactoriaSA;
import negocio.producto.TProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarProducto implements Command {

    @Override
    public Pair<Integer, Object> execute(Object data) {
        TProducto producto = (TProducto) data;  
        Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
        
        try {
            int res = FactoriaSA.getInstancia().creaProductoSA().modificarProducto(producto);  
            pair.setKey(Evento.MODIFICAR_PRODUCTO);  
            pair.setValue(res);  
        } catch (Exception e) {
            pair.setKey(Integer.parseInt(e.getMessage())); 
        }

        return pair;
    }
}
