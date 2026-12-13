package presentacion.guis.venta;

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

import negocio.venta.TCarrito;
import negocio.venta.TVenta;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIEscogerVenta extends JFrame implements IGUI{

	private static final String title = "Escoger Venta";
	private static final long serialVersionUID = 1L;
	
	public GUIEscogerVenta() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setTitle(title);
	}
	public void initGUI() {
		// TODO Auto-generated method stub
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		JLabel helpLabel = new JLabel("Introduzca el Id de la Venta");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		JTextField idVentaField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Id de la Venta: ", idVentaField));
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		
		ActionListener acceptAction = new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					TCarrito carrito = new TCarrito();
					int idVenta = Integer.parseInt(idVentaField.getText());

					carrito.setVenta(new TVenta(idVenta));
					Controller.getInstance().action(Evento.MODIFICAR_VENTA_ESCOGER_PRODUCTOS, carrito);
					GUIEscogerVenta.this.dispose();					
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
		case Evento.GUI_ESCOGER_VENTA:
			initGUI();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
	
}
