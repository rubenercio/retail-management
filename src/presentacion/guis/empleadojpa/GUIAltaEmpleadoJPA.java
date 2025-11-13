package presentacion.guis.empleadojpa;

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

import negocio.empleadoJPA.TEmpleadoTiempoCompletoJPA;
import negocio.empleadoJPA.TEmpleadoTiempoParcialJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaEmpleadoJPA extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;

	private String title = "Alta Empleado";
	
	public GUIAltaEmpleadoJPA() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}

	private void initGUI(String tipoEmpleado) {
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del empleado que deseas dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Panel de dni
		JTextField dniField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("DNI: ", dniField));
		//panel del nombre
		JTextField nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		
		JTextField idTurnoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Turno: ", idTurnoField));
		
		// Panel de suscrito
		JTextField salarioField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Salario: ", salarioField));
		
		// Panel de nombre o nombre de empresa segun el cliente
		JTextField horasextraField = new JTextField(10);
		JTextField numhorasField = new JTextField(10);
		if (tipoEmpleado.equals("Completo")) {
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Horas extra: ", horasextraField));
		}
		else if (tipoEmpleado.equals("Parcial")) {
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Numero de horas: ", numhorasField));
		}
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String dni = dniField.getText();								
					String nombre = nombreField.getText();
					Double salario = Double.parseDouble(salarioField.getText());

					
					if (tipoEmpleado.equals("Completo")) {
						String horasExtra = horasextraField.getText();
						Integer horasE = Integer.parseInt(horasExtra);
						Integer idTurno = Integer.parseInt(idTurnoField.getText());
						TEmpleadoTiempoCompletoJPA empleadoTC = new TEmpleadoTiempoCompletoJPA(nombre ,dni, salario, horasE, idTurno);
						Controller.getInstance().action(Evento.ALTA_EMPLEADO_JPA, empleadoTC);
					}
					else if (tipoEmpleado.equals("Parcial")) {
						String numhorasstr = numhorasField.getText();
						Integer numHoras = Integer.parseInt(numhorasstr);
						Integer idTurno = Integer.parseInt(idTurnoField.getText());
						TEmpleadoTiempoParcialJPA empleadoTP = new TEmpleadoTiempoParcialJPA(nombre, dni,  salario, numHoras, idTurno);
						Controller.getInstance().action(Evento.ALTA_EMPLEADO_JPA, empleadoTP);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null,
							"<html>Hay valores con parámetro nulo o de tipo incorrecto</html>", "ERROR Alta Cliente",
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
		case Evento.GUI_ALTA_EMPLEADO_JPA:
			String[] options = { "Completo", "Parcial" };
			int n = JOptionPane.showOptionDialog(this, "Que desea dar de alta?"	, null, JOptionPane.YES_NO_OPTION,
					JOptionPane.QUESTION_MESSAGE, null, options, options[1]);

			if (n == JOptionPane.YES_OPTION)
				initGUI("Completo");
			else if (n == JOptionPane.NO_OPTION)
				initGUI("Parcial");
			break;
		case Evento.ALTA_EMPLEADO_JPA:
			JOptionPane.showMessageDialog(this, "El empleado se dio de alta con exito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.EMPLEADO_ALTA_FORMATO_ERRONEO:
			JOptionPane.showMessageDialog(this, "El formato de los datos de entrada es erróneo", "ERROR alta Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_ALTA_DNI_REPETIDO_JPA:
			JOptionPane.showMessageDialog(this, "El DNI ya existe en la base de datos", "ERROR alta Empleado",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}
}