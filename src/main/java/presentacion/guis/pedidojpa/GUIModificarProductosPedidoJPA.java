package presentacion.guis.pedidojpa;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.pedido.TCarritoJPA;
import negocio.pedido.TLineaPedido;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarProductosPedidoJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	private static final String title = "Productos del pedido";
	private CarritoJPATableModel carritoTableModel;
	
	public GUIModificarProductosPedidoJPA() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	
	public void initGUI(TCarritoJPA carrito) {
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
		mainPanel.add(Box.createVerticalStrut(10));
		
		JLabel helpLabel = new JLabel("Introduzca los productos deseados en el pedido");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		JButton addProductoButton = ComponentsBuilder.createButton2("AÑADIR PRODUCTO");
		addProductoButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JDialog dialog = new JDialog(GUIModificarProductosPedidoJPA.this, "Añadir Producto", true);
				dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
				dialog.getRootPane().setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
				// Titulo
				dialog.add(ComponentsBuilder.createTitleLabel("AÑADIR PRODUCTO"));
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JLabel label = new JLabel("Introduzca los datos del producto que deseas añadir");
				label.setFont(new Font("Arial", Font.BOLD, 16));
				label.setAlignmentX(Component.CENTER_ALIGNMENT);
				dialog.add(label);
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JTextField idProductoField = new JTextField(10);
				JTextField cantidadField = new JTextField(10);
				dialog.add(ComponentsBuilder.createTextFieldPanel("Id del Producto: ", idProductoField));
				dialog.add(ComponentsBuilder.createTextFieldPanel("Cantidad: ", cantidadField));
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JButton acceptButton = new JButton("ACEPTAR");
				acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);

				acceptButton.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						try {
							
							int idProducto = Integer.parseInt(idProductoField.getText());
							int cantidad = Integer.parseInt(cantidadField.getText());
							
							if(cantidad < 1){
								JOptionPane.showMessageDialog(null, "La cantidad del producto no puede ser menor que 1", "ERROR", JOptionPane.ERROR_MESSAGE);
							} else {
								if(carrito.getLineaPedidoByIdProducto(idProducto) != null) {
									carrito.getLineaPedidoByIdProducto(idProducto).setCantidad(carrito.getLineaPedidoByIdProducto(idProducto).getCantidad() + cantidad);
									carritoTableModel.addQuantity(idProducto, cantidad);
								} else {
									carrito.addProducto(new TLineaPedido(carrito.getPedido().getId(), idProducto, cantidad));
									carritoTableModel.addProduct(idProducto, cantidad);
								}
							}
							dialog.dispose();
						} catch (NumberFormatException ex) {
							JOptionPane.showMessageDialog(dialog, "El id y la cantidad deben ser números enteros", "ERROR", JOptionPane.ERROR_MESSAGE);
						} catch (Exception e1) {
							JOptionPane.showMessageDialog(dialog, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				});
				dialog.add(acceptButton);
				dialog.setResizable(false);
				dialog.pack(); 
				dialog.setLocationRelativeTo(GUIModificarProductosPedidoJPA.this); 
				dialog.setVisible(true); 

			}
		});
		buttonPanel.add(addProductoButton);
		
		JButton eliminarProductoButton = ComponentsBuilder.createButton2("ELIMINAR PRODUCTO");
		eliminarProductoButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				JDialog dialog = new JDialog(GUIModificarProductosPedidoJPA.this, "Eliminar Producto", true);
				dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
				dialog.getRootPane().setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
				// Titulo
				dialog.add(ComponentsBuilder.createTitleLabel("ELIMINAR PRODUCTO"));
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JLabel label = new JLabel("Introduzca el id del producto que desea eliminar");
				label.setFont(new Font("Arial", Font.BOLD, 16));
				label.setAlignmentX(Component.CENTER_ALIGNMENT);
				dialog.add(label);
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JTextField idProductoField = new JTextField(10);
				dialog.add(ComponentsBuilder.createTextFieldPanel("Id del Producto: ", idProductoField));
				
				// Espacio
				dialog.add(Box.createVerticalStrut(10));
				
				JButton acceptButton = new JButton("ACEPTAR");
				acceptButton.setAlignmentX(CENTER_ALIGNMENT);
				acceptButton.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						try {
							int idProducto = Integer.parseInt(idProductoField.getText());
							
							if(carrito.getLineaPedidoByIdProducto(idProducto) != null)
								carrito.deleteProduct(idProducto);
							else
								JOptionPane.showMessageDialog(null, "El producto no se encuentra en el carrito", "ERROR", JOptionPane.ERROR_MESSAGE);
								
							
							carritoTableModel.removeProduct(idProducto);
							dialog.dispose();
						} catch (NumberFormatException ex) {
							JOptionPane.showMessageDialog(dialog, "El id debe ser un número entero", "ERROR", JOptionPane.ERROR_MESSAGE);
						} catch (Exception e1) {
							JOptionPane.showMessageDialog(dialog, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
						}
					}
				});
				dialog.add(acceptButton);
			
				dialog.setResizable(false);
				dialog.pack(); 
				dialog.setLocationRelativeTo(GUIModificarProductosPedidoJPA.this); 
				dialog.setVisible(true); 

			}
		});
		buttonPanel.add(eliminarProductoButton);
		mainPanel.add(buttonPanel);
		
		JPanel carritoTablePanel = new JPanel();
		carritoTablePanel.setLayout(new BoxLayout(carritoTablePanel, BoxLayout.Y_AXIS));
		carritoTableModel = new CarritoJPATableModel();
		carritoTablePanel.add(ComponentsBuilder.buildTable2(carritoTableModel, new Dimension(800, 300)));
		mainPanel.add(carritoTablePanel);
		
		mainPanel.add(Box.createVerticalStrut(10));
		JButton acceptButton = new JButton("CERRAR");
		acceptButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.CERRAR_PEDIDO, carrito);
					GUIModificarProductosPedidoJPA.this.dispose();
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Los IDs tienen que ser numeros enteros", "ERROR", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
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
		case Evento.GUI_MODIFICAR_PRODUCTOS_PEDIDO_JPA:
			initGUI((TCarritoJPA) datos);
			break;
		case Evento.ALTA_PEDIDO_JPA:
			JOptionPane.showMessageDialog(this, "El pedido se dio de alta con éxito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_EMPLEADO_NO_ENCONTRADO:
			JOptionPane.showMessageDialog(this, "El empleado no está registrado" , title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_EMPLEADO_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El empleado no está activo " , title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_CLIENTE_NO_ENCONTRADO:
			JOptionPane.showMessageDialog(this, "El cliente no está registrado", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_CLIENTE_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente no está activo", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_SIN_PRODUCTOS:
			JOptionPane.showMessageDialog(this, "El pedido no tiene productos" , title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_ABRIR_PRODUCTO_DUPLICADO:
			JOptionPane.showMessageDialog(this, "El pedido tiene productos duplicados", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El pedido tiene por lo menos un producto que no está registrado", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_PRODUCTO_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El pedido tiene por lo menos un producto que no está activo" , title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.PEDIDO_SIN_EXISTENCIAS:
			JOptionPane.showMessageDialog(this, "El pedido tiene por lo menos un producto sin existencias"  , title,
					JOptionPane.ERROR_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}
	}

}
