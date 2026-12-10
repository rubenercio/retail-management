package presentacion.guis.proveedor;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.proveedor.TProveedor;

public class ProveedorTableModel extends AbstractTableModel{

	private static final long serialVersionUID = 1L;
	
	private List<TProveedor> proveedores;
	public static final int COLUMS = 5;
	
	public ProveedorTableModel(){
		proveedores = new ArrayList<>();
	}
	@Override
	public int getRowCount() {
		// TODO Auto-generated method stub
		return proveedores.size();
	}

	@Override
	public int getColumnCount() {
		// TODO Auto-generated method stub
		return COLUMS;
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
		// TODO Auto-generated method stub
		switch(columnIndex){
		case 0: return proveedores.get(rowIndex).getId();
		case 1: return proveedores.get(rowIndex).getNif();
		case 2: return proveedores.get(rowIndex).getNombre();
		case 3: return proveedores.get(rowIndex).getContacto();
		case 4: return (proveedores.get(rowIndex).isActivo() ? "Si" : "No");
		default: return null;
		}
	}
	
	@Override
	public String getColumnName(int column) {
		switch (column) {
		case 0:
			return "ID";
		case 1:
			return "NIF";
		case 2:
			return "Nombre";
		case 3:
			return "Contacto";
		case 4:
			return "Activo";
		default:
			return "";
		}
	}
	
	public void addProveedor(TProveedor proveedor){
		proveedores.add(proveedor);
		fireTableDataChanged();
	}

}
