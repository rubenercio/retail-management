package negocio.empleadoJPA;

import java.util.List;

public interface EmpleadoJPASA {
	
	int altaEmpleadoJPA(TEmpleadoJPA tEmpleadoJPA) throws Exception;
	int bajaEmpleadoJPA(int id) throws Exception;
	int modificarEmpleadoJPA(TEmpleadoJPA tEmpleadoJPA) throws Exception;
	TEmpleadoJPA mostrarEmpleadoJPA(int id) throws Exception;
	List<TEmpleadoJPA> listarEmpleadoJPA() throws Exception;
	List<TEmpleadoJPA> listarEmpleadosJPAPorTurno(int idTurno) throws Exception;
	double calcularNominaDelTurno(int idTurno, double tarifaHorasExtra) throws Exception;

}

