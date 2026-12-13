package negocio.empleado;

public class TEmpleadoTiempoParcial extends TEmpleado{

	Integer numHoras;
	
	public TEmpleadoTiempoParcial(String DNI, String nombre, Double salario, Integer numHoras) {
		super(DNI, nombre, salario);
		this.numHoras = numHoras;
	}
	
	public TEmpleadoTiempoParcial(String DNI, String nombre, Double salario,boolean activo, Integer numHoras) {
		super(DNI, nombre, salario,activo);
		this.numHoras = numHoras;
	}
	
	public TEmpleadoTiempoParcial(int id, String DNI, String nombre, Double salario,boolean activo, Integer numHoras) {
		super(id, DNI, nombre, salario,activo);
		this.numHoras = numHoras;
	}
	public Integer getNumHoras()
	{
		return this.numHoras;
	}
	
	public void setNumHoras(Integer numHoras)
	{
		this.numHoras = numHoras;
	}
}
