package presentacion.guis.pedidojpa;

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

import negocio.pedido.TPedido;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseJPA;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIPedidoJPA extends GUIBaseJPA implements IGUI {
	private static final long serialVersionUID = 1L;

	PedidoTableModel pedidoTableModel;
	public GUIPedidoJPA() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_PEDIDO_JPA:
			break;
			
		case Evento.PEDIDO_LISTAR:
			List<TPedido> pedidos = (List<TPedido>) datos;
			
			if (pedidos.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay pedidos", "Listar Pedidos",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TPedido pedido : pedidos) {
				pedidoTableModel.addPedido(pedido);
			}
			break;
		case Evento.PEDIDO_MOSTRAR:
			TPedido pedido = (TPedido) datos;
			
			pedidoTableModel.addPedido(pedido);
			break;
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO:
			List<TPedido> pedidosPorEmpleado = (List<TPedido>) datos;
			
			if (pedidosPorEmpleado.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay pedidos", "Listar Pedidos",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TPedido pedidoPorEmpleado : pedidosPorEmpleado) {
				pedidoTableModel.addPedido(pedidoPorEmpleado);
			}
			break;
		case Evento.PEDIDO_LISTAR_POR_CLIENTE:
			List<TPedido> pedidosPorCliente = (List<TPedido>) datos;
			
			if (pedidosPorCliente.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay pedidos", "Listar Pedidos",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TPedido pedidoPorEmpleado : pedidosPorCliente) {
				pedidoTableModel.addPedido(pedidoPorEmpleado);
			}
			break;
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_NO_ENCONTRADO:
			JOptionPane.showMessageDialog(new Frame(), "El empleado no está registrado", "Listar Pedidos",
					JOptionPane.ERROR_MESSAGE);
			break;

		case Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_NO_ENCONTRADO:
			JOptionPane.showMessageDialog(new Frame(), "El cliente no está registrado", "Listar Pedidos",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_MOSTRAR_NO_ENCONTRADO:
			JOptionPane.showMessageDialog(new Frame(), "El pedido no está registrado", "Listar Pedidos",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_SIN_PEDIDOS:
			JOptionPane.showMessageDialog(new Frame(), "El cliente no tiene pedidos", "Listar Pedidos",
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_SIN_PEDIDOS:
			JOptionPane.showMessageDialog(new Frame(), "El empleado no tiene pedidos", "Listar Pedidos",
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO:
			List<TPedido> pedidosPorProducto = (List<TPedido>) datos;
			
			if (pedidosPorProducto.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay pedidos", "Listar Pedidos",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TPedido pedidoPorProducto : pedidosPorProducto) {
				pedidoTableModel.addPedido(pedidoPorProducto);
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
		
		JLabel titleLabel = new JLabel("PEDIDO", SwingConstants.CENTER);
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
		
		JButton abrirButton = ComponentsBuilder.createButton2("ABRIR");
		abrirButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ABRIR_PEDIDO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(abrirButton);
		
		JButton devolverButton = ComponentsBuilder.createButton2("DEVOLVER");
		devolverButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ESCOGER_PEDIDO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(devolverButton);
		
		JButton detallesButton = ComponentsBuilder.createButton2("DETALLES");
		detallesButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_DETALLES_PEDIDO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(detallesButton);
		
		return buttonsPanel;
	}
	
	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);
		
		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		//Listar Pedidos
		JLabel listarLabel = new JLabel("LISTAR PEDIDOS");
		JButton listarButton = new JButton("LISTAR");
		listarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.PEDIDO_LISTAR, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		//Mostrar Pedido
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
					Controller.getInstance().action(Evento.PEDIDO_MOSTRAR, id);
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		
		// Mostrar pedido por Empleado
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
					Controller.getInstance().action(Evento.PEDIDO_LISTAR_POR_EMPLEADO, id);
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}

		});

		//Mostrar pedidos por cliente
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
					Controller.getInstance().action(Evento.PEDIDO_LISTAR_POR_CLIENTE, id);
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

		pedidoTableModel = new PedidoTableModel();
		panel.add(ComponentsBuilder.buildTable(pedidoTableModel, new Dimension(800, 300)));
		return panel;
	}

}

