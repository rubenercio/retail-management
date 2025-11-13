package presentacion.guis.turnojpa;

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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import negocio.clienteJPA.TClienteJPA;
import negocio.turno.TTurno;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarTurnoJPA extends JFrame implements IGUI{
	private static final String title = "Modificar Turno JPA";
	private static final long serialVersionUID = 1L;
	
	private boolean originalActiveValue; 
	
	private JTextField idField;
	private JTextField nombreField;
    private JCheckBox reactivarCheckBox;
    private JTextField dniField;
    private Integer id;
    
	public GUIModificarTurnoJPA() {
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
		
		JLabel helpLabel = new JLabel("Introduzca el ID del turno que deseas editar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		
		// Obtener datos marca Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS TURNO");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_TURNO_JPA, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS TURNO", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		mainPanel.add(obtenerDatosButton);
		obtenerDatosButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
		
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		nombreField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Tipo: ", nombreField));
		
		
        // Botón de reactivación, solo aparece si la marca está inactiva (controlado en actualizar)
        reactivarCheckBox = new JCheckBox("Reactivar Turno");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);
		
		// Aceptar Button
		JButton acceptButton = new JButton("ACEPTAR");
		
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
				//	int id = Integer.parseInt(idField.getText());
					String nombre = nombreField.getText();
					
					// El estado activo será true si ya estaba activo o si se presionó reactivar; en caso contrario, permanece false.
                    boolean activo = originalActiveValue || reactivarCheckBox.isSelected();
                    
					TTurno cliente = new TTurno(id, nombre, activo);
					
					Controller.getInstance().action(Evento.MODIFICAR_TURNO_JPA, cliente);
				}  catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS TURNO", JOptionPane.ERROR_MESSAGE);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(new Frame(),e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
				}
				dispose();
			}
		});
		mainPanel.add(acceptButton);
		acceptButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		obtenerDatosButton.setPreferredSize(new Dimension(150, 30));
		
		
		add(mainPanel);
		
		pack();
		setLocationRelativeTo(getParent());
		setVisible(true);
		setResizable(false);
	}
	
	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.GUI_MODIFICAR_TURNO_JPA:
			initGUI();
			break; // ME HE QUEDADO AQUI
		case Evento.MODIFICAR_OBTENER_TURNO_JPA:
			initGUI();
			TTurno turno = (TTurno) datos;
			// Estado de activación y visibilidad del checkbox de reactivación
			originalActiveValue = turno.isActivo();
			reactivarCheckBox.setVisible(!originalActiveValue);
			reactivarCheckBox.setSelected(false); // Asegurarse de que el checkbox esté desmarcado por defecto
			id = turno.getId();
			idField.setText(String.valueOf(id));
			nombreField.setText(turno.getTipo());
			break;
		case Evento.MODIFICAR_TURNO_JPA:
			JOptionPane.showMessageDialog(this, "El turno se ha modificado con éxito" , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
	}
}
