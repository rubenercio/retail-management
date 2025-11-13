package presentacion.guis.productojpa;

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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.productoJPA.TBebida;
import negocio.productoJPA.TPizza;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaProductoJPA extends JFrame implements IGUI {

	private static final long serialVersionUID = 1L;

	private String title = "Alta Producto";

	public GUIAltaProductoJPA() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}

	private void initGUI(String tipoProducto) {
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));

		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));

		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del producto que desea dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);

		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));

		// Nombre
		JTextField nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));

		// Precio
		JTextField precioField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Precio: ", precioField));

		// Stock
		JTextField stockField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Stock: ", stockField));

		// Paneles segun el tipo de producto
		JTextField nombreBebidaField = new JTextField(10);
		JTextField saborField = new JTextField(10);
		String ops1[] = { "Si", "No" };
		JComboBox<Object> alcoholBox = new JComboBox<>(ops1);
		String opsMasa[] = { "Fina", "Original" };
		JComboBox<Object> masaBox = new JComboBox<>(opsMasa);
		String opsTamano[] = { "Pequeña", "Mediana", "Familiar" };
		JComboBox<Object> tamBox = new JComboBox<>(opsTamano);
		if (tipoProducto.equals("Bebida")) {
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre Bebida: ", nombreBebidaField));
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Sabor: ", saborField));
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Tiene alcohol: ", alcoholBox));
		} else if (tipoProducto.equals("Pizza")) {
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Masa: ", masaBox));
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Tamaño: ", tamBox));
		}

		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String nombre = nombreField.getText();
					Double precio = Double.parseDouble(precioField.getText());
					int stock = Integer.parseInt(stockField.getText());

					if (tipoProducto.equals("Bebida")) {
						String nombreBebida = nombreBebidaField.getText();
						String sabor = saborField.getText();
						boolean alcohol = false;
						if (alcoholBox.getSelectedItem().equals("Si")) {
							alcohol = true;
						}

						TBebida bebidaT = new TBebida(nombre, precio, stock, alcohol, sabor, nombreBebida);
						

						Controller.getInstance().action(Evento.ALTA_PRODUCTO_JPA, bebidaT);
						
						
					} else if (tipoProducto.equals("Pizza")) {
						String masa = masaBox.getSelectedItem().toString();
						String tam = tamBox.getSelectedItem().toString();

						TPizza pizzaT = new TPizza(nombre, precio, stock, tam, masa);

						Controller.getInstance().action(Evento.ALTA_PRODUCTO_JPA, pizzaT);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null,
							"Hay valores con parámetro nulo o de tipo incorrecto", "ERROR Alta Producto",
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
		acceptButton.setPreferredSize(new Dimension(150,30));

		add(mainPanel);

		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_ALTA_PRODUCTO_JPA:
			String[] options = { "Bebida", "Pizza" };
			int n = JOptionPane.showOptionDialog(this, "Que desea dar de alta?", null, JOptionPane.YES_OPTION,
					JOptionPane.QUESTION_MESSAGE, null, options, options[1]);
			if (n == JOptionPane.YES_OPTION) {
				initGUI("Bebida");
			} else if (n == JOptionPane.NO_OPTION) {
				initGUI("Pizza");
			}
			break;
		case Evento.ALTA_PRODUCTO_JPA:
			JOptionPane.showMessageDialog(this, "El producto se dio de alta con éxito con ID: " + (Integer) datos,
					title, JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_JPA_YA_EXISTE:
			JOptionPane.showMessageDialog(this, "Este producto ya existe", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}

	}

}
