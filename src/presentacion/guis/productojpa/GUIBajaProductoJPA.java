package presentacion.guis.productojpa;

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

import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIBajaProductoJPA extends JFrame implements IGUI{

	private static final long serialVersionUID = 1L;
	
	private String title = "Baja Producto";
	
	public GUIBajaProductoJPA(){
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
		JLabel helpLabel = new JLabel("Introduzca el id del producto que deseas dar de baja");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		JButton acceptButton = new JButton("ACEPTAR");
		
		acceptButton.addActionListener(new ActionListener(){

			@Override
			public void actionPerformed(ActionEvent e) {
				try{
					int id = Integer.parseInt(idField.getText());
					
					Controller.getInstance().action(Evento.BAJA_PRODUCTO_JPA, id);
					dispose();
				}
				catch(NumberFormatException nfe){
					JOptionPane.showMessageDialog(new Frame(), "El ID tiene que ser un numero entero", 
							"ERROR baja producto", JOptionPane.ERROR_MESSAGE);
				}
				catch(Exception ex){
					JOptionPane.showMessageDialog(new Frame(), ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
		switch(evento){
		case Evento.GUI_BAJA_PRODUCTO_JPA:
			initGUI();
			break;
		case Evento.BAJA_PRODUCTO_JPA:
			JOptionPane.showMessageDialog(this, "El producto se dio de baja con exito con ID " + (Integer) datos , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.PRODUCTO_BAJA_JPA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"El producto a dar de baja no existe", "ERROR baja Producto", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.PRODUCTO_BAJA_JPA_YA_INACTIVO:
			JOptionPane.showMessageDialog(this,"El producto a dar de baja está ya inactivo", "ERROR baja Producto", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.PRODUCTO_BAJA_JPA_CON_INGREDIENTES_ACTIVOS:
			JOptionPane.showMessageDialog(this,"El producto a dar de baja tiene ingredientes activos", "ERROR baja Producto", JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
			
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
	}

}
