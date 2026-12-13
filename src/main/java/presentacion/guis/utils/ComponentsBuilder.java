package presentacion.guis.utils;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.AbstractTableModel;

public class ComponentsBuilder {
	public static JButton createButton(String text) {
		JButton button = new JButton(text);
		button.setBackground(Colors.LIGHT_BLUE);
		button.setPreferredSize(new Dimension(200, 40));
		button.setFont(new Font("Arial", Font.BOLD, 14));
		return button;
	}
	
	public static JButton createButton2(String text) {
		JButton button = new JButton(text);
		button.setBackground(Colors.DARK_BLUE);
		button.setPreferredSize(new Dimension(250, 40));
		button.setFont(new Font("Arial", Font.BOLD, 14));
		button.setForeground(Color.WHITE);
		return button;
	}
	
	public static JButton createButton3(String text) {
		JButton button = new JButton(text);
		button.setBackground(Colors.DARK_BLUE);
		button.setPreferredSize(new Dimension(200, 40));
		button.setFont(new Font("Arial", Font.BOLD, 14));
		button.setForeground(Color.WHITE);
		return button;
	}
	
	public static JLabel createTitleLabel(String title) {
		JLabel titleLabel = new JLabel(title);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
		titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		return titleLabel;
	}
	
	public static JPanel createTextFieldPanel(String text, JTextField textField) {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JLabel label = new JLabel(text);
		panel.add(label);
		panel.add(textField);
		
		return panel;
	}
	
	public static JPanel createComboBoxPanel(String text, JComboBox<?> comboBox) {
		JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		JLabel label = new JLabel(text);
		panel.add(label);
		panel.add(comboBox);
		
		return panel;
	}
	
	public static JPanel buildTable(AbstractTableModel tableModel, Dimension size) {
		JPanel panel = new JPanel();
		JTable table = new JTable(tableModel);
		
		JScrollPane scrollPane = new JScrollPane(table);
		SwingUtils.changeComponentSize(scrollPane, size);
		
		panel.setBackground(Colors.LIGHT_BLUE);
		panel.add(scrollPane);
		
		return panel;
	}
	public static JPanel buildTable2(AbstractTableModel tableModel, Dimension size) {
		JPanel panel = new JPanel();
		JTable table = new JTable(tableModel);
		
		JScrollPane scrollPane = new JScrollPane(table);
		SwingUtils.changeComponentSize(scrollPane, size);
		
		panel.add(scrollPane);
		
		return panel;
	}
}
