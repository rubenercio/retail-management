package presentacion.guis.turnojpa;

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

import negocio.turno.TTurno;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.GUIBaseJPA;
import presentacion.guis.IGUI;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public class GUITurnoJPA extends GUIBaseJPA implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private TurnoJPATableModel turnoTableModel;

	public GUITurnoJPA() {
		super();
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_TURNO_JPA:
			break;
		case Evento.MOSTRAR_TURNO_JPA:
			turnoTableModel.addTurno((TTurno) datos);
			break;
		case Evento.LISTAR_TURNO_JPA:
			List<TTurno> turnos = (List<TTurno>) datos;
			
			if(turnos.isEmpty()){
				JOptionPane.showMessageDialog(new Frame(), "No hay turnos", "Listar Turnos",
						JOptionPane.INFORMATION_MESSAGE);
			}
			for(TTurno turno: turnos){
				turnoTableModel.addTurno(turno);
			}
			break;
		case Evento.TURNO_JPA_MOSTRAR_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El turno no existe", "ERROR Turno",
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
		
		JLabel titleLabel = new JLabel("TURNO", SwingConstants.CENTER);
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
		
		JButton altaButton = ComponentsBuilder.createButton2("ALTA");
		altaButton.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_ALTA_TURNO_JPA, null);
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
					Controller.getInstance().action(Evento.GUI_BAJA_TURNO_JPA, null);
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
					Controller.getInstance().action(Evento.GUI_MODIFICAR_TURNO_JPA, null);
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
		
		JLabel listarLabel = new JLabel("LISTAR TURNOS");
		JButton listarButton = new JButton("LISTAR");
		
		JPanel panelListarButton = new JPanel(new FlowLayout());
		panelListarButton.setBackground(Colors.LIGHT_BLUE);
		panelListarButton.add(listarLabel);
		panelListarButton.add(listarButton);
		
		listarButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.LISTAR_TURNO_JPA, null);
					dispose();
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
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
					Controller.getInstance().action(Evento.MOSTRAR_TURNO_JPA, id);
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
		
		turnoTableModel = new TurnoJPATableModel();
		panel.add(ComponentsBuilder.buildTable(turnoTableModel, new Dimension(800, 300)));
		return panel;
	}	
}