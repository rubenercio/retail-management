package presentacion.command.producto;

import java.util.List;
import negocio.factoriaSA.FactoriaSA;
import negocio.producto.TProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarProductos implements Command {

    @Override
    public Pair<Integer, Object> execute(Object data) {
        Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
        List<TProducto> res;
        
        try {
            res = FactoriaSA.getInstancia().creaProductoSA().listarProductos(); 
            pair.setKey(Evento.LISTAR_PRODUCTOS);  
            pair.setValue(res);  
        } catch (Exception e) {
            pair.setKey(Integer.parseInt(e.getMessage())); 
        }
        
        return pair;
    }
}
