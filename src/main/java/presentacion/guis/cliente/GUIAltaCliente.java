package presentacion.guis.cliente;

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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.cliente.TClienteMayorista;
import negocio.cliente.TClienteParticular;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaCliente extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	private String title = "Alta Cliente";
	
	public GUIAltaCliente() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	private void initGUI(String tipoCliente) {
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
				
		// Panel de email
		JTextField emailField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Email: ", emailField));
		
		// Panel de suscrito
		String[] opts = { "Si", "No" };
		JComboBox<String> suscritoBox = new JComboBox<String>(opts);
		suscritoBox.setSelectedIndex(-1);
		JLabel suscritoLabel = new JLabel("Suscrito: ");
		JPanel comboPanel = new JPanel();
		comboPanel.add(suscritoLabel);
		comboPanel.add(suscritoBox);
		mainPanel.add(comboPanel);
		
		// Panel de nombre o nombre de empresa segun el cliente
		JTextField nombreField = new JTextField(10);
		JTextField nomEmprField = new JTextField(10);
		if (tipoCliente.equals("Particular")) {
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		}
		else if (tipoCliente.equals("Mayorista")) {
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre empresa: ", nomEmprField));
		}
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String email = emailField.getText();								
					String strSuscrito = (String) suscritoBox.getSelectedItem();
					boolean suscrito = opts[0].equals(strSuscrito) ? true : false;

					
					if (tipoCliente.equals("Particular")) {
						String nombre = nombreField.getText();
						TClienteParticular cliParticular = new TClienteParticular(email, suscrito, nombre);
						Controller.getInstance().action(Evento.ALTA_CLIENTE, cliParticular);
					}
					else if (tipoCliente.equals("Mayorista")) {
						String nombreEmpresa = nomEmprField.getText();
						TClienteMayorista cliMayorista = new TClienteMayorista(email, suscrito, nombreEmpresa);
						Controller.getInstance().action(Evento.ALTA_CLIENTE, cliMayorista);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null, "Hay valores con parámetro nulo o de tipo incorrecto", "ERROR Alta Cliente",
							JOptionPane.ERROR_MESSAGE);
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
		case Evento.GUI_ALTA_CLIENTE:
			String[] options = { "Particular", "Mayorista" };
			int n = JOptionPane.showOptionDialog(this, "Que tipo de cliente desea dar de alta?"	, null, JOptionPane.YES_NO_OPTION,
					JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

			if (n == JOptionPane.YES_OPTION)
				initGUI("Particular");
			else if (n == JOptionPane.NO_OPTION)
				initGUI("Mayorista");
			break;
		case Evento.ALTA_CLIENTE:
			JOptionPane.showMessageDialog(this, "El cliente se dio de alta con exito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.DatosErroneos:
			JOptionPane.showMessageDialog(this,"Los datos introducidos son erroneos", "ERROR alta Cliente", 
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EmailExistente:
			JOptionPane.showMessageDialog(this,"El email ya existe en la base de datos", "ERROR alta Cliente", 
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
}
