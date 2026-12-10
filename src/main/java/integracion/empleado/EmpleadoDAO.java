package integracion.empleado;

import java.util.List;

import negocio.empleado.TEmpleado;

public interface EmpleadoDAO {

	public int altaEmpleado(TEmpleado empleado);
	public TEmpleado mostrarEmpleadoPorDNI(String DNI);
	public TEmpleado mostrarEmpleadoPorId(int idEmpleado);
	public int bajaEmpleado(int idEmpleado);
	public int modificarEmpleado(TEmpleado empleado);
	public List<TEmpleado> listarEmpleados();


}
