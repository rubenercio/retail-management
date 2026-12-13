package presentacion.guis.clientejpa;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresClienteJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.CLIENTESJPA_DNI_YA_EXISTE:
			JOptionPane.showMessageDialog(this, "El dni ya existe", "ERROR cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "el cliente no existe", "ERROR cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente no esta activo", "ERROR cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
	
}
