package presentacion.guis.producto;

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

import negocio.producto.TProducto;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarProducto extends JFrame implements IGUI{
	private static final String title = "Modificar Producto";
	private static final long serialVersionUID = 1L;
	
	private JTextField idField;
	private JTextField nombreField;
	private JTextField stockField;
	private JTextField precioField;
	private JTextField idMarcaField;
	
	private JCheckBox reactivarCheckBox;
	
	public GUIModificarProducto() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	public void initGUI() {
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		JLabel helpLabel = new JLabel("Introduzca el ID del producto que deseas editar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		
		// Obtener datos marca Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS PRODUCTO");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_PRODUCTO, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS MARCA", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(obtenerDatosButton);
		obtenerDatosButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
		
		
		
		mainPanel.add(Box.createVerticalStrut(10));
		
		nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		
		stockField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Stock: ", stockField));
		
		precioField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Precio: ", precioField));
		
		idMarcaField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Marca: ", idMarcaField));
		
	   // Checkbox de reactivación
        reactivarCheckBox = new JCheckBox("Reactivar Producto");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);
		
		// Aceptar Button
		JButton acceptButton = new JButton("ACEPTAR");
		
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					String nombre = nombreField.getText();
					boolean activo = reactivarCheckBox.isSelected();  
					double precio = Double.parseDouble(precioField.getText());
					int idMarca = Integer.parseInt(idMarcaField.getText());
					int stock = Integer.parseInt(stockField.getText());
					
					TProducto producto = new TProducto(id, nombre, stock, precio, idMarca, activo);
					Controller.getInstance().action(Evento.MODIFICAR_PRODUCTO, producto);
					dispose();
				}  catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS MARCA", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(),e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(acceptButton);
		acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
		
		
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
		
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_MODIFICAR_PRODUCTO:
			initGUI();
			break;
		case Evento.MODIFICAR_OBTENER_PRODUCTO:
			initGUI();
			TProducto p = (TProducto) datos;
			idField.setText(Integer.toString(p.getIdProducto()));
			nombreField.setText(p.getNombre());
			stockField.setText(String.valueOf(p.getStock()));
			precioField.setText(String.valueOf(p.getPrecio()));
			idMarcaField.setText(String.valueOf(p.getIdMarca()));
			// Configuración del checkbox de activación
            boolean activo = p.isActivo();
            reactivarCheckBox.setSelected(activo);
            reactivarCheckBox.setVisible(!activo); // Mostrar solo si está inactivo
			break;
		case Evento.MODIFICAR_PRODUCTO:
			JOptionPane.showMessageDialog(this, "El producto se ha modificado con éxito" , title,
				JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El producto no existe", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
			
		case Evento.MARCA_INACTIVA:
			JOptionPane.showMessageDialog(this, "LA marca de ese producto esta inactiva", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "Producto no existe", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_FORMATO_ERRONEO:
			JOptionPane.showMessageDialog(this, "Formato del producto erroneo", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_MODIFICAR_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"No se puede modificar un producto a inactivo", "ERROR Modificar Producto", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		}
	}
}
