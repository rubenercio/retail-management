package presentacion.guis.turnojpa;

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


import negocio.turno.TTurno;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaTurnoJPA  extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;

	private String title = "Alta Turno";

	public GUIAltaTurnoJPA() {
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
		JLabel helpLabel = new JLabel("Introduzca los datos del turno que desea dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);

		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));

		// Panel nombre
		JTextField tipoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Tipo: ", tipoField));

		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String tipo = tipoField.getText();
					
					TTurno turno = new TTurno(tipo);

					Controller.getInstance().action(Evento.ALTA_TURNO_JPA, turno);
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null, "Hay valores con parámetro nulo o de tipo incorrecto",
							"ERROR Alta Turno", JOptionPane.ERROR_MESSAGE);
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
		case Evento.GUI_ALTA_TURNO_JPA:
			initGUI();
			break;
		case Evento.ALTA_TURNO_JPA:
			JOptionPane.showMessageDialog(this, "El turno se ha dado de alta con éxito" , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.TURNO_JPA_YA_EXISTE:
			JOptionPane.showMessageDialog(this, "Este turno ya existe", "ERROR INESPERADO", 
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", 
					JOptionPane.ERROR_MESSAGE);
		}

	}
	
}
