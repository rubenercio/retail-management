package presentacion.guis.venta;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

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
import negocio.venta.TCarrito;
import negocio.venta.TLineaVentaProducto;
import negocio.venta.TVenta;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;
import utils.Pair;


public class GUIDevolverVenta extends JFrame implements IGUI{

	private static final String title = "Devolver Venta";
	private static final long serialVersionUID = 1L;
	private CarritoTableModel carritoTableModel;

	public GUIDevolverVenta() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}

	public void initGUI(Pair<TCarrito, List<TLineaVentaProducto>> datos) {
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
		mainPanel.add(Box.createVerticalStrut(10));
		
		JLabel helpLabel = new JLabel("Introduzca los datos del producto que desea devolver de la Venta con Id: " + datos.getKey().getVenta().getId());
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
		
		mainPanel.add(Box.createVerticalStrut(10));

		
		JTextField idProductoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Id del Producto: ", idProductoField));
		
		JTextField cantidadField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Cantidad: ", cantidadField));
		
		
		
		JPanel carritoTablePanel = new JPanel();
		carritoTablePanel.setLayout(new BoxLayout(carritoTablePanel, BoxLayout.Y_AXIS));
		carritoTableModel = new CarritoTableModel();
		carritoTablePanel.add(ComponentsBuilder.buildTable2(carritoTableModel, new Dimension(800, 300)));
		for(TLineaVentaProducto p : datos.getValue())
		{
			carritoTableModel.addProduct(p.getIdProducto(), p.getCantidad());
			datos.getKey().addProducto(new TLineaVentaProducto(datos.getKey().getVenta().getId(), p.getIdProducto(), p.getCantidad()));
		}
		mainPanel.add(carritoTablePanel);
		
		mainPanel.add(Box.createVerticalStrut(10));
		JButton acceptButton = new JButton("DEVOLVER");
		acceptButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					TLineaVentaProducto lineaVentaProducto = new TLineaVentaProducto(datos.getKey().getVenta().getId(), Integer.parseInt(idProductoField.getText()), Integer.parseInt(cantidadField.getText()));
					Controller.getInstance().action(Evento.DEVOLVER_VENTA, lineaVentaProducto);
					GUIDevolverVenta.this.dispose();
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

	@SuppressWarnings("unchecked")
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		
		case Evento.MODIFICAR_VENTA_ESCOGER_PRODUCTOS:
			initGUI((Pair<TCarrito, List<TLineaVentaProducto>>) datos);
			break;
		case Evento.DEVOLVER_VENTA:
			JOptionPane.showMessageDialog(this, "El producto con ID " + (Integer) datos + " se devolvió con éxito.", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
}
