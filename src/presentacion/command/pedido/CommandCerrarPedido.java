package presentacion.command.pedido;

import negocio.factoriaSA.FactoriaSA;
import negocio.pedido.TCarritoJPA;
import presentacion.command.Command;
import presentacion.controller.Evento;
import utils.Pair;

public class CommandCerrarPedido implements Command {

	@Override
	public Pair<Integer, Object> execute(Object data) {
		TCarritoJPA carrito = (TCarritoJPA) data;
		Pair<Integer, Object> pair = new Pair<Integer, Object>(Evento.WRONG_DATA_INPUT, null);
		
		try {
			int res = FactoriaSA.getInstancia().crearPedidoSA().altaPedido(carrito);
			pair.setKey(Evento.ALTA_PEDIDO_JPA);
			pair.setValue(res);
		} catch (Exception e) {
			pair.setKey(Integer.parseInt(e.getMessage()));
		}
		
		return pair;
	}
	
	

}
