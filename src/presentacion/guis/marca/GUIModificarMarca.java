package presentacion.guis.marca;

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
import javax.swing.JCheckBox;

import negocio.marca.TMarca;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIModificarMarca extends JFrame implements IGUI{
	private static final String title = "Modificar Marca";
	private static final long serialVersionUID = 1L;
	
	private boolean originalActiveValue; 
	
	private JTextField idField;
	private JTextField nombreField;
    private JCheckBox reactivarCheckBox;
    
	public GUIModificarMarca() {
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
		
		JLabel helpLabel = new JLabel("Introduzca el ID de la marca que deseas editar");
		helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
		helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		mainPanel.add(helpLabel);
				
		// Espacio
		mainPanel.add(Box.createVerticalStrut(10));
		
		idField = new JTextField(10);
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("ID: ", idField));
		
		
		// Obtener datos marca Button
		JButton obtenerDatosButton = new JButton("OBTENER DATOS MARCA");
		obtenerDatosButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					Controller.getInstance().action(Evento.MODIFICAR_OBTENER_MARCA, id);
					dispose();
				} catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS MARCA", JOptionPane.ERROR_MESSAGE);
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
		mainPanel.add(ComponentsBuilder.createTextFieldPanel("Nombre: ", nombreField));
        
        // Botón de reactivación, solo aparece si la marca está inactiva (controlado en actualizar)
        reactivarCheckBox = new JCheckBox("Reactivar Marca");
        reactivarCheckBox.setAlignmentX(Component.CENTER_ALIGNMENT);
        reactivarCheckBox.setVisible(false);
        mainPanel.add(reactivarCheckBox);
		
		// Aceptar Button
		JButton acceptButton = new JButton("ACEPTAR");
		
		acceptButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					int id = Integer.parseInt(idField.getText());
					String nombre = nombreField.getText();
					
					// El estado activo será true si ya estaba activo o si se presionó reactivar; en caso contrario, permanece false.
                    boolean activo = originalActiveValue || reactivarCheckBox.isSelected();
                    
					TMarca marca = new TMarca(id, nombre, activo);
					
					Controller.getInstance().action(Evento.MODIFICAR_MARCA, marca);
				}  catch (NumberFormatException e1) {
					JOptionPane.showMessageDialog(null, "El id tiene que ser un número entero", 
							"ERROR OBTENER DATOS MARCA", JOptionPane.ERROR_MESSAGE);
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
		case Evento.GUI_MODIFICAR_MARCA:
			initGUI();
			break;
		case Evento.MODIFICAR_OBTENER_MARCA:
			initGUI();
			TMarca marca = (TMarca) datos;
			// Estado de activación y visibilidad del checkbox de reactivación
			originalActiveValue = marca.isActivo();
			reactivarCheckBox.setVisible(!originalActiveValue);
			reactivarCheckBox.setSelected(false); // Asegurarse de que el checkbox esté desmarcado por defecto
						
			idField.setText(Integer.toString(marca.getId()));
			nombreField.setText(marca.getNombre());
			break;
		case Evento.MODIFICAR_MARCA:
			JOptionPane.showMessageDialog(this, "La marca se ha modificado con éxito" , title,
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.MARCA_FORMATO_NOMBRE_ERRONEO:
			JOptionPane.showMessageDialog(this, "El nombre debe ser una cadena de texto no vacia", title,
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.MARCA_MODIFICAR_NO_ACTIVO:
			JOptionPane.showMessageDialog(this,"No se puede modificar una marca a inactiva", "ERROR Modifcar Marca", 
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
