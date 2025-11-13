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

import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;
import utils.Pair;

public class GUICalcularNominaPorTurno extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;
	private String title = "Calcular Nomina por Turno";
	
	public GUICalcularNominaPorTurno(){
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	public void initGUI(){
		// TODO Auto-generated method stub
				JPanel mainPanel = new JPanel();
				mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
				mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
						
				// Titulo
				mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
						
				// Espacio
				mainPanel.add(Box.createVerticalStrut(10));
						
				// Mensaje de ayuda
				JLabel helpLabel = new JLabel("Introduzca el id del turno y la tarifa de horas extra para calcular la nómina del turno");
				helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
				helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
				mainPanel.add(helpLabel);
						
				// Espacio
				mainPanel.add(Box.createVerticalStrut(10));
				
				JTextField idField = new JTextField(10);
				mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID del Turno: ", idField));
								
				JTextField tarifaField = new JTextField(10);
				mainPanel.add(ComponentsBuilder.createTextFieldPanel("Tarifa de Horas Extra: ", tarifaField));
				
				JButton acceptButton = new JButton("ACEPTAR");
				
				acceptButton.addActionListener(new ActionListener(){

					@Override
					public void actionPerformed(ActionEvent e) {
						try {
						String idStr = idField.getText();
						String tarifaStr = tarifaField.getText();
						
						Integer id = Integer.parseInt(idStr);
						Double tarifa = Double.parseDouble(tarifaStr);
						Controller.getInstance().action(Evento.CALCULAR_NOMINA_TURNO, new Pair<Integer, Double>(id, tarifa));
						dispose();
						}
						catch (NumberFormatException ex) {
				            // Manejo específico para valores no numéricos
				            JOptionPane.showMessageDialog(
				                null, 
				                "Por favor, introduzca números válidos para el ID y la tarifa.", 
				                "Error de Formato", 
				                JOptionPane.ERROR_MESSAGE
				            );
				        } catch(Exception ex3){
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
		switch(evento) {
		case Evento.GUI_CALCULAR_NOMINA_TURNO:
			initGUI();
			this.setVisible(true);
			break;
		case Evento.CALCULAR_NOMINA_TURNO:
			JOptionPane.showMessageDialog(this,"La nómina del turno es: " + (double) datos, "Calcular Nómina Turno", JOptionPane.INFORMATION_MESSAGE);
			this.dispose();
			break;
		case Evento.CALCULAR_NOMINA_TURNO_SIN_EMPLEADOS:
			JOptionPane.showMessageDialog(this,"El turno no tiene empleados", "ERROR Calcular Nómina Turno", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"El turno no está registrado", "ERROR Calcular Nómina Turno", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"El turno no está activo" , " ERROR Calcular Nómina Turno", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CALCULAR_NOMINA_NO_POSITIVO:
			JOptionPane.showMessageDialog(this,"La tarifa debe ser mayor que 0" , " ERROR Calcular Nómina Turno", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
}
