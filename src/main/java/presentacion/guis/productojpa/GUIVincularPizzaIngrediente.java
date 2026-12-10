package presentacion.guis.productojpa;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.productoJPA.TLineaPizzaIngrediente;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIVincularPizzaIngrediente extends JFrame implements IGUI{

private static final long serialVersionUID = 1L;
	
	private String title = "Vincular Pizza Ingrediente";
	
	private JTextField idIngredienteField;
	private JTextField idPizzaField;
	
	
	public GUIVincularPizzaIngrediente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	private void initGUI() {
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca el ID de la Pizza y del Ingrediente que desee vincular");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		idPizzaField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Pizza: ", idPizzaField));
		
		idIngredienteField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Ingrediente: ", idIngredienteField));
		
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int idPizza = Integer.parseInt(idPizzaField.getText());

					int idIngrediente = Integer.parseInt(idIngredienteField.getText());
					
					TLineaPizzaIngrediente lineaPizzaIngrediente = new TLineaPizzaIngrediente(idPizza, idIngrediente);
					
					Controller.getInstance().action(Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE, lineaPizzaIngrediente);
					dispose();					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(new Frame(), ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(acceptButton);
		acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        acceptButton.setPreferredSize(new Dimension(150, 30));
		
        // Espacio
     	mainPanel.add(Box.createVerticalStrut(10));
		
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
			case Evento.GUI_PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE:
				initGUI();
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE:
				JOptionPane.showMessageDialog(this, "La vinculación de la Pizza y el Ingrediente se dio con éxito" , title,
						JOptionPane.INFORMATION_MESSAGE);
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO:
				JOptionPane.showMessageDialog(this, "El ingrediente no se encuentra registrado", "ERROR vincular Pizza y Ingrediente",
						JOptionPane.ERROR_MESSAGE);
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO:
				JOptionPane.showMessageDialog(this, "El ingrediente no está activo", "ERROR vincular Pizza y Ingrediente",
						JOptionPane.ERROR_MESSAGE);
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ENCONTRADO:
				JOptionPane.showMessageDialog(this, "La pizza no se encuentra registrada", "ERROR vincular Pizza y Ingrediente",
						JOptionPane.ERROR_MESSAGE);
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ACTIVA:
				JOptionPane.showMessageDialog(this, "La pizza no está activa", "ERROR vincular Pizza y Ingrediente",
						JOptionPane.ERROR_MESSAGE);
				break;
			case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_YA_ASIGNADO:
				JOptionPane.showMessageDialog(this, "La pizza y el ingrediente ya están vinculados", "ERROR vincular Pizza y Ingrediente",
						JOptionPane.ERROR_MESSAGE);
				break;
			default:
				JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
}
