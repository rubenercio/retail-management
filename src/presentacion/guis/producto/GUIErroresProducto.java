package presentacion.guis.producto;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresProducto extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El producto no existe", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_YA_INACTIVO:
			JOptionPane.showMessageDialog(this, "El producto ya se encuentra inactivo", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_STOCK_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El stock del producto tiene que ser positivo", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_PRECIO_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El precio del producto tiene que ser positivo", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_VINCULACION_PROVEEDOR_ACTIVA:
			JOptionPane.showMessageDialog(this, "El producto tiene vinculaciones con proveedor activas", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_NOMBRE_VACIO:
			JOptionPane.showMessageDialog(this, "El nombre del producto no debe estar vacio", "ERROR Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
	
}
