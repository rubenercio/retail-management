package presentacion.command.venta;


import java.util.List;

import negocio.factoriaSA.FactoriaSA;
import negocio.producto.TProducto;
import negocio.venta.TCarrito;
import negocio.venta.TLineaVentaProducto;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandDevolverVentaEscogerProductos implements Command{
	
	@Override
	public Pair<Integer, Object> execute(Object data) {
		TCarrito carrito = (TCarrito) data;

		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			List<TLineaVentaProducto> productos = FactoriaSA.getInstancia().creaProductoSA().mostrarProductosPorVentaDevolver(carrito.getVenta().getId());
			Pair<TCarrito, List<TLineaVentaProducto>> res = new Pair<TCarrito, List<TLineaVentaProducto>>(carrito, productos);
			pair.setKey(Evento.MODIFICAR_VENTA_ESCOGER_PRODUCTOS);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		return pair;
	}
}
