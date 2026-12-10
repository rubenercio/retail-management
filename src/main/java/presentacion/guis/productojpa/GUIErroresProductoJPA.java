package presentacion.guis.productojpa;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresProductoJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.PRODUCTO_JPA_PRECIO_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El precio del producto no puede ser negativo o cero", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_JPA_STOCK_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El stock del producto no puede ser negativo o cero", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}

}
