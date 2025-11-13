package presentacion.guis.marca;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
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

import negocio.marca.TMarca;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseDAO;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIMarca extends GUIBaseDAO implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private MarcaTableModel marcaTableModel;
	
	public GUIMarca() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_MARCA:
			break;
		case Evento.LISTAR_MARCAS:
			List<TMarca> marcas = (List<TMarca>) datos;
			
			if (marcas.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay marcas", "Listar Marcas",
						JOptionPane.INFORMATION_MESSAGE);
			
			for (TMarca marca : marcas) {
				marcaTableModel.addMarca(marca);
			}
			break;
		case Evento.MOSTRAR_MARCA_NO_EXISTE:
			JOptionPane.showMessageDialog(this,"La marca no existe", "ERROR Mostrar Marca", 
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MOSTRAR_MARCA:
			TMarca marca = (TMarca) datos;
			
			marcaTableModel.addMarca(marca);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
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
		
		JLabel titleLabel = new JLabel("MARCA", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);
		
		centerContentPanel.add(Box.createVerticalStrut(20));
		
		JPanel buttonsPanel = buildButtonsPanel();
		centerContentPanel.add(buttonsPanel);
		
		centerContentPanel.add(Box.createVerticalStrut(100));
		
		centerContentPanel.add(buildTablePanel());
		
		 // Espacio al final para juntar los componentes CAMBIAR SI ES NECESARIO AL A�ADIR M�S COSAS
		centerContentPanel.add(Box.createVerticalStrut(300));
		
		return centerContentPanel;
	}
	
	private JPanel buildButtonsPanel() {
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonPanel.setBackground(Colors.LIGHT_BLUE);
		
		JButton altaButton = ComponentsBuilder.createButton2("ALTA");
		altaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ALTA_MARCA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(altaButton);
		
		JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
		modificarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_MODIFICAR_MARCA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(modificarButton);
		
		JButton bajaButton = ComponentsBuilder.createButton2("BAJA");
		bajaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_BAJA_MARCA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonPanel.add(bajaButton);
		
		return buttonPanel;
	}
	
	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);
		
		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		JLabel listarLabel = new JLabel("LISTAR MARCAS");
		JButton listarButton = new JButton("LISTAR");
		
		JPanel panelListarButton = new JPanel(new FlowLayout());
		panelListarButton.setBackground(Colors.LIGHT_BLUE);
		panelListarButton.add(listarLabel);
		panelListarButton.add(listarButton);
		
		listarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_MARCAS, null);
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
					Controller.getInstance().action(Evento.MOSTRAR_MARCA, id);
					dispose();
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonsPanel.add(panelMostrarButton);
		
		panel.add(buttonsPanel);
		
		marcaTableModel = new MarcaTableModel();
		panel.add(ComponentsBuilder.buildTable(marcaTableModel, new Dimension(800, 300)));
		return panel;
	}

}
