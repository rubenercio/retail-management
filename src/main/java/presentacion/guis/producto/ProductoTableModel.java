package presentacion.guis.producto;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.producto.TProducto;

public class ProductoTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	public static final int COLUMNS = 6;
	private List<TProducto> productos;

	public ProductoTableModel() {
		productos = new ArrayList<>();
	}

	@Override
	public int getRowCount() {
		return productos.size();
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
			return "Nombre";
		case 2:
			return "Precio";
		case 3:
			return "Stock";
		case 4:
			return "id Marca";
		case 5:
			return "Activo";
		default:
			return "";
		}
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch (columnIndex) {
		case 0:
			return productos.get(rowIndex).getIdProducto();
		case 1:
			return productos.get(rowIndex).getNombre();
		case 2:
			return productos.get(rowIndex).getPrecio();
		case 3:
			return productos.get(rowIndex).getStock();
		case 4:
			return productos.get(rowIndex).getIdMarca();
		case 5:
			return productos.get(rowIndex).isActivo() ? "Si" : "No";
		default:
			return null;
		}
	}

	public void addProduct(TProducto p) {
		productos.add(p);
		fireTableDataChanged();
	}
	
	public void clearTable()  {
		productos.clear();
		fireTableDataChanged();
	}


}
