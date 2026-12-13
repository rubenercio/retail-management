package presentacion.command.producto;
import java.util.List;
import negocio.producto.TProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;
import negocio.factoriaSA.FactoriaSA;

public class CommandListarProductosPorMarca implements Command {
	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idMarca = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TProducto> respuesta;

		pair.setKey(Evento.LISTAR_PRODUCTOS_POR_MARCA);
		try {
			respuesta = FactoriaSA.getInstancia().creaProductoSA().mostrarProductosPorMarca(idMarca);		
			pair.setValue(respuesta);
		} catch(Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
