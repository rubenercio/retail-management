package presentacion.guis.clientejpa;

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

import negocio.clienteJPA.TClienteJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaClienteJPA extends JFrame implements IGUI {

	private static final long serialVersionUID = 1L;

	private String title = "Alta Cliente";

	public GUIAltaClienteJPA() {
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
		JLabel helpLabel = new JLabel("Introduzca los datos del cliente que desea dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);

		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));

		// Panel nombre
		JTextField nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));

		// Panel DNI
		JTextField dniField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("DNI: ", dniField));

		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String nombre = nombreField.getText();
					String dni = dniField.getText();
					TClienteJPA cliente = new TClienteJPA(nombre, dni);

					Controller.getInstance().action(Evento.ALTA_CLIENTE_JPA, cliente);
					
					dispose();

				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null, "Hay valores con parámetro nulo o de tipo incorrecto",
							"ERROR Alta Cliente", JOptionPane.ERROR_MESSAGE);
				} catch (IllegalArgumentException ex2) {
					JOptionPane.showMessageDialog(new Frame(), ex2.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex3) {
					JOptionPane.showMessageDialog(new Frame(), ex3.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
		case Evento.GUI_ALTA_CLIENTE_JPA:
			initGUI();
			break;
		case Evento.CLIENTE_JPA_FORMATO_NOMBRE_ERRONEO:
			JOptionPane.showMessageDialog(this, "El nombre debe ser una cadena de texto no vacia", title,
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;

		case Evento.ALTA_CLIENTE_JPA:
			JOptionPane.showMessageDialog(this, "El cliente se ha dado de alta con éxito", title,
					JOptionPane.INFORMATION_MESSAGE);
			this.dispose();
			break;
		case Evento.CLIENTESJPA_DNI_YA_EXISTE:
			JOptionPane.showMessageDialog(this, "Este DNI ya existe", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
			
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
		}

	}

}
