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
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.productoJPA.TBebida;
import negocio.productoJPA.TPizza;
import negocio.productoJPA.TProductoJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarProductoJPA extends JFrame implements IGUI{

	private static final long serialVersionUID = 1L;

	private String title = "Modificar Producto";
	
	private static int id;
	private JCheckBox reactivarCheckBox;
	
	
	public GUIModificarProductoJPA(){
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	
	private void initGUI(){
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
						
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
					
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca el ID del producto que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
						
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Panel de id
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
				
		// Obtener datos cliente Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS PRODUCTO");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_PRODUCTO_JPA, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El ID tiene que ser un número entero", 
							"ERROR obtener datos Producto", JOptionPane.ERROR_MESSAGE);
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
	
	private void initGUI2(TProductoJPA producto){
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
						
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del producto que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
						
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Nombre
		JTextField nombreField = new JTextField(10);
		nombreField.setText(producto.getNombre());
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));

		// Precio
		JTextField precioField = new JTextField(10);
		precioField.setText(Double.toString(producto.getPrecio()));
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Precio: ", precioField));

		// Stock
		JTextField stockField = new JTextField(10);
		stockField.setText(Integer.toString(producto.getStock()));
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
		if (producto instanceof TBebida) {
			nombreBebidaField.setText(((TBebida) producto).getNombreBebida());
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre Bebida: ", nombreBebidaField));
			saborField.setText(((TBebida) producto).getSabor());
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Sabor: ", saborField));
			if(((TBebida) producto).isAlcohol())
				alcoholBox.setSelectedIndex(0);
			else
				alcoholBox.setSelectedIndex(1);
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Tiene alcohol: ", alcoholBox));
		} else {
			if(((TPizza) producto).getMasa().equals("Fina"))
				masaBox.setSelectedIndex(0);
			else if(((TPizza) producto).getMasa().equals("Original"))
				masaBox.setSelectedIndex(1);
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Masa: ", masaBox));
			
			if(((TPizza) producto).getMasa().equals("Pequeña"))
				tamBox.setSelectedIndex(0);
			else if(((TPizza) producto).getMasa().equals("Mediana"))
				tamBox.setSelectedIndex(1);
			else
				tamBox.setSelectedIndex(2);
			mainPanel.add(ComponentsBuilder.createComboBoxPanel("Tamaño: ", tamBox));
		}
		
		// Checkbox de reactivación
        reactivarCheckBox = new JCheckBox("Reactivar Producto");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);

		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String nombre = nombreField.getText();
					Double precio = Double.parseDouble(precioField.getText());
					int stock = Integer.parseInt(stockField.getText());
					boolean activo = reactivarCheckBox.isSelected();

					if (producto instanceof TBebida) {
						String nombreBebida = nombreBebidaField.getText();
						String sabor = saborField.getText();
						boolean alcohol = false;
						if (alcoholBox.getSelectedItem().equals("Si")) {
							alcohol = true;
						}

						TBebida bebidaT = new TBebida(id, nombre, precio, stock, activo, alcohol, sabor, nombreBebida);
								

						Controller.getInstance().action(Evento.MODIFICAR_PRODUCTO_JPA, bebidaT);
								
								
					} else {
						String masa = masaBox.getSelectedItem().toString();
						String tam = tamBox.getSelectedItem().toString();

						TPizza pizzaT = new TPizza(id, nombre, precio, stock, tam, masa, activo);

						Controller.getInstance().action(Evento.MODIFICAR_PRODUCTO_JPA, pizzaT);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null,
							"<html>Hay valores con parámetro nulo o de tipo incorrecto</html>", "ERROR Alta Producto",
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
		switch(evento){
		case Evento.GUI_MODIFICAR_PRODUCTO_JPA:
			initGUI();
			break;
		case Evento.MODIFICAR_OBTENER_PRODUCTO_JPA:
			TProductoJPA producto = (TProductoJPA) datos;
			initGUI2(producto);
			// Configuración del checkbox de activación
            boolean activo = producto.isActivo();
            reactivarCheckBox.setSelected(activo);
            reactivarCheckBox.setVisible(!activo); // Mostrar solo si está inactivo
			break;
		case Evento.MODIFICAR_PRODUCTO_JPA:
			JOptionPane.showMessageDialog(this, "El producto se modifico con éxito" , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El producto no existe", "ERROR buscando producto", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PRODUCTO_JPA_NOMBRE_DUPLICADO:
			JOptionPane.showMessageDialog(this, "El producto no puede tener el mismo nombre que otro producto", "ERROR Modificar Producto", JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}

}
