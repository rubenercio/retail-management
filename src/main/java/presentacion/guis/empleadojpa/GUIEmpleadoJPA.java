
package presentacion.guis.empleadojpa;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import negocio.empleado.TEmpleado;
import negocio.empleadoJPA.TEmpleadoJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseJPA;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIEmpleadoJPA extends GUIBaseJPA implements IGUI {
	private static final long serialVersionUID = 1L;
	private EmpleadoJPATableModel empleadosTableModel;
	
	public GUIEmpleadoJPA() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_EMPLEADO_JPA:
			break;
		case Evento.MOSTRAR_EMPLEADO_JPA:
			empleadosTableModel.addEmpleado((TEmpleadoJPA) datos);
			break;
		case Evento.LISTAR_EMPLEADOS_JPA:
			@SuppressWarnings("unchecked") List<TEmpleadoJPA> empleados = (List<TEmpleadoJPA>) datos;
			if(empleados.isEmpty()) JOptionPane.showMessageDialog(new Frame(), "No hay empleados", "Listar Empleados",
					JOptionPane.INFORMATION_MESSAGE);
			
			for(TEmpleadoJPA empleado : empleados){
				empleadosTableModel.addEmpleado(empleado);
			}
			break;
		case Evento.LISTAR_EMPLEADOS_JPA_POR_ID_TURNO:
			@SuppressWarnings("unchecked") List<TEmpleadoJPA> empleados1 = (List<TEmpleadoJPA>) datos;
			if(empleados1.isEmpty()) JOptionPane.showMessageDialog(new Frame(), "No hay empleados", "Listar Empleados",
					JOptionPane.INFORMATION_MESSAGE);
			
			for(TEmpleadoJPA empleado : empleados1){
				empleadosTableModel.addEmpleado(empleado);
			}
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}

	@Override
	protected JPanel buildCenterContentPanel() {
		JPanel centerContentPanel = new JPanel();
		centerContentPanel.setLayout(new BoxLayout(centerContentPanel, BoxLayout.Y_AXIS));
		centerContentPanel.setBackground(Colors.LIGHT_BLUE);
		centerContentPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
		
		JLabel titleLabel = new JLabel("EMPLEADO", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);
		
		centerContentPanel.add(Box.createVerticalStrut(20));
		
		JPanel buttonsPanel = buildButtonsPanel();
		centerContentPanel.add(buttonsPanel);
		
		centerContentPanel.add(Box.createVerticalStrut(100));
		
		centerContentPanel.add(buildTablePanel());
		
		// Espacio al final para juntar los componentes CAMBIAR SI ES NECESARIO AL A�ADIR M�S COSAS
		centerContentPanel.add(Box.createVerticalStrut(300));
		
		return centerContentPanel;
	}
	
	private JPanel buildButtonsPanel() {
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		JButton altaButton = ComponentsBuilder.createButton2("ALTA");
		altaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ALTA_EMPLEADO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(altaButton);
		
		JButton bajaButton = ComponentsBuilder.createButton2("BAJA");
		bajaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_BAJA_EMPLEADO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(bajaButton);
		
		JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
		modificarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_MODIFICAR_EMPLEADO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(modificarButton);
		
		JButton calcular_nomina_turnoButton = ComponentsBuilder.createButton2("CALCULAR NÓMINA TURNO");
		calcular_nomina_turnoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_CALCULAR_NOMINA_TURNO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(calcular_nomina_turnoButton);
		
		return buttonsPanel;
	}
	
	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);
		
		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		JLabel listarLabel = new JLabel("LISTAR EMPLEADOS");
		JButton listarButton = new JButton("LISTAR");
		
		JPanel panelListarButton = new JPanel(new FlowLayout());
		panelListarButton.setBackground(Colors.LIGHT_BLUE);
		panelListarButton.add(listarLabel);
		panelListarButton.add(listarButton);
		
		listarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_EMPLEADOS_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsPanel.add(panelListarButton);
		
		JPanel panelMostrarButton = new JPanel(new FlowLayout());
		panelMostrarButton.setBackground(Colors.LIGHT_BLUE);
		
		JTextField mostrarIdTextField = new JTextField(4);
		JPanel textFieldPanelMostrar = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR ID:", mostrarIdTextField);
		textFieldPanelMostrar.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarButton = new JButton("MOSTRAR");
		panelMostrarButton.add(textFieldPanelMostrar);
		panelMostrarButton.add(mostrarButton);
		
		
		mostrarButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (mostrarIdTextField.getText().equals(""))
						throw new Exception("Debes de introducir un id");
					
					int id = Integer.parseInt(mostrarIdTextField.getText());
					Controller.getInstance().action(Evento.MOSTRAR_EMPLEADO_JPA, id);
					
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonsPanel.add(panelMostrarButton);
		
		JTextField mostrarIdTurnoTextField = new JTextField(4);

		// Crear el panel para "Listar por turno" y configurar colores
		JPanel textFieldPanelListar = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		textFieldPanelListar.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarXidTurnoButton = new JButton("LISTAR POR TURNO");
		JLabel mostrarXidTurnoLabel = new JLabel("LISTAR EMPLEADOS POR TURNO");

		// Añadir los componentes al panel en el orden deseado (botón primero)
		textFieldPanelListar.add(mostrarXidTurnoLabel);
		textFieldPanelListar.add(mostrarIdTurnoTextField);
		textFieldPanelListar.add(mostrarXidTurnoButton);
		
		// Configurar la acción del botón
		mostrarXidTurnoButton.addActionListener(new ActionListener() {
		    @Override
		    public void actionPerformed(ActionEvent e) {
		        try {
		            if (mostrarIdTurnoTextField.getText().trim().isEmpty()) {
		                throw new Exception("Debes de introducir un ID.");
		            }

		            int id = Integer.parseInt(mostrarIdTurnoTextField.getText().trim());
		            Controller.getInstance().action(Evento.LISTAR_EMPLEADOS_JPA_POR_ID_TURNO, id);
		        } catch (NumberFormatException ex) {
		            JOptionPane.showMessageDialog(null, "El ID debe ser un número entero.", "Error", JOptionPane.ERROR_MESSAGE);
		        } catch (Exception e1) {
		            JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		        }
		    }
		});

		// Añadir el panel al panel de botones
		buttonsPanel.add(textFieldPanelListar);

		// Añadir el panel de botones al panel principal
		panel.add(buttonsPanel);

		
		empleadosTableModel = new EmpleadoJPATableModel();
		panel.add(ComponentsBuilder.buildTable(empleadosTableModel, new Dimension(800, 300)));
		return panel;
	}	
}
