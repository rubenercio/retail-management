package presentacion.guis.producto;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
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

import negocio.producto.TProducto;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAltaProducto  extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	private static final String title = "Alta Producto";

	public GUIAltaProducto() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	private void initGUI(){
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del producto que deseas dar de alta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
				
		// Panel de nombre
		JTextField nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		
		JTextField stockField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Stock: ", stockField));
				
		JTextField precioField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Precio: ", precioField)); 
		
		JTextField idMarcaField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Marca: ", idMarcaField));
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
					
			@Override
			public void actionPerformed(ActionEvent e) {
				String nombre = nombreField.getText();
				Integer stock = Integer.parseInt(stockField.getText());
				Double precio = Double.parseDouble(precioField.getText());
				Integer idMarca = Integer.parseInt(idMarcaField.getText());
				
				TProducto p = new TProducto(nombre, precio, stock, idMarca);
				Controller.getInstance().action(Evento.ALTA_PRODUCTO, p);
				dispose();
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
		switch (evento) {
		case Evento.GUI_ALTA_PRODUCTO:
			initGUI();
			break;
		case Evento.ALTA_PRODUCTO:
			JOptionPane.showMessageDialog(this, "El producto se dio de alta con éxito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.MARCA_INACTIVA:
			JOptionPane.showMessageDialog(this, "MARCA INACTIVA", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "MARCA NO EXISTE", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
	
}
