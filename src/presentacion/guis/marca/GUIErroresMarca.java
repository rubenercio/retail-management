package presentacion.guis.marca;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresMarca extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "La marca no existe", "ERROR Marca",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_YA_INACTIVA:
			JOptionPane.showMessageDialog(this, "La marca ya esta inactiva", "ERROR Marca",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_INACTIVA:
			JOptionPane.showMessageDialog(this, "La marca esta inactiva", "ERROR Marca",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_CON_PRODUCTOS_ACTIVOS:
			JOptionPane.showMessageDialog(this, "La marca tiene productos asignados", "ERROR Marca", 
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_CON_MISMO_NOMBRE:
			JOptionPane.showMessageDialog(this, "Ya existe una marca con ese nombre", "ERROR Marca", 
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}

}
