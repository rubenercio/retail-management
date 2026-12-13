package presentacion.guis.empleado;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresEmpleado extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.EMPLEADO_DNI_FORMATO_ERRONEO:
			JOptionPane.showMessageDialog(this, "El formato del DNI es erroneo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_SALARIO_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El salario del empleado tiene que ser positivo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_HORAS_EXTRA_NEGATIVO:
			JOptionPane.showMessageDialog(this, "Las horas extra del empleado tienen que ser positivas", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_NUM_HORAS_NEGATIVO:
			JOptionPane.showMessageDialog(this, "El número de horas del empleado tienen que ser positivas", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
	

}
