package presentacion.guis.pedidojpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.pedido.TPedido;

public class PedidoTableModel extends AbstractTableModel {
private static final long serialVersionUID = 1L;
	
	private List<TPedido> pedidos;
	public static final int COLUMS = 5;
	
	public PedidoTableModel() {
		pedidos = new ArrayList<>();
	}

	@Override
	public int getRowCount() {
		return pedidos.size();
	}

	@Override
	public int getColumnCount() {
		return COLUMS;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch(columnIndex) {
		case 0:
			return pedidos.get(rowIndex).getId();
		case 1:
			return pedidos.get(rowIndex).getFecha();
		case 2:
			return pedidos.get(rowIndex).getPrecioTotal();
		case 3:
			return pedidos.get(rowIndex).getIdEmpleado();
		case 4:
			return pedidos.get(rowIndex).getIdCliente();
		default:
			return null;
		}

	}
	
	@Override
	public String getColumnName(int column) {
		switch (column) {
		case 0:
			return "ID";
		case 1:
			return "Fecha";
		case 2:
			return "Precio Total";
		case 3:
			return "Id Empleado";
		case 4:
			return "Id Cliente";
		default:
			return "";
		}
	}
	
	public void addPedido(TPedido pedido) {
		pedidos.add(pedido);
		fireTableDataChanged();
	}
}
