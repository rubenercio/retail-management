package presentacion.guis.empleadojpa;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresEmpleadoJPA extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.TURNO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "No existe el turno que se le intenta asociar", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.TURNO_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El turno que se le intenta asociar esta inactivo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_ALTA_DNI_REPETIDO_JPA:
			JOptionPane.showMessageDialog(this, "DNI repetido", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);  
			break;
		case Evento.EMPLEADO_BAJA_NO_EXISTE_JPA:
			JOptionPane.showMessageDialog(this, "No existe ese empleado", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_BAJA_NO_ACTIVO_JPA:
			JOptionPane.showMessageDialog(this, "Empleado ya dado de baja", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_JPA_YA_EXISTE:
			JOptionPane.showMessageDialog(this, "Ese empleado ya existe", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
			
		case Evento.EMPLEADO_MODIFICAR_NO_EXISTE_JPA:
			JOptionPane.showMessageDialog(this, "Ese empleado no existe", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "Ese turno no existe", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "Ese empleado no existe", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "Ese turno no esta activo ", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.CALCULAR_NOMINA_TURNO_SIN_EMPLEADOS:
			JOptionPane.showMessageDialog(this, "Ese turno no  tiene empleados", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_DNI_FORMATO_ERRONEO_JPA:
			JOptionPane.showMessageDialog(this, "DNI formato incorrecto", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_SALARIO_NEGATIVO_JPA:
			JOptionPane.showMessageDialog(this, "El salario no puede ser negativo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_NUMHORASExtra_NEGATIVO_JPA:
			JOptionPane.showMessageDialog(this, "horas extra no puede ser un numero negativo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_NUMHORAS_NEGATIVO_JPA:
			JOptionPane.showMessageDialog(this, "horas no pueden ser un numero negativo", "ERROR Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
}
