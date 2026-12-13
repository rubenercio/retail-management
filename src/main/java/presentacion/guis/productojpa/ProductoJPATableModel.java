package presentacion.guis.productojpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.productoJPA.TBebida;
import negocio.productoJPA.TPizza;
import negocio.productoJPA.TProductoJPA;

public class ProductoJPATableModel  extends AbstractTableModel{

	private static final long serialVersionUID = 1L;
	
	private List<TProductoJPA> productos;
	public static final int COLUMNS = 10;

	public ProductoJPATableModel() {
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
			return "Activo";
		case 5:
			return "Nombre Bebida";
		case 6:
			return "Alcohol";
		case 7:
			return "Sabor";
		case 8:
			return "Masa";
		case 9:
			return "Tamanyo";
		default:
			return "";
		}
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		switch (columnIndex) {
		case 0:
			return productos.get(rowIndex).getId();
		case 1:
			return productos.get(rowIndex).getNombre();
		case 2:
			return productos.get(rowIndex).getPrecio();
		case 3:
			return productos.get(rowIndex).getStock();
		case 4:
			return productos.get(rowIndex).isActivo() ? "Si" : "No";
		case 5:
			return (productos.get(rowIndex) instanceof TBebida ?
					((TBebida) productos.get(rowIndex)).getNombreBebida() : "");
		case 6:
			if(productos.get(rowIndex) instanceof TBebida){
				if(((TBebida) productos.get(rowIndex)).isAlcohol()){
					return "Si";
				}
				else{
					return "No";
				}
			}
			else{
				return "";
			}
		case 7:
			return (productos.get(rowIndex) instanceof TBebida ?
					((TBebida) productos.get(rowIndex)).getSabor() : "");
		case 8:
			return (productos.get(rowIndex) instanceof TPizza ?
					((TPizza) productos.get(rowIndex)).getMasa() : "");
		case 9:
			return (productos.get(rowIndex) instanceof TPizza ?
					((TPizza) productos.get(rowIndex)).getTamano() : "");
		default:
			return "";
		}
	}
	
	
	public void addProducto(TProductoJPA producto){
		productos.add(producto);
		fireTableDataChanged();
	}
	

}
