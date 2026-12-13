package presentacion.guis.proveedor;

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

import negocio.proveedor.TProveedor;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaProveedor extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	private static final String title = "Alta Proveedor";

	public GUIAltaProveedor() {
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
		JLabel helpLabel = new JLabel("Introduzca los datos del proveedor que deseas dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Panel de nombre
		JTextField nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		
		JTextField nifField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("NIF: ", nifField));
				
		JTextField contactoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Contacto: ", contactoField)); 
		
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
					
			@Override
			public void actionPerformed(ActionEvent e) {
				String nombre = nombreField.getText();
				String nif = nifField.getText();
				String contacto = contactoField.getText();
				
				TProveedor proveedor = new TProveedor(nombre, nif, contacto);	
				Controller.getInstance().action(Evento.ALTA_PROVEEDOR, proveedor);
				dispose();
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
		case Evento.GUI_ALTA_PROVEEDOR:
			initGUI();
			break;
		case Evento.ALTA_PROVEEDOR:
			JOptionPane.showMessageDialog(this, "El proveedor se dio de alta con éxito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PROVEEDOR_ALTA_FORMATO_NIF_ERRONEO:
			JOptionPane.showMessageDialog(this, "El nif debe ser una cadena de texto no vacia", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PROVEEDOR_ALTA_NIF_REPETIDO:
			JOptionPane.showMessageDialog(this, "El nif ya existe en la base de datos", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PROVEEDOR_FORMATO_NOMBRE_ERRONEO:
			JOptionPane.showMessageDialog(this, "El nombre debe ser una cadena de texto no vacia", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PROVEEDOR_FORMATO_CONTACTO_ERRONEO:
			JOptionPane.showMessageDialog(this, "El contacto debe ser una cadena de texto no vacia", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
}
