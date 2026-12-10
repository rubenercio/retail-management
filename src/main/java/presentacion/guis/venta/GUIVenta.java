package presentacion.guis.venta;

import java.awt.BorderLayout;
import java.awt.Color;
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

import negocio.venta.TVenta;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseDAO;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIVenta extends GUIBaseDAO implements IGUI {
	private static final long serialVersionUID = 1L;

	private VentaTableModel ventaTableModel;

	public GUIVenta() {
		super();
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_VENTA:
			break;
		case Evento.LISTAR_VENTAS:
			List<TVenta> ventas = (List<TVenta>) datos;
			
			if (ventas.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay ventas", "Listar Ventas",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TVenta venta : ventas) {
				ventaTableModel.addVenta(venta);
			}
			break;
		case Evento.MOSTRAR_VENTA:
			TVenta venta = (TVenta) datos;
			
			ventaTableModel.addVenta(venta);
			break;
		case Evento.LISTAR_VENTAS_POR_EMPLEADO:
			List<TVenta> ventasPorEmpleado = (List<TVenta>) datos;
			
			if (ventasPorEmpleado.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay ventas", "Listar Ventas",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TVenta ventaPorEmpleado : ventasPorEmpleado) {
				ventaTableModel.addVenta(ventaPorEmpleado);
			}
			break;
		case Evento.LISTAR_VENTAS_POR_CLIENTE:
			List<TVenta> ventasPorCliente = (List<TVenta>) datos;
			
			if (ventasPorCliente.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay ventas", "Listar Ventas",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TVenta ventaPorEmpleado : ventasPorCliente) {
				ventaTableModel.addVenta(ventaPorEmpleado);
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
		centerContentPanel.setBackground(Color.decode("#D5E2EE"));
		centerContentPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
		
		JLabel titleLabel = new JLabel("VENTA", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);

		centerContentPanel.add(Box.createVerticalStrut(20));
		
		JPanel buttonsPanel = buildButtonsPanel();
		centerContentPanel.add(buttonsPanel);
		
		centerContentPanel.add(Box.createVerticalStrut(100));
		
		centerContentPanel.add(buildTablePanel());
		
		centerContentPanel.add(Box.createVerticalStrut(300));
				
		return centerContentPanel;
	}
	
	private JPanel buildButtonsPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.setBackground(Colors.LIGHT_BLUE);
		
		JButton abrirButton = ComponentsBuilder.createButton2("ABRIR");
		abrirButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ABRIR_VENTA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(abrirButton);
		
		JButton modificarButton = ComponentsBuilder.createButton2("DEVOLVER");
		modificarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ESCOGER_VENTA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(modificarButton);
		
		JButton detallesVentaButton = ComponentsBuilder.createButton2("DETALLES");
		detallesVentaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_DETALLES_VENTA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(detallesVentaButton);
		
		return buttonPanel;
	}
	
	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);
		
		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		//Listar Ventas
		JLabel listarLabel = new JLabel("LISTAR VENTAS");
		JButton listarButton = new JButton("LISTAR");
		listarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_VENTAS, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		//Mostrar Venta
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
					Controller.getInstance().action(Evento.MOSTRAR_VENTA, id);
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		
		// Mostrar venta por Empleado
		JPanel mostrarPorEmpleadoPanel = new JPanel(new FlowLayout());
		mostrarPorEmpleadoPanel.setBackground(Colors.LIGHT_BLUE);

		JTextField mostrarPorEmpleadoIdTextField = new JTextField(4);
		JPanel TextMostrarPorEmpleado = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR EMPLEADO:", mostrarPorEmpleadoIdTextField);
		TextMostrarPorEmpleado.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarPorEmpleadoButton = new JButton("MOSTRAR");
		mostrarPorEmpleadoPanel.add(TextMostrarPorEmpleado);
		mostrarPorEmpleadoPanel.add(mostrarPorEmpleadoButton);

		mostrarPorEmpleadoButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (mostrarPorEmpleadoIdTextField.getText().equals(""))
						throw new Exception("Debes de introducir un id");

					int id = Integer.parseInt(mostrarPorEmpleadoIdTextField.getText());
					Controller.getInstance().action(Evento.LISTAR_VENTAS_POR_EMPLEADO, id);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}

		});

		//Mostrar ventas por cliente
		JPanel mostrarPorClientePanel = new JPanel(new FlowLayout());
		mostrarPorClientePanel.setBackground(Colors.LIGHT_BLUE);

		JTextField mostrarPorClienteIdTextField = new JTextField(4);
		JPanel TextMostrarPorCliente = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR CLIENTE:", mostrarPorClienteIdTextField);
		TextMostrarPorCliente.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarPorClienteButton = new JButton("MOSTRAR");
		mostrarPorClientePanel.add(TextMostrarPorCliente);
		mostrarPorClientePanel.add(mostrarPorClienteButton);

		mostrarPorClienteButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (mostrarPorClienteIdTextField.getText().equals(""))
						throw new Exception("Debes de introducir un id");

					int id = Integer.parseInt(mostrarPorClienteIdTextField.getText());
					Controller.getInstance().action(Evento.LISTAR_VENTAS_POR_CLIENTE, id);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}

		});
		buttonsPanel.add(listarLabel);
		buttonsPanel.add(listarButton);
		buttonsPanel.add(panelMostrarButton);
		buttonsPanel.add(mostrarPorEmpleadoPanel);
		buttonsPanel.add(mostrarPorClientePanel);



		panel.add(buttonsPanel);

		ventaTableModel = new VentaTableModel();
		panel.add(ComponentsBuilder.buildTable(ventaTableModel, new Dimension(800, 300)));
		return panel;
	}

}
