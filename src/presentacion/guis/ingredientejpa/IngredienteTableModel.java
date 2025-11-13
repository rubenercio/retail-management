package presentacion.guis.ingredientejpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.ingrediente.TIngrediente;

public class IngredienteTableModel extends AbstractTableModel{

	private static final long serialVersionUID = 1L;
	public static final int COLUMNS = 3;
	private List<TIngrediente> ingredientes;

	public IngredienteTableModel() {
		ingredientes = new ArrayList<>();
	}
	@Override
	public int getRowCount() {
		return ingredientes.size();
	}

	@Override
	public int getColumnCount() {
		// TODO Auto-generated method stub
		return COLUMNS ;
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

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch (columnIndex) {
		case 0:
			return ingredientes.get(rowIndex).getId();
		case 1:
			return ingredientes.get(rowIndex).getNombre();
		case 2:
			return ingredientes.get(rowIndex).isActivo() ? "Si" : "No";
		default:
			return null;
		}
	}
	
	public void addIngredient(TIngrediente i) {
		ingredientes.add(i);
		fireTableDataChanged();
	}
	
	public void clearTable()  {
		ingredientes.clear();
		fireTableDataChanged();
	}

}
