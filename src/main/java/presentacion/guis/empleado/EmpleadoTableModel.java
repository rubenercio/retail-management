package presentacion.guis.empleado;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.empleado.TEmpleado;
import negocio.empleado.TEmpleadoTiempoCompleto;
import negocio.empleado.TEmpleadoTiempoParcial;

public class EmpleadoTableModel extends AbstractTableModel{
	
	private static final long serialVersionUID = 1L;

	private List<TEmpleado> empleados;
	public static final int COLUMNS = 7;
	
	public EmpleadoTableModel(){
		empleados = new ArrayList<>();
	}
	
	@Override
	public int getRowCount() {
		// TODO Auto-generated method stub
		return empleados.size();
	}

	@Override
	public int getColumnCount() {
		// TODO Auto-generated method stub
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
			return "Salario";
		case 4:
			return "Activo";
		case 5:
			return "Horas Extra";
		case 6:
			return "Num Horas";
		default:
			return "";
		}
	}

	@Override
	public Object getValueAt(int rowIndex, int columnIndex) {
	    switch(columnIndex) {
	        case 0:
	            return empleados.get(rowIndex).getId();
	        case 1:
	            return empleados.get(rowIndex).getDNI();
	        case 2:
	            return empleados.get(rowIndex).getNombre();
	        case 3:
	            return empleados.get(rowIndex).getSalario();
	        case 4:
	            return empleados.get(rowIndex).isActivo() ? "Si" : "No";
	        case 5:
	        	return (empleados.get(rowIndex) instanceof TEmpleadoTiempoCompleto ? 
	        			((TEmpleadoTiempoCompleto) empleados.get(rowIndex)).getHorasExtra() : "");
	        case 6:
	        	return (empleados.get(rowIndex) instanceof TEmpleadoTiempoParcial ? 
	        			((TEmpleadoTiempoParcial) empleados.get(rowIndex)).getNumHoras() : "");
	        default:
	            return null;
	    }
	}


	
	public void addEmpleado(TEmpleado empleado){
		//if( empleado == null) return;
		empleados.add(empleado);
		fireTableDataChanged();
	}

}
