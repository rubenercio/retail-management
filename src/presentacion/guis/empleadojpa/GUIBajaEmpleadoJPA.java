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

public class GUIBajaEmpleadoJPA extends JFrame implements IGUI{
	private static final long serialVersionUID = 1L;
	private String title = "Baja Empleado";
	public GUIBajaEmpleadoJPA(){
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
				JLabel helpLabel = new JLabel("Introduzca el id del empleado que deseas dar de baja");
				helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
				helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
				mainPanel.add(helpLabel);
						
				// Espacio
				mainPanel.add(Box.createVerticalStrut(10));
				
				JTextField idField = new JTextField(10);
				mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
				
				
				JButton acceptButton = new JButton("ACEPTAR");
				
				acceptButton.addActionListener(new ActionListener(){

					@Override
					public void actionPerformed(ActionEvent e) {
						try {
						String idStr = idField.getText();
						Integer id = Integer.parseInt(idStr);
						Controller.getInstance().action(Evento.BAJA_EMPLEADO_JPA, id);
						dispose();					
						} catch (NumberFormatException ex) {
					        JOptionPane.showMessageDialog(
					            GUIBajaEmpleadoJPA.this, "Por favor, introduzca un número válido para el ID.", "Error de Formato", 
					            JOptionPane.ERROR_MESSAGE
					        );
					    }
						catch(Exception ex3){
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
		case Evento.GUI_BAJA_EMPLEADO_JPA:
			initGUI();
			this.setVisible(true);
			break;
		case Evento.EMPLEADO_BAJA_NO_EXISTE_JPA:
			JOptionPane.showMessageDialog(this,"El empleado no existe", "ERROR Baja Empleado", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.EMPLEADO_BAJA_NO_ACTIVO_JPA:
			JOptionPane.showMessageDialog(this,"El empleado ya está dado de baja", "ERROR Baja Empleado", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		default: JOptionPane.showMessageDialog(this,"El empleado con ID " + (int) datos + " se dio de baja con éxito", "Baja Empleado", JOptionPane.INFORMATION_MESSAGE);
		this.dispose();
		}
	}
}