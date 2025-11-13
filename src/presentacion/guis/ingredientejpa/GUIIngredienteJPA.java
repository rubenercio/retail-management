package presentacion.guis.ingredientejpa;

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

import negocio.ingrediente.TIngrediente;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseJPA;
import presentacion.guis.IGUI;
import presentacion.guis.empleado.EmpleadoTableModel;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIIngredienteJPA extends GUIBaseJPA implements IGUI {
	private static final long serialVersionUID = 1L;
	private IngredienteTableModel ingredienteTableModel;

	public GUIIngredienteJPA() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_INGREDIENTE_JPA:
			break;
		case Evento.MOSTRAR_INGREDIENTE_JPA:
			ingredienteTableModel.addIngredient((TIngrediente) datos);
			break;
		case Evento.LISTAR_INGREDIENTES_JPA:
			List<TIngrediente> ingredientes = (List<TIngrediente>) datos;
			if (ingredientes.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "No hay ingredientes", "Listar Ingredientes",
						JOptionPane.INFORMATION_MESSAGE);
			else {
				for (TIngrediente ingrediente : ingredientes) {
					ingredienteTableModel.addIngredient(ingrediente);
				}
			}
			break;
		case Evento.LISTAR_INGREDIENTES_JPA_POR_PIZZA:
			List<TIngrediente> ingredientesPorPizza = (List<TIngrediente>) datos;
			if (ingredientesPorPizza.isEmpty())
				JOptionPane.showMessageDialog(new Frame(), "La pizza no tiene ingredientes", "Listar Ingredientes Por Pizza",
						JOptionPane.INFORMATION_MESSAGE);
			else {
				for (TIngrediente ingrediente : ingredientesPorPizza) {
					ingredienteTableModel.addIngredient(ingrediente);
				}
			}
			break;
		case Evento.INGREDIENTE_JPA_MOSTRAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El ingrediente no existe", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.INGREDIENTE_JPA_LISTAR_PIZZA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "La pizza no existe", "ERROR Ingrediente",
					JOptionPane.ERROR_MESSAGE);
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
		
		JLabel titleLabel = new JLabel("INGREDIENTE", SwingConstants.CENTER);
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
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setLayout(new FlowLayout(FlowLayout.CENTER));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		//ALTA
	    JButton altaButton = ComponentsBuilder.createButton2("ALTA");
	    altaButton.addActionListener(new ActionListener() {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            try {
	                Controller.getInstance().action(Evento.GUI_ALTA_INGREDIENTE_JPA, null);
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
	                Controller.getInstance().action(Evento.GUI_BAJA_INGREDIENTE_JPA, null); 
	            } catch (Exception e1) {
	                JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
	                        "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    });
	    buttonsPanel.add(bajaButton);
	    
	    
		JButton modificarButton = ComponentsBuilder.createButton2("MODIFICAR");
		modificarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_MODIFICAR_INGREDIENTE_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		buttonsPanel.add(modificarButton);
		
		JButton vincularButton = ComponentsBuilder.createButton2("VINCULAR INGREDIENTE");
		vincularButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}

			}

		});
	

		buttonsPanel.add(vincularButton);

		JButton desvincularButton = ComponentsBuilder.createButton2("DESVINCULAR INGREDIENTE");
		desvincularButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(),
							"ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}

			}

		});

		buttonsPanel.add(desvincularButton);
		
		return buttonsPanel;
	}
	
	private JPanel buildTablePanel() {
		JPanel panel = new JPanel();
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		panel.setBackground(Colors.LIGHT_BLUE);
		
		JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
		buttonsPanel.setBackground(Colors.LIGHT_BLUE);
		
		JLabel listarLabel = new JLabel("LISTAR INGREDIENTES");
		JButton listarButton = new JButton("LISTAR");
		
		JPanel panelListarButton = new JPanel(new FlowLayout());
		panelListarButton.setBackground(Colors.LIGHT_BLUE);
		panelListarButton.add(listarLabel);
		panelListarButton.add(listarButton);
		
		listarButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_INGREDIENTES_JPA, null);
					dispose();
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado" + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				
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
					Controller.getInstance().action(Evento.MOSTRAR_INGREDIENTE_JPA, id);
					dispose();
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonsPanel.add(panelMostrarButton);
		
		JPanel panelMostrarPorPizzaButton = new JPanel(new FlowLayout());
		panelMostrarPorPizzaButton.setBackground(Colors.LIGHT_BLUE);
		
		JTextField mostrarPorPizzaTextField = new JTextField(4);
		JPanel textFieldPorPizzaPanelMostrar = ComponentsBuilder.createTextFieldPanel("MOSTRAR POR PIZZA:", mostrarPorPizzaTextField);
		textFieldPorPizzaPanelMostrar.setBackground(Colors.LIGHT_BLUE);
		JButton mostrarPorPizzaButton = new JButton("MOSTRAR");
		panelMostrarPorPizzaButton.add(textFieldPorPizzaPanelMostrar);
		panelMostrarPorPizzaButton.add(mostrarPorPizzaButton);
		
		mostrarPorPizzaButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (mostrarPorPizzaTextField.getText().equals(""))
						throw new Exception("Debes de introducir un id");
					
					int id = Integer.parseInt(mostrarPorPizzaTextField.getText());
					Controller.getInstance().action(Evento.LISTAR_INGREDIENTES_JPA_POR_PIZZA, id);
					dispose();
				} catch (NumberFormatException ex) {			            
		            JOptionPane.showMessageDialog(null, "El id debe ser un número entero", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				
			}
			
		});
		buttonsPanel.add(panelMostrarPorPizzaButton);
		
		
		panel.add(buttonsPanel);
		
		ingredienteTableModel = new IngredienteTableModel();
		panel.add(ComponentsBuilder.buildTable(ingredienteTableModel, new Dimension(800, 300)));
		
		return panel;
	}	
}
