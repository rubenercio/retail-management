package presentacion.guis.proveedor;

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

import negocio.proveedor.TProveedor;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseDAO;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIProveedor extends GUIBaseDAO implements IGUI {
	private static final long serialVersionUID = 1L;
	private ProveedorTableModel proveedorTableModel;

	public GUIProveedor() {
		super();
	}

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_PROVEEDOR:
			break;
		case Evento.LISTAR_PROVEEDOR:
			@SuppressWarnings("unchecked")
			List<TProveedor> proveedores = (List<TProveedor>) datos;

			if (proveedores.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay proveedores", "Listar Proveedores",
						JOptionPane.INFORMATION_MESSAGE);

			for (TProveedor proveedor : proveedores) {
				proveedorTableModel.addProveedor(proveedor);
			}
			break;
		case Evento.LISTAR_PROVEEDORES_POR_PRODUCTO:
			@SuppressWarnings("unchecked")
			List<TProveedor> proveedoresPorProducto = (List<TProveedor>) datos;

			if (proveedoresPorProducto.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay proveedores", "Listar Proveedores Por Producto",
						JOptionPane.INFORMATION_MESSAGE);

			for (TProveedor proveedor : proveedoresPorProducto) {
				proveedorTableModel.addProveedor(proveedor);
			}
			break;
		case Evento.LISTAR_PROVEEDORES_POR_PRODUCTO_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(new Frame(), "No existe el producto", "Listar Proveedores Por Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MOSTRAR_PROVEEDOR:
			TProveedor prov = (TProveedor) datos;

			proveedorTableModel.addProveedor(prov);
			break;
		case Evento.PROVEEDOR_MOSTRAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "No existe el proveedor", "Error buscando Proveedor", JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}

	}

	@Override
	protected JPanel buildCenterContentPanel() {
		JPanel centerContentPanel = new JPanel();
		centerContentPanel.setLayout(new BoxLayout(centerContentPanel, BoxLayout.Y_AXIS));
		centerContentPanel.setBackground(Colors.LIGHT_BLUE);
		centerContentPanel.setBorder(new EmptyBorder(20, 0, 0, 0));

		JLabel titleLabel = new JLabel("PROVEEDOR", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);

		JPanel buttonsPanel = buildButtonsPanel();
		centerContentPanel.add(buttonsPanel);

		centerContentPanel.add(Box.createVerticalStrut(100));

		centerContentPanel.add(buildTablePanel());

		// Espacio al final para juntar los componentes CAMBIAR SI ES NECESARIO
		// AL AÑADIR MÁS COSAS
		centerContentPanel.add(Box.createVerticalStrut(300));

		return centerContentPanel;
	}

	private JPanel buildButtonsPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.setBackground(Color.decode("#D5E2EE"));

		JButton altaButton = ComponentsBuilder.createButton2("ALTA");
		altaButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ALTA_PROVEEDOR, null);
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
					Controller.getInstance().action(Evento.GUI_BAJA_PROVEEDOR, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(bajaButton);

		JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
		modificarButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_MODIFICAR_PROVEEDOR, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}

			}
		});
		buttonPanel.add(modificarButton);

		JButton vincularProductorButton = ComponentsBuilder.createButton2("VINCULAR PRODUCTO");
		vincularProductorButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_VINCULAR_PROVEEDOR_PRODUCTO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(vincularProductorButton);
		
		JButton desvincularProductorButton = ComponentsBuilder.createButton2("DESVINCULAR PRODUCTO");
		desvincularProductorButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_DESVINCULAR_PROVEEDOR_PRODUCTO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(desvincularProductorButton);

		return buttonPanel;
	}

	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);

		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);

		JLabel listarLabel = new JLabel("LISTAR PROVEEDORES");
		JButton listarButton = new JButton("LISTAR");

		JPanel panelListarButton = new JPanel(new FlowLayout());
		panelListarButton.setBackground(Colors.LIGHT_BLUE);
		panelListarButton.add(listarLabel);
		panelListarButton.add(listarButton);

		listarButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_PROVEEDOR, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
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
					Controller.getInstance().action(Evento.MOSTRAR_PROVEEDOR, id);
					dispose();
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error",
							JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}

			}

		});
		buttonsPanel.add(panelMostrarButton);
		
		JTextField mostrarPorProdTextField = new JTextField(4);
		JPanel textFieldPanelMostrarPorProd = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR PRODUCTO:", mostrarPorProdTextField);
		textFieldPanelMostrarPorProd.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarPorProdButton = new JButton("MOSTRAR");
		panelMostrarButton.add(textFieldPanelMostrarPorProd);
		panelMostrarButton.add(mostrarPorProdButton);
		
		mostrarPorProdButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(mostrarPorProdTextField.getText());
					Controller.getInstance().action(Evento.LISTAR_PROVEEDORES_POR_PRODUCTO, id);
					dispose();
				} catch (NumberFormatException nfe) {
					JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
			
		});

		panel.add(buttonsPanel);

		proveedorTableModel = new ProveedorTableModel();
		panel.add(ComponentsBuilder.buildTable(proveedorTableModel, new Dimension(800, 300)));
		return panel;
	}

}
