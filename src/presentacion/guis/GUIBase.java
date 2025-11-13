package presentacion.guis;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.utils.Colors;
import presentacion.guis.utils.ComponentsBuilder;

public abstract class GUIBase extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;
	
	private JPanel daoJpaButtonsPanel;
	private JPanel entityButtonsPanel;
	private JPanel centerContentPanel;
	
	public GUIBase() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setTitle("Tienda");
		
		setLayout(new BorderLayout());
		
		daoJpaButtonsPanel = buildDAOJPAButtonsPanel();
		entityButtonsPanel = buildEntityButtonsPanel();
		
		JPanel buttonsPanel = new JPanel();
		buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));
		buttonsPanel.add(daoJpaButtonsPanel);
		if (entityButtonsPanel != null)
			buttonsPanel.add(entityButtonsPanel);
		
		centerContentPanel = buildCenterContentPanel();
		
		
		add(buttonsPanel, BorderLayout.NORTH);
 		add(centerContentPanel, BorderLayout.CENTER);
		
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		setPreferredSize(screenSize);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		
		pack();
		setVisible(true);
	}
	
	private JPanel buildDAOJPAButtonsPanel() {
		JPanel DAOJPAButtonsPanel = new JPanel();
		DAOJPAButtonsPanel.setLayout(new FlowLayout());
		
		DAOJPAButtonsPanel.setBackground(Colors.DARK_BLUE);
		
		JButton daoButton = ComponentsBuilder.createButton("Tienda (DAO)");
		daoButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRINCIPAL_DAO, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();	
			}
		});
		DAOJPAButtonsPanel.add(daoButton);
		
		JButton jpaButton = ComponentsBuilder.createButton("Pizzeria (JPA)");
		jpaButton.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					Controller.getInstance().action(Evento.GUI_PRINCIPAL_JPA, null);
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, "Ha sucedido un error inesperado: " + e1.getMessage(), "ERROR INESPERADO", JOptionPane.ERROR_MESSAGE);
				}
				dispose();	
			}
		});
		DAOJPAButtonsPanel.add(jpaButton);
		
		return DAOJPAButtonsPanel;
	}

	@Override
	public abstract void actualizar(int evento, Object datos);
	
	protected abstract JPanel buildEntityButtonsPanel();
	
	protected abstract JPanel buildCenterContentPanel();
}
