package presentacion.guis.empleado;

import java.awt.BorderLayout;
import java.awt.Component;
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
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseDAO;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIEmpleado extends GUIBaseDAO implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private EmpleadoTableModel empleadosTableModel;
	
	private JLabel idEmpleadoConMasVentasQueryLabel;
	private JLabel nombreEmpleadoConMasVentasQueryLabel;
	
	public GUIEmpleado() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_EMPLEADO:
			break;
		case Evento.MOSTRAR_EMPLEADO:
			empleadosTableModel.addEmpleado((TEmpleado) datos);
			break;
		case Evento.EMPLEADO_MOSTRAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"El empleado no existe", "ERROR buscando Empleado", 
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_EMPLEADOS:
			@SuppressWarnings("unchecked") List<TEmpleado> empleados = (List<TEmpleado>) datos;
			if(empleados.isEmpty()) JOptionPane.showMessageDialog(new Frame(), "No hay empleados", "Listar Empleados",
					JOptionPane.INFORMATION_MESSAGE);
			
			for(TEmpleado empleado : empleados){
				empleadosTableModel.addEmpleado(empleado);
			}
			break;
		case Evento.EMPLEADO_CON_MAS_VENTAS:
			TEmpleado empleadoConMasVentas = (TEmpleado) datos;
			if (empleadoConMasVentas == null) {
				JOptionPane.showMessageDialog(new Frame(), "No hay empleados con ventas", "Query Empleado Con Más Ventas",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				idEmpleadoConMasVentasQueryLabel.setText("ID: " + empleadoConMasVentas.getId());
				nombreEmpleadoConMasVentasQueryLabel.setText("Nombre: " + empleadoConMasVentas.getNombre());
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
		
		centerContentPanel.add(Box.createVerticalStrut(20));
		
		centerContentPanel.add(buildEmpleadoConMasVentasQueryPanel());
		
		 // Espacio al final para juntar los componentes CAMBIAR SI ES NECESARIO AL A�ADIR M�S COSAS
		centerContentPanel.add(Box.createVerticalStrut(150));
		
		
		return centerContentPanel;
	}
	
	private JPanel buildButtonsPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.setBackground(Colors.LIGHT_BLUE);
		
		JButton altaButton = ComponentsBuilder.createButton2("ALTA");
		altaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ALTA_EMPLEADO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(altaButton);

		
		JButton bajaButton = ComponentsBuilder.createButton2("BAJA");
		bajaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_BAJA_EMPLEADO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(bajaButton);
		
		JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
		modificarButton.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				try{
					Controller.getInstance().action(Evento.GUI_MODIFICAR_EMPLEADO, null);
				}catch(Exception e1){
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonPanel.add(modificarButton);
		
		return buttonPanel;
		
		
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
					Controller.getInstance().action(Evento.LISTAR_EMPLEADOS, null);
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
					Controller.getInstance().action(Evento.MOSTRAR_EMPLEADO, id);
					dispose();
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonsPanel.add(panelMostrarButton);
		
		panel.add(buttonsPanel);
		
		empleadosTableModel = new EmpleadoTableModel();
		panel.add(ComponentsBuilder.buildTable(empleadosTableModel, new Dimension(800, 300)));
		return panel;
	}

	private JPanel buildEmpleadoConMasVentasQueryPanel() {
		JPanel retPanel = new JPanel();
		retPanel.setLayout(new BoxLayout(retPanel, BoxLayout.Y_AXIS));
		retPanel.setBackground(Colors.LIGHT_BLUE);
		
		JLabel titleLabel = new JLabel("EMPLEADO CON MAS VENTAS", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		retPanel.add(titleLabel);
		
		retPanel.add(Box.createVerticalStrut(20));
		
		
		JButton empleadoConMasVentasButton = ComponentsBuilder.createButton3("OBTENER EMPLEADO CON MÁS VENTAS");
		empleadoConMasVentasButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		empleadoConMasVentasButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
	                Controller.getInstance().action(Evento.EMPLEADO_CON_MAS_VENTAS, null);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
				dispose();
			}
		});
		retPanel.add(empleadoConMasVentasButton);
		
		retPanel.add(Box.createVerticalStrut(10));
		
		JPanel dataPanel = new JPanel();
		dataPanel.setLayout(new FlowLayout());
		dataPanel.setBackground(Colors.LIGHT_BLUE);
		
		idEmpleadoConMasVentasQueryLabel = new JLabel("");
		idEmpleadoConMasVentasQueryLabel.setFont(new Font("Arial", Font.BOLD, 16));
		dataPanel.add(idEmpleadoConMasVentasQueryLabel);
		
		dataPanel.add(Box.createHorizontalStrut(5));
		
		nombreEmpleadoConMasVentasQueryLabel = new JLabel("");
		nombreEmpleadoConMasVentasQueryLabel.setFont(new Font("Arial", Font.BOLD, 16));
		dataPanel.add(nombreEmpleadoConMasVentasQueryLabel);
		
		retPanel.add(dataPanel);
		
		return retPanel;
	}

}
