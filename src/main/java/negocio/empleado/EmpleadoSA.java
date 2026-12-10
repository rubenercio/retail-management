package negocio.empleado;

import java.util.List;

public interface EmpleadoSA {
	public int altaEmpleado(TEmpleado tEmpleado) throws Exception;
	public int bajaEmpleado(int idEmpleado) throws Exception;
	public int modificarEmpleado(TEmpleado tEmpleado) throws Exception;
	public TEmpleado mostrarEmpleado(int idEmpleado) throws Exception;
	public List<TEmpleado> listarEmpleado() throws Exception;
	public TEmpleado empleadoConMasVentas() throws Exception;

}
