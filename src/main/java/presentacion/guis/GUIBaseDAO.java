package presentacion.guis;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public abstract class GUIBaseDAO extends GUIBase implements IGUI {
private static final long serialVersionUID = 1L;
	
	public GUIBaseDAO() {
		super();
	}

	@Override
	public abstract void actualizar(int evento, Object datos);
	
	@Override
	protected JPanel buildEntityButtonsPanel() {
		JPanel buttonsEntityDAOPanel = new JPanel();
		buttonsEntityDAOPanel.setLayout(new FlowLayout());
		
		buttonsEntityDAOPanel.setBackground(Colors.DARK_BLUE);
		
		JButton marcaButton = ComponentsBuilder.createButton("MARCA");
		marcaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_MARCA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(marcaButton);
		
		JButton productoButton = ComponentsBuilder.createButton("PRODUCTO");
		productoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRODUCTO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(productoButton);
		
		JButton proveedorButton = ComponentsBuilder.createButton("PROVEEDOR");
		proveedorButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PROVEEDOR, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(proveedorButton);
		
		JButton clienteButton = ComponentsBuilder.createButton("CLIENTE");
		clienteButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_CLIENTE, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(clienteButton);
		
		JButton empleadoButton = ComponentsBuilder.createButton("EMPLEADO");
		empleadoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_EMPLEADO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(empleadoButton);
		
		JButton ventaButton = ComponentsBuilder.createButton("VENTA");
		ventaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_VENTA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityDAOPanel.add(ventaButton);
		
		return buttonsEntityDAOPanel;
	}
	
	protected abstract JPanel buildCenterContentPanel();
}
