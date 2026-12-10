package presentacion.guis.marca;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.marca.TMarca;

public class MarcaTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	
	private List<TMarca> marcas;
	public static final int COLUMS = 3;
	
	public MarcaTableModel() {
		marcas = new ArrayList<>();
	}

	@Override
	public int getRowCount() {
		return marcas.size();
	}

	@Override
	public int getColumnCount() {
		return COLUMS;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch(columnIndex) {
		case 0:
			return marcas.get(rowIndex).getId();
		case 1:
			return marcas.get(rowIndex).getNombre();
		case 2:
			return marcas.get(rowIndex).isActivo() ? "Si" : "No"; 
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
			return "Nombre";
		case 2:
			return "Activo";
		default:
			return "";
		}
	}
	
	public void addMarca(TMarca marca) {
		marcas.add(marca);
		fireTableDataChanged();
	}
	
}
