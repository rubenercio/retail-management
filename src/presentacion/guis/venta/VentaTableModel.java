package presentacion.guis.venta;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.venta.TVenta;

public class VentaTableModel extends AbstractTableModel {
private static final long serialVersionUID = 1L;
	
	private List<TVenta> ventas;
	public static final int COLUMS = 5;
	
	public VentaTableModel() {
		ventas = new ArrayList<>();
	}

	@Override
	public int getRowCount() {
		return ventas.size();
	}

	@Override
	public int getColumnCount() {
		return COLUMS;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch(columnIndex) {
		case 0:
			return ventas.get(rowIndex).getId();
		case 1:
			return ventas.get(rowIndex).getFecha();
		case 2:
			return ventas.get(rowIndex).getPrecioTotal();
		case 3:
			return ventas.get(rowIndex).getIdEmpleado();
		case 4:
			return ventas.get(rowIndex).getIdCliente();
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
	
	public void addVenta(TVenta venta) {
		ventas.add(venta);
		fireTableDataChanged();
	}
}
