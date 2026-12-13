package presentacion.guis.lineaproveedorproducto;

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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.lineaproveedorproducto.TLineaProveedorProducto;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIDesvincularProveedorProducto extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private String title = "Desvincular Proveedor Producto";
	
	private JTextField idProductoField;
	private JTextField idProveedorField;
	
	
	public GUIDesvincularProveedorProducto() {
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
		JLabel helpLabel = new JLabel("Introduzca el ID del Producto y Proveedor que desee desvincular");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		idProductoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Producto: ", idProductoField));
		
		idProveedorField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID Proveedor: ", idProveedorField));
		
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int idProducto = Integer.parseInt(idProductoField.getText());
					int idProveedor = Integer.parseInt(idProveedorField.getText());
					
					TLineaProveedorProducto lineaProveedorProducto = new TLineaProveedorProducto(idProducto, idProveedor);
					
					Controller.getInstance().action(Evento.DESVINCULAR_PROVEEDOR_PRODUCTO, lineaProveedorProducto);
					dispose();					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(new Frame(), ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(acceptButton);
		acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        acceptButton.setPreferredSize(new Dimension(150, 30));
		
        // Espacio
     	mainPanel.add(Box.createVerticalStrut(10));
		
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_DESVINCULAR_PROVEEDOR_PRODUCTO:
			initGUI();
			break;
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO:
			JOptionPane.showMessageDialog(this, "La desvinculación de proveedor producto con ID " + (Integer) datos + " se dio con éxito", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "La vinculación entre el proveedor y el producto no existe", 
					"ERROR Desvincular Proveedor y Producto", JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO_YA_INACTIVO:
			JOptionPane.showMessageDialog(this, "Ya están desvinculados el proveedor y el producto", 
					"ERROR Desvincular Proveedor y Producto", JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
				JOptionPane.ERROR_MESSAGE);
			break;
		}
	}

}
