package presentacion.guis.ingredientejpa;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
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

import negocio.ingrediente.*;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIBajaIngredienteJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	private static final String title = "Baja Ingrediente";

	public GUIBajaIngredienteJPA() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	private void initGUI(){
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca el id del ingrediente que deseas dar de baja");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Panel de nombre
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		

		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
			  @Override
			    public void actionPerformed(ActionEvent e) {
			        try {
			            int id = Integer.parseInt(idField.getText());
			            Controller.getInstance().action(Evento.BAJA_INGREDIENTE_JPA, id);
			            dispose(); 
			        } catch (NumberFormatException ex) {
			            JOptionPane.showMessageDialog(null, 
			                "Por favor, introduzca un número válido para el ID.", 
			                "Error de Formato", 
			                JOptionPane.ERROR_MESSAGE);
			            dispose();

			        }
			    }
			});
		mainPanel.add(acceptButton);
		acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		acceptButton.setPreferredSize(new Dimension(150, 30));
				
		add(mainPanel);
				
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_BAJA_INGREDIENTE_JPA:
			initGUI();
			break;
		case Evento.BAJA_INGREDIENTE_JPA:
			JOptionPane.showMessageDialog(this, "El ingrediente se dio de baja con éxito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;	
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
	

}