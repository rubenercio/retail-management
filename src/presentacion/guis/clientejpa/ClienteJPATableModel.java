package presentacion.guis.clientejpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.clienteJPA.TClienteJPA;

public class ClienteJPATableModel extends AbstractTableModel{
	private static final long serialVersionUID = 1L;

	private List<TClienteJPA> clientes;
	public static final int COLUMNS = 4;
	
	public ClienteJPATableModel() {
		clientes = new ArrayList<>();
	}
	
	@Override
	public int getRowCount() {
		return clientes.size();
	}

	@Override
	public int getColumnCount() {
		return COLUMNS;
	}

	@Override
	public String getColumnName(int column) {
		switch (column) {
		case 0:
			return "ID";
		case 1:
			return "DNI";
		case 2:
			return "Nombre";
		case 3:
			return "Activo";
		default:
			return "";
		}
	}
	
	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch(columnIndex) {
		case 0:
			return clientes.get(rowIndex).getId();
		case 1:
			return clientes.get(rowIndex).getDni();
		case 2:
			return clientes.get(rowIndex).getNombre();
		case 3:
			return clientes.get(rowIndex).isActivo() ? "Si" : "No";
		default:
				return null;
		}
	}
	
	public void addCliente(TClienteJPA cliente) {
		clientes.add(cliente);
		fireTableDataChanged();
	}
}
