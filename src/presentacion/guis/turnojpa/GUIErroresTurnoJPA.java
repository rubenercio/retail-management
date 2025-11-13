package presentacion.guis.turnojpa;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresTurnoJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.TURNO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"El turno no existe", "ERROR Turno", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.TURNO_JPA_CON_EMPLEADOS_ACTIVOS:
			JOptionPane.showMessageDialog(this,"El turno a dar de baja tiene empleados activos", "ERROR Turno", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.TURNO_JPA_YA_DADO_BAJA:
			JOptionPane.showMessageDialog(this,"El turno ya esta dado de baja", "ERROR Turno", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.TURNO_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"El turno esta inactivo", "ERROR Turno", 
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
}
