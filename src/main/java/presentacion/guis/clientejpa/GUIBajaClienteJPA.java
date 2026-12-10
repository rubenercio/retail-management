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

import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIBajaClienteJPA extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;

	private String title = "Baja Cliente";
	
	public GUIBajaClienteJPA() {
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
		JLabel helpLabel = new JLabel("Introduzca el ID del cliente que deseas dar de baja");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Panel de email
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));

		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					
					Controller.getInstance().action(Evento.BAJA_CLIENTE_JPA, id);
					dispose();					
				}catch (NumberFormatException nfe) {
				JOptionPane.showMessageDialog(new Frame(), "El ID tiene que ser un numero entero", 
						"ERROR baja Turno", JOptionPane.ERROR_MESSAGE);
			     }catch (Exception ex) {
					JOptionPane.showMessageDialog(new Frame(), ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
		// TODO Auto-generated method stub
		switch (evento) {
		case Evento.GUI_BAJA_CLIENTE_JPA:
			initGUI();
			break;
		case Evento.BAJA_CLIENTE_JPA:
			JOptionPane.showMessageDialog(this, "El cliente se dio de baja con exito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.CLIENTE_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"No se ha encontrado al cliente", "ERROR baja Cliente", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CLIENTE_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"El cliente a dar de baja no está activo", "ERROR baja Cliente", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.BAJA_MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"La marca a dar de baja no existe", "ERROR baja Cliente", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
}
