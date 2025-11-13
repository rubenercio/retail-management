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
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;


import negocio.empleadoJPA.TEmpleadoJPA;
import negocio.empleadoJPA.TEmpleadoTiempoCompletoJPA;
import negocio.empleadoJPA.TEmpleadoTiempoParcialJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarEmpleadoJPA  extends JFrame implements IGUI{
private static final long serialVersionUID = 1L;
	
	private String title = "Modificar Empleado";
	
	private static int id;
	
	private JCheckBox reactivarCheckBox;
	
	public GUIModificarEmpleadoJPA(){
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
		JLabel helpLabel = new JLabel("Introduzca el ID del empleado que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Panel de id
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		// Obtener datos cliente Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS EMPLEADO");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_EMPLEADO_JPA, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El ID tiene que ser un número entero", 
							"ERROR obtener datos Empleado", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(obtenerDatosButton);
		obtenerDatosButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
				
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}
	
	public void initGUI2(TEmpleadoJPA empleado) {		
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del empleado que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Panel de DNI		
		JTextField dniField = new JTextField(10);
		dniField.setText(empleado.getDNI());
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("DNI: ", dniField));
		
		//Panel de nombre
		JTextField nombreField = new JTextField(10);
		nombreField.setText(empleado.getNombre());
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		
		
		
		// Panel de salario
		JTextField salarioField = new JTextField(10);
		salarioField.setText(String.valueOf(empleado.getSalario()));
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Salario: ", salarioField));
		
		JTextField idTField = new JTextField(10);
		idTField.setText(String.valueOf(empleado.getIdTurno()));
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Id Turno: ", idTField));
		
		// Panel de horas extra o número de horas según el empleado
		JTextField horasExtraField = new JTextField(10);
		JTextField numHorasField = new JTextField(10);
		if (empleado instanceof TEmpleadoTiempoCompletoJPA) {
			setTitle("Modificar Empleado Tiempo Completo");
			TEmpleadoTiempoCompletoJPA empCompl = (TEmpleadoTiempoCompletoJPA) empleado;
			horasExtraField.setText(String.valueOf(empCompl.getHorasExtra()));
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Horas extra: ", horasExtraField));
		}
		else if (empleado instanceof TEmpleadoTiempoParcialJPA) {
			setTitle("Modificar Empleado Tiempo Parcial");
			TEmpleadoTiempoParcialJPA empParc = (TEmpleadoTiempoParcialJPA) empleado;
			numHorasField.setText(String.valueOf(empParc.getNumHoras()));
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Número de horas: ", numHorasField));
		}
		
		// Checkbox de reactivación
        reactivarCheckBox = new JCheckBox("Reactivar Empleado");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String dni = dniField.getText();
					String nombre = nombreField.getText();
					Double salario = Double.parseDouble(salarioField.getText());
					boolean activo = reactivarCheckBox.isSelected();
					
					int idTurno = Integer.parseInt(idTField.getText());
 					 
					if (empleado instanceof TEmpleadoTiempoCompletoJPA) {
						Integer horasExtra = Integer.parseInt(horasExtraField.getText());
						TEmpleadoTiempoCompletoJPA empCompl = new TEmpleadoTiempoCompletoJPA(id, nombre ,dni, salario, horasExtra, activo, idTurno);
						Controller.getInstance().action(Evento.MODIFICAR_EMPLEADO_JPA, empCompl);
					}
					else if (empleado instanceof TEmpleadoTiempoParcialJPA) {
						Integer numHoras = Integer.parseInt(numHorasField.getText());
						TEmpleadoTiempoParcialJPA empParc = new TEmpleadoTiempoParcialJPA(id, nombre, dni, salario, activo, idTurno, numHoras);
						Controller.getInstance().action(Evento.MODIFICAR_EMPLEADO_JPA, empParc);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null, "Error en el tipo de datos", 
							"ERROR modificar Empleado", JOptionPane.ERROR_MESSAGE);
				} catch (IllegalArgumentException ex2) {
					JOptionPane.showMessageDialog(new Frame(), ex2.getMessage(), "Error modificar Empleado", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex3) {
					JOptionPane.showMessageDialog(new Frame(), ex3.getMessage(), "Error modificar Empleado", JOptionPane.ERROR_MESSAGE);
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
		switch(evento){
		case Evento.GUI_MODIFICAR_EMPLEADO_JPA:
			initGUI();
			break;
		case Evento.MODIFICAR_OBTENER_EMPLEADO_JPA:
			TEmpleadoJPA empleado = (TEmpleadoJPA) datos;
			initGUI2(empleado);
			// Configuración del checkbox de activación
            boolean activo = empleado.isActivo();
            reactivarCheckBox.setSelected(activo);
            reactivarCheckBox.setVisible(!activo); // Mostrar solo si está inactivo
			break;
		case Evento.MODIFICAR_EMPLEADO_JPA:
			JOptionPane.showMessageDialog(this, "El empleado se modifico con éxito" , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.EMPLEADO_MODIFICAR_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"No se puede modificar un empleado a inactivo", "ERROR modifcar Empleado", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.EMPLEADO_MODIFICAR_NO_EXISTENTE:
			JOptionPane.showMessageDialog(this, "El empleado no existe", "ERROR buscando empleado", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.EMPLEADO_MODIFICAR_DNI_INVALIDO:
			JOptionPane.showMessageDialog(this, "El DNI introducido no es valido", "ERROR DNI", JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}
	}

}