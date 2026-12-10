package presentacion.guis.cliente;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.cliente.TCliente;
import negocio.cliente.TClienteMayorista;
import negocio.cliente.TClienteParticular;

public class ClienteTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;

	private List<TCliente> clientes;
	public static final int COLUMNS = 6;
	
	public ClienteTableModel() {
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
			return "Email";
		case 2:
			return "Suscrito";
		case 3:
			return "Activo";
		case 4: 
			return "Nombre";
		case 5:
			return "Nombre empresa";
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
			return clientes.get(rowIndex).getEmail();
		case 2:
			return clientes.get(rowIndex).getSuscrito() ? "Si" : "No";
		case 3:
			return clientes.get(rowIndex).isActivo() ? "Si" : "No";
		case 4:
			if (clientes.get(rowIndex) instanceof TClienteParticular)
		    	return ((TClienteParticular) clientes.get(rowIndex)).getNombre();
		    return null;
		case 5: 
			if (clientes.get(rowIndex) instanceof TClienteMayorista)
				return ((TClienteMayorista) clientes.get(rowIndex)).getNombreEmpresa();
			return null;
		default:
				return null;
		}
	}
	
	public void addCliente(TCliente cliente) {
		clientes.add(cliente);
		fireTableDataChanged();
	}
	
}
