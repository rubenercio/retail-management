package presentacion.command.proveedor;

import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.proveedor.TProveedor;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandListarProveedoresPorProducto implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idProducto = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		List<TProveedor> res;
		try {
			res = FactoriaSA.getInstancia().crearProveedorSA().listarProveedoresPorProducto(idProducto);
			pair.setKey(Evento.LISTAR_PROVEEDORES_POR_PRODUCTO);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}

}
