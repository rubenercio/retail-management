package presentacion.guis;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import presentacion.guis.utils.Colors;

public class GUIPrincipalDAO extends GUIBaseDAO implements IGUI {
	private static final long serialVersionUID = 1L;
	
	public GUIPrincipalDAO() {
		super();
	}
	
	@Override
	protected JPanel buildCenterContentPanel() {
		JPanel centerContentPanel = new JPanel();
		centerContentPanel.setLayout(new BoxLayout(centerContentPanel, BoxLayout.Y_AXIS));
		centerContentPanel.setBackground(Colors.LIGHT_BLUE);
		centerContentPanel.setBorder(new EmptyBorder(20, 0, 0, 0));
		
		JLabel titleLabel = new JLabel("TIENDA", SwingConstants.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 54));
		titleLabel.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(titleLabel, BorderLayout.CENTER);
		
		JLabel textLabel1 = new JLabel("Aplicación de gestión de tienda", SwingConstants.CENTER);
		textLabel1.setFont(new Font("Arial", Font.PLAIN, 32));
		textLabel1.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(textLabel1, BorderLayout.CENTER);
		
		JLabel textLabel2 = new JLabel("Pulse uno de los botones para empezar la gestión", SwingConstants.CENTER);
		textLabel2.setFont(new Font("Arial", Font.PLAIN, 24));
		textLabel2.setAlignmentX(CENTER_ALIGNMENT);
		centerContentPanel.add(textLabel2, BorderLayout.CENTER);
		return centerContentPanel;
	}

	@Override
	public void actualizar(int evento, Object datos) {
		// Empty
	}
}
