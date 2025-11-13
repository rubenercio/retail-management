package presentacion.guis.producto;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;

import presentacion.controller.Controller;
import presentacion.controller.Evento;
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

import presentacion.guis.GUIBaseDAO;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;
import negocio.producto.*;

public class GUIProducto extends GUIBaseDAO implements IGUI {
	
	private static final long serialVersionUID = 1L;
	private ProductoTableModel productoTableModel;
	
	private JLabel idProductoMasVendidoQueryLabel;
	private JLabel nombreProductoMasVendidoQueryLabel;
	
	public GUIProducto() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		
		switch (evento) {
		case Evento.GUI_PRODUCTO:
			break;
		case Evento.MOSTRAR_PRODUCTO:
			TProducto productoLeido = (TProducto) datos;
			
			if (productoLeido == null)
				JOptionPane.showMessageDialog(new Frame(), "El producto no existe", "Error", JOptionPane.ERROR_MESSAGE);
			else {
				productoTableModel.clearTable();
				productoTableModel.addProduct((TProducto) datos);
			}
			break;	
		case Evento.LISTAR_PRODUCTOS:
			@SuppressWarnings("unchecked")
			List<TProducto> productos = (List<TProducto>) datos;
			
			if (productos.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay productos", "Listar Productos",
						JOptionPane.INFORMATION_MESSAGE);
			
			productoTableModel.clearTable();
			for (TProducto producto : productos) {
				productoTableModel.addProduct(producto);
			}
			break;
		case Evento.LISTAR_PRODUCTOS_POR_MARCA:
			@SuppressWarnings("unchecked")
			List<TProducto> productosMarca = (List<TProducto>) datos;
			
			if (productosMarca.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "La marca no tiene productos", "Listar Productos por Marca",
						JOptionPane.INFORMATION_MESSAGE);
			
			productoTableModel.clearTable();
			for (TProducto producto : productosMarca) {
				productoTableModel.addProduct(producto);
			}
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA:
			@SuppressWarnings("unchecked")
			List<TProducto> productosVenta = (List<TProducto>) datos;
			
			if (productosVenta.isEmpty()) {
				JOptionPane.showMessageDialog(new Frame(), "La venta no tiene productos", "Listar Productos por Venta",
						JOptionPane.INFORMATION_MESSAGE);
			}
			productoTableModel.clearTable();
			for (TProducto producto : productosVenta) {
				productoTableModel.addProduct(producto);
			}
			break;
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR:
			@SuppressWarnings("unchecked") 
			List<TProducto> productosProveedor = (List<TProducto>) datos;
			
			if (productosProveedor.isEmpty()) {
				JOptionPane.showMessageDialog(new Frame(), "El proveedor no tiene productos", "Listar Productos por Proveedor",
						JOptionPane.INFORMATION_MESSAGE);
			}
			productoTableModel.clearTable();
			for (TProducto producto : productosProveedor) {
				productoTableModel.addProduct(producto);
			}
			break;
		case Evento.PRODUCTO_MAS_VENDIDO:
			TProducto productoMasVendido = (TProducto) datos;
			if (productoMasVendido == null) {
				JOptionPane.showMessageDialog(new Frame(), "No hay productos con ventas", "Query Producto Más Vendido",
						JOptionPane.INFORMATION_MESSAGE);
			} else {
				idProductoMasVendidoQueryLabel.setText("ID: " + productoMasVendido.getIdProducto());
				nombreProductoMasVendidoQueryLabel.setText("Nombre: " + productoMasVendido.getNombre());
			}
			break;
		case Evento.MOSTRAR_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(new Frame(), "El producto no existe", "Error mostrar Producto",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(new Frame(), "La marca no existe", "Error listar Productos por Marca",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_MARCA_INACTIVA:
			JOptionPane.showMessageDialog(new Frame(), "La marca esta inactiva", "Error listar Productos por Marca",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "La venta no existe", "Error listar Productos por Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_INACTIVA:
			JOptionPane.showMessageDialog(this, "La venta está inactiva", "Error listar Productos por Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS:
			JOptionPane.showMessageDialog(this, "La venta no tiene productos", "Error listar Productos por Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El proveedor no existe", "Error listar Productos por Proveedor",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_INACTIVO:
			JOptionPane.showMessageDialog(this, "El proveedor está inactivo", "Error listar Productos por Proveedor",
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
		
		JLabel titleLabel = new JLabel("PRODUCTO", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);
		
		centerContentPanel.add(Box.createVerticalStrut(20));
		
		JPanel buttonsPanel = buildButtonsPanel();
		
		centerContentPanel.add(buttonsPanel);
		
		centerContentPanel.add(Box.createVerticalStrut(50));
		
		centerContentPanel.add(buildTablePanel());
		
		centerContentPanel.add(Box.createVerticalStrut(20));
		
		centerContentPanel.add(buildProductoMasVendidoQueryPanel());
		
		 // Espacio al final para juntar los componentes CAMBIAR SI ES NECESARIO AL A�ADIR M�S COSAS
		centerContentPanel.add(Box.createVerticalStrut(150));
		
		
		return centerContentPanel;
	}
	
	private JPanel buildButtonsPanel() {
	    JPanel buttonsPanel = new JPanel();
	    buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
	    buttonsPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    JButton altaButton = ComponentsBuilder.createButton2("ALTA");
	    altaButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                Controller.getInstance().action(Evento.GUI_ALTA_PRODUCTO, null);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    });
	    buttonsPanel.add(altaButton);

	    JButton bajaButton = ComponentsBuilder.createButton2("BAJA");
	    bajaButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                Controller.getInstance().action(Evento.GUI_BAJA_PRODUCTO, null);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    });
	    buttonsPanel.add(bajaButton);

	    JButton vincularProveedorButton = ComponentsBuilder.createButton2("VINCULAR PROVEEDOR");
	    vincularProveedorButton.addActionListener(new ActionListener() {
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
	    buttonsPanel.add(vincularProveedorButton);

	    JButton desvincularProveedorButton = ComponentsBuilder.createButton2("DESVINCULAR PROVEEDOR");
	    desvincularProveedorButton.addActionListener(new ActionListener() {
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
	    buttonsPanel.add(desvincularProveedorButton);

	    // Botón de "MODIFICAR" agregado debajo de los demás botones
	    JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
	    modificarButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                Controller.getInstance().action(Evento.GUI_MODIFICAR_PRODUCTO, null);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    });
	    buttonsPanel.add(modificarButton);

	    return buttonsPanel;
	}

	
	private JPanel buildTablePanel() {
	    JPanel panel = new JPanel();
	    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
	    panel.setBackground(Colors.LIGHT_BLUE);
	    
	    JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
	    buttonsPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    JLabel listarLabel = new JLabel("LISTAR PRODUCTOS");
	    JButton listarButton = new JButton("LISTAR");
	    
	    JPanel panelListarButton = new JPanel(new FlowLayout());
	    panelListarButton.setBackground(Colors.LIGHT_BLUE);
	    panelListarButton.add(listarLabel);
	    panelListarButton.add(listarButton);
	    
	    listarButton.addActionListener(new ActionListener() {
	        
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                Controller.getInstance().action(Evento.LISTAR_PRODUCTOS, null);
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
	                Controller.getInstance().action(Evento.MOSTRAR_PRODUCTO, id);
	                dispose();
	            } catch (NumberFormatException ex) {                        
	                JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	        
	    });
	    buttonsPanel.add(panelMostrarButton);
	    
	    // MOSTRAR POR MARCA
	    
	    JPanel mostrarPorMarcaPanel = new JPanel(new FlowLayout());
	    mostrarPorMarcaPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    JTextField mostrarPorMarcaIdTextField = new JTextField(4);
	    JPanel TextMostrarPorMarca = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR MARCA:", mostrarPorMarcaIdTextField);
	    TextMostrarPorMarca.setBackground(Colors.LIGHT_BLUE);
	    JButton mostrarPorMarcaButton = new JButton("MOSTRAR");
	    mostrarPorMarcaPanel.add(TextMostrarPorMarca);
	    mostrarPorMarcaPanel.add(mostrarPorMarcaButton);
	    
	    mostrarPorMarcaButton.addActionListener(new ActionListener() {

	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                if (mostrarPorMarcaIdTextField.getText().equals(""))
	                    throw new Exception("Debes de introducir un id");
	                
	                int id = Integer.parseInt(mostrarPorMarcaIdTextField.getText());
	                Controller.getInstance().action(Evento.LISTAR_PRODUCTOS_POR_MARCA, id);
	                dispose();
	            } catch (NumberFormatException ex) {                        
	                JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	        
	    });
	    buttonsPanel.add(mostrarPorMarcaPanel);
	    
	    panel.add(buttonsPanel);
	    
	    JPanel ventaYProveedorPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
	    ventaYProveedorPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    // MOSTRAR POR VENTA
	    
	    JPanel mostrarPorVentaPanel = new JPanel(new FlowLayout());
	    mostrarPorVentaPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    JTextField mostrarPorVentaIdTextField = new JTextField(4);
	    JPanel TextMostrarPorVenta = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR VENTA:", mostrarPorVentaIdTextField);
	    TextMostrarPorVenta.setBackground(Colors.LIGHT_BLUE);
	    JButton mostrarPorVentaButton = new JButton("MOSTRAR");
	    mostrarPorVentaPanel.add(TextMostrarPorVenta);
	    mostrarPorVentaPanel.add(mostrarPorVentaButton);
	    
	    mostrarPorVentaButton.addActionListener(new ActionListener() {

	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                if (mostrarPorVentaIdTextField.getText().equals(""))
	                    throw new Exception("Debes de introducir un id");
	                
	                int id = Integer.parseInt(mostrarPorVentaIdTextField.getText());
	                Controller.getInstance().action(Evento.LISTAR_PRODUCTOS_POR_VENTA, id);
	                dispose();
	            } catch (NumberFormatException ex) {                        
	                JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	        
	    });
	    
	    // Agregar mostrarPorVentaPanel al panel principal después de buttonsPanel para que esté debajo
	    ventaYProveedorPanel.add(mostrarPorVentaPanel);
	    
	    // MOSTRAR POR PROVEEDOR
	    
	    JPanel mostrarPorProveedorPanel = new JPanel(new FlowLayout());
	    mostrarPorProveedorPanel.setBackground(Colors.LIGHT_BLUE);
	    
	    JTextField mostrarPorProveedorIdTextField = new JTextField(4);
	    JPanel MostrarPorProveedorPanel = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR PROVEEDOR:", mostrarPorProveedorIdTextField);
	    MostrarPorProveedorPanel.setBackground(Colors.LIGHT_BLUE);
	    JButton mostrarPorProveeedorButton = new JButton("MOSTRAR");
	    mostrarPorProveedorPanel.add(MostrarPorProveedorPanel);
	    mostrarPorProveedorPanel.add(mostrarPorProveeedorButton);
	    
	    mostrarPorProveeedorButton.addActionListener(new ActionListener() {

	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                if (mostrarPorProveedorIdTextField.getText().equals(""))
	                    throw new Exception("Debes de introducir un id");
	                
	                int id = Integer.parseInt(mostrarPorProveedorIdTextField.getText());
	                Controller.getInstance().action(Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR, id);
	                dispose();
	            } catch (NumberFormatException ex) {                        
	                JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	        
	    });
	    
	    // Agregar mostrarPorVentaPanel al panel principal después de buttonsPanel para que esté debajo
	    ventaYProveedorPanel.add(mostrarPorProveedorPanel);
	    panel.add(ventaYProveedorPanel);
	    
	    productoTableModel = new ProductoTableModel();
	    panel.add(ComponentsBuilder.buildTable(productoTableModel, new Dimension(800, 300)));
	    return panel;
	}

	private JPanel buildProductoMasVendidoQueryPanel() {
		JPanel retPanel = new JPanel();
		retPanel.setLayout(new BoxLayout(retPanel, BoxLayout.Y_AXIS));
		retPanel.setBackground(Colors.LIGHT_BLUE);
		
		JLabel titleLabel = new JLabel("PRODUCTO MÁS VENDIDO", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		retPanel.add(titleLabel);
		
		retPanel.add(Box.createVerticalStrut(20));
		
		
		JButton productoMasVendidoButton = ComponentsBuilder.createButton3("OBTENER PRODUCTO MÁS VENDIDO");
		productoMasVendidoButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		productoMasVendidoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
	                Controller.getInstance().action(Evento.PRODUCTO_MAS_VENDIDO, null);
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
				dispose();
			}
		});
		retPanel.add(productoMasVendidoButton);
		
		retPanel.add(Box.createVerticalStrut(10));
		
		JPanel dataPanel = new JPanel();
		dataPanel.setLayout(new FlowLayout());
		dataPanel.setBackground(Colors.LIGHT_BLUE);
		
		idProductoMasVendidoQueryLabel = new JLabel("");
		idProductoMasVendidoQueryLabel.setFont(new Font("Arial", Font.BOLD, 16));
		dataPanel.add(idProductoMasVendidoQueryLabel);
		
		dataPanel.add(Box.createHorizontalStrut(5));
		
		nombreProductoMasVendidoQueryLabel = new JLabel("");
		nombreProductoMasVendidoQueryLabel.setFont(new Font("Arial", Font.BOLD, 16));
		dataPanel.add(nombreProductoMasVendidoQueryLabel);
		
		retPanel.add(dataPanel);
		
		return retPanel;
	}

	
	
	

}
