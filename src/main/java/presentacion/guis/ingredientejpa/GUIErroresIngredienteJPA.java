package presentacion.guis.ingredientejpa;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresIngredienteJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.INGREDIENTE_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El ingrediente no existe", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_NOMBRE_VACIO:
			JOptionPane.showMessageDialog(this, "Ingrediente nombre vacio", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_YA_DADO_DE_ALTA:
			JOptionPane.showMessageDialog(this, "Ingrediente ya está dado de alta ", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_YA_DADO_DE_BAJA:
			JOptionPane.showMessageDialog(this, "Ingrediente ya está dado de baja ", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_JPA_FORMATO_NOMBRE_ERRONEO:
			JOptionPane.showMessageDialog(this, "El nombre debe ser una cadena de texto no vacia", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"El ingrediente esta inactivo", "ERROR Ingrediente", 
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_NOMBRE_DUPLICADO:
			JOptionPane.showMessageDialog(this,"El nombre del ingrediente no puede ser igual que el de otro ingrediente.", "ERROR Ingrediente", 
					JOptionPane.ERROR_MESSAGE);
			break;
			
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}

}
