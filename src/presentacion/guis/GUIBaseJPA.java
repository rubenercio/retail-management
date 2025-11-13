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

public abstract class GUIBaseJPA extends GUIBase implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public abstract void actualizar(int evento, Object datos);

	@Override
	protected JPanel buildEntityButtonsPanel() {
		JPanel buttonsEntityJPAPanel = new JPanel();
		buttonsEntityJPAPanel.setLayout(new FlowLayout());
		
		buttonsEntityJPAPanel.setBackground(Colors.DARK_BLUE);
		
		// Ingrediente
		JButton ingredienteButton = ComponentsBuilder.createButton("INGREDIENTE");
		ingredienteButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_INGREDIENTE_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(ingredienteButton);
		
		// Producto
		JButton productoButton = ComponentsBuilder.createButton("PRODUCTO");
		productoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRODUCTO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(productoButton);
		
		// Turno
		JButton turnoButton = ComponentsBuilder.createButton("TURNO");
		turnoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_TURNO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(turnoButton);
		
		// Empleado
		JButton empleadoButton = ComponentsBuilder.createButton("EMPLEADO");
		empleadoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_EMPLEADO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(empleadoButton);
		
		// Cliente
		JButton clienteButton = ComponentsBuilder.createButton("CLIENTE");
		clienteButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_CLIENTE_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(clienteButton);
		
		// Pedido
		JButton pedidoButton = ComponentsBuilder.createButton("PEDIDO");
		pedidoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PEDIDO_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		buttonsEntityJPAPanel.add(pedidoButton);
		
		return buttonsEntityJPAPanel;
	}

	@Override
	protected abstract JPanel buildCenterContentPanel();

}
