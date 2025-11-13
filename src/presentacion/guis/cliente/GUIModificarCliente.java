package presentacion.guis.cliente;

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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.cliente.TCliente;
import negocio.cliente.TClienteMayorista;
import negocio.cliente.TClienteParticular;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarCliente extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private static String title = "Modificar Cliente";
	
	private static int id;
	
	private JCheckBox reactivarCheckBox;
	
	public GUIModificarCliente() {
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
		JLabel helpLabel = new JLabel("Introduzca el ID del cliente que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Panel de id
		JTextField idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		// Obtener datos cliente Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS CLIENTE");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_CLIENTE, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El ID tiene que ser un número entero", 
							"ERROR obtener datos Cliente", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(obtenerDatosButton);
		obtenerDatosButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
				
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}
	
	public void initGUI2(TCliente cliente) {		
		// Establece layout principal
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
		mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
				
		// Titulo
		mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Mensaje de ayuda
		JLabel helpLabel = new JLabel("Introduzca los datos del cliente que desea modificar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		// Panel de email
		JTextField emailField = new JTextField(10);
		emailField.setText(cliente.getEmail());
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Email: ", emailField));
		
		// Panel de suscrito
		String[] opts = { "Si", "No" };
		JComboBox<String> suscritoBox = new JComboBox<String>(opts);
		if (cliente.getSuscrito())
			suscritoBox.setSelectedIndex(0);
		else 
			suscritoBox.setSelectedIndex(1);
		JLabel suscritoLabel = new JLabel("Suscrito: ");
		JPanel comboPanel = new JPanel();
		comboPanel.add(suscritoLabel);
		comboPanel.add(suscritoBox);
		mainPanel.add(comboPanel);
		
		// Panel de nombre o nombre de empresa segun el cliente
		JTextField nombreField = new JTextField(10);
		JTextField nomEmprField = new JTextField(10);
		if (cliente instanceof TClienteParticular) {
			setTitle("Modificar Cliente Mayorista");
			TClienteParticular clPar = (TClienteParticular) cliente;
			nombreField.setText(clPar.getNombre());
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
		}
		else if (cliente instanceof TClienteMayorista) {
			setTitle("Modificar Cliente Mayorista");
			TClienteMayorista clMay = (TClienteMayorista) cliente;
			nomEmprField.setText(clMay.getNombreEmpresa());
			mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre empresa: ", nomEmprField));
		}
		
		// Checkbox de reactivación
        reactivarCheckBox = new JCheckBox("Reactivar cliente");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);
		
		// Accept Button
		JButton acceptButton = new JButton("ACEPTAR");
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String email = emailField.getText();								
					String strSuscrito = (String) suscritoBox.getSelectedItem();
					boolean suscrito = "Si".equals(strSuscrito) ? true : false;
					boolean activo = reactivarCheckBox.isSelected();
				    
					if (cliente instanceof TClienteParticular) {
						String nombre = nombreField.getText();
						TClienteParticular cliParticular = new TClienteParticular(id, email, suscrito,activo, nombre);
						Controller.getInstance().action(Evento.MODIFICAR_CLIENTE, cliParticular);
					}
					else if (cliente instanceof TClienteMayorista) {
						String nombreEmpresa = nomEmprField.getText();
						TClienteMayorista cliMayorista = new TClienteMayorista(id, email, suscrito,activo, nombreEmpresa);
						Controller.getInstance().action(Evento.MODIFICAR_CLIENTE, cliMayorista);
					}
					dispose();
				} catch (NumberFormatException ex1) {
					JOptionPane.showMessageDialog(null, "Error en el tipo de datos", 
							"ERROR modificar Cliente", JOptionPane.ERROR_MESSAGE);
				} catch (IllegalArgumentException ex2) {
					JOptionPane.showMessageDialog(new Frame(), ex2.getMessage(), "Error modificar Cliente", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex3) {
					JOptionPane.showMessageDialog(new Frame(), ex3.getMessage(), "Error modificar Cliente", JOptionPane.ERROR_MESSAGE);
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
		case Evento.GUI_MODIFICAR_CLIENTE:
			initGUI();
			break;
		case Evento.MODIFICAR_OBTENER_CLIENTE:
			TCliente cliente = (TCliente) datos;
			initGUI2(cliente);
			// Configuración del checkbox de activación
            boolean activo = cliente.isActivo();
            reactivarCheckBox.setSelected(activo);
            reactivarCheckBox.setVisible(!activo); // Mostrar solo si está inactivo
			break;
		case Evento.MODIFICAR_CLIENTE:
			JOptionPane.showMessageDialog(this, "El cliente se modifico con éxito", title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.CLIENTE_MODIFICAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"El cliente no existe", "ERROR obteniendo Cliente", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CLIENTE_MODIFICAR_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"No se puede modificar un cliente a inactivo", "ERROR modifcar Cliente", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		case Evento.CLIENTE_MODIFICAR_MAIL_NO_EXISTENTE:
			JOptionPane.showMessageDialog(this,"El mail del cliente no existe", "ERROR buscando cliente por mail", 
					JOptionPane.ERROR_MESSAGE);
			this.dispose();
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}

}
