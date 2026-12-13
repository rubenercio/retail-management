package presentacion.guis.cliente;


import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresCliente extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.CLIENTE_MOSTRAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El cliente no existe", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_MODIFICAR_MAIL_REPETIDO:
			JOptionPane.showMessageDialog(this, "El nuevo correo electrónico debe ser igual al anterior o distinto de los demás.", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_MODIFICAR_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente no está activo", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_MODIFICAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El cliente no existe", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_MODIFICAR_DATOS_ERRONEOS:
			JOptionPane.showMessageDialog(this, "El formato del mail es erróneo", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_BAJA_CON_VENTAS:
			JOptionPane.showMessageDialog(this, "El cliente tiene ventas activas", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_BAJA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente no está activo", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CLIENTE_BAJA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El cliente no existe", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EmailExistente:
			JOptionPane.showMessageDialog(this, "El formato del mail es erroneo", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.DatosErroneos:
			JOptionPane.showMessageDialog(this, "El formato del mail es erróneo", "ERROR Cliente",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		

	}
}
