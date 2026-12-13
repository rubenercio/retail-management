package negocio.empleado;

public class TEmpleadoTiempoCompleto extends TEmpleado{

	Integer horasExtra;
	
	public TEmpleadoTiempoCompleto(String DNI, String nombre, Double salario, Integer horasExtra) {
		super(DNI, nombre, salario);
		this.horasExtra = horasExtra;
	}
	
	public TEmpleadoTiempoCompleto(String DNI, String nombre, Double salario, boolean activo, Integer horasExtra) {
		super(DNI, nombre, salario, activo);
		this.horasExtra = horasExtra;
	}
	
	public TEmpleadoTiempoCompleto(int id, String DNI, String nombre, Double salario, boolean activo, Integer horasExtra) {
		super(id, DNI, nombre, salario, activo);
		this.horasExtra = horasExtra;
	}
	
	public Integer getHorasExtra()
	{
		return this.horasExtra;
	}
	
	public void setHorasExtra(Integer horasExtra)
	{
		this.horasExtra = horasExtra;
	}
	
}
