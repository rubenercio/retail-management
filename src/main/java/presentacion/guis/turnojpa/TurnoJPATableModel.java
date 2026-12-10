package presentacion.guis.turnojpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;


import negocio.turno.TTurno;

public class TurnoJPATableModel extends AbstractTableModel{
private static final long serialVersionUID = 1L;
	
	private List<TTurno> turnos;
	public static final int COLUMS = 3;
	
	public TurnoJPATableModel(){
		turnos = new ArrayList<>();
	}
	@Override
	public int getRowCount() {
		// TODO Auto-generated method stub
		return turnos.size();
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
		case 0: return turnos.get(rowIndex).getId();
		case 1: return turnos.get(rowIndex).getTipo();
		case 2: return turnos.get(rowIndex).isActivo();
		default: return null;
		}
	}
	
	@Override
	public String getColumnName(int column) {
		switch (column) {
		case 0:
			return "ID";
		case 1:
			return "Tipo";
		case 2:
			return "Activo";
		default:
			return "";
		}
	}
	
	public void addTurno(TTurno turno){
		turnos.add(turno);
		fireTableDataChanged();
	}
}
