package presentacion.guis.pedidojpa;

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

import negocio.pedido.TCarritoJPA;
import negocio.pedido.TPedido;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIAbrirPedidoJPA extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	private static final String title = "Abrir Pedido";

	public GUIAbrirPedidoJPA() {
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
		
		JLabel helpLabel = new JLabel("Introduzca el Id del Empleado y el Id del Cliente del pedido");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		JTextField idEmpleadoField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Id del Empleado: ", idEmpleadoField));
		
		JTextField idClienteField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Id del Cliente: ", idClienteField));
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		
		ActionListener acceptAction = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int idEmpleado = Integer.parseInt(idEmpleadoField.getText());
					int idCliente = Integer.parseInt(idClienteField.getText());
					TCarritoJPA carrito = new TCarritoJPA(new TPedido(idEmpleado, idCliente));
					Controller.getInstance().action(Evento.GUI_MODIFICAR_PRODUCTOS_PEDIDO_JPA, carrito); // TODO aqui mandar el carrito
					dispose();				
				}
				catch(NumberFormatException ex) {
					JOptionPane.showMessageDialog(null, "Los IDs tienen que ser numeros enteros", "ERROR Abrir Venta", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(),e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
			
		};
		
		acceptButton.addActionListener(acceptAction);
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
		case Evento.GUI_ABRIR_PEDIDO_JPA:
			initGUI();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
}
