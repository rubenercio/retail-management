package presentacion.command.proveedor;

import negocio.factoriaSA.FactoriaSA;
import negocio.proveedor.TProveedor;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandModificarObtenerProveedor implements Command{

	@Override
	public Pair<Integer, Object> execute(Object data) {
		int idProveedor = (Integer) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			TProveedor res = FactoriaSA.getInstancia().crearProveedorSA().mostrarProveedor(idProveedor);
			pair.setKey(Evento.MODIFICAR_OBTENER_PROVEEDOR);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}

}
