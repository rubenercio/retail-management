package presentacion.guis.pedidojpa;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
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

import negocio.pedido.TOADetallesPedidoJPA;
import presentacion.controller.Controller;
import presentacion.controller.Evento;
import presentacion.guis.IGUI;
import presentacion.guis.utils.ComponentsBuilder;

public class GUIDetallesPedido extends JFrame implements IGUI {
    private static final long serialVersionUID = 1L;
    private static final String title = "Detalles Pedido";

    private PedidoTableModel pedidoTableModel;
    private LineaPedidoProductoTableModel lineaPedidoProductoTableModel;

    public GUIDetallesPedido() {
        super(title);
    }

    private void initGUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle(title);

        // Establece layout principal
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Titulo
        mainPanel.add(ComponentsBuilder.createTitleLabel(title.toUpperCase()));

        // Espacio
        mainPanel.add(Box.createVerticalStrut(10));

        // Mensaje de ayuda
        JLabel helpLabel = new JLabel("Introduce el id del pedido sobre el que quieres conocer sus detalles");
        helpLabel.setFont(new Font("Arial", Font.BOLD, 16));
        helpLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(helpLabel);

        // Espacio
        mainPanel.add(Box.createVerticalStrut(5));

        JPanel idPanel = new JPanel(new FlowLayout());

        JTextField idField = new JTextField(10);
        idPanel.add(ComponentsBuilder.createTextFieldPanel("Id Pedido: ", idField));

        JButton verPedidoButton = new JButton("Ver");
        verPedidoButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    Controller.getInstance().action(Evento.DETALLES_PEDIDO, id); // Evento específico de pedido
                    dispose();
                } catch (NumberFormatException e1) {
                    JOptionPane.showMessageDialog(new Frame(), "El id del pedido debe ser un número entero", "Error",
                            JOptionPane.ERROR_MESSAGE);
                } catch (Exception e1) {
                    JOptionPane.showMessageDialog(new Frame(), e1.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        idPanel.add(verPedidoButton);

        mainPanel.add(idPanel);

        // Info message
        JLabel infoLabel = new JLabel("Datos del pedido");
        infoLabel.setFont(new Font("Arial", Font.BOLD, 16));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(infoLabel);

        // Tabla de pedido
        pedidoTableModel = new PedidoTableModel(); // Modelo para la tabla de pedido
        mainPanel.add(ComponentsBuilder.buildTable2(pedidoTableModel, new Dimension(800, 50)));

        // Espacio
        mainPanel.add(Box.createVerticalStrut(5));

        // Info message
        JLabel infoLabel2 = new JLabel("Productos asociados al pedido");
        infoLabel2.setFont(new Font("Arial", Font.BOLD, 16));
        infoLabel2.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(infoLabel2);

        // Tabla productos pedido
        lineaPedidoProductoTableModel = new LineaPedidoProductoTableModel(); // Modelo para productos del pedido
        mainPanel.add(ComponentsBuilder.buildTable2(lineaPedidoProductoTableModel, new Dimension(800, 400)));

        add(mainPanel);

        pack();
        setLocationRelativeTo(getParent());
        setVisible(true);
        setResizable(false);
    }

    @Override
    public void actualizar(int evento, Object datos) {
        switch (evento) {
            case Evento.GUI_DETALLES_PEDIDO:
                initGUI();
                break;
            case Evento.DETALLES_PEDIDO:
                initGUI();

                TOADetallesPedidoJPA detallesPedido = (TOADetallesPedidoJPA) datos;

                pedidoTableModel.addPedido(detallesPedido.getPedido()); // Agrega los datos del pedido
                lineaPedidoProductoTableModel.addProducts(detallesPedido.getLineaPedido()); // Agrega los productos
                break;
            default:
                JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
                        JOptionPane.ERROR_MESSAGE);
                break;
        }
    }
}
