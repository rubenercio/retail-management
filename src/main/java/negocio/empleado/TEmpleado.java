package negocio.empleado;

public class TEmpleado {

	protected int id;
	protected String nombre;
	protected String DNI;
	protected double salario;
	protected boolean activo;
	
	public TEmpleado(String DNI, String nombre , double salario)
	{
		this.DNI = DNI;
		this.nombre = nombre;
		this.salario = salario;
	}
	
	public TEmpleado(String DNI, String nombre , double salario, boolean activo)
	{
		this.DNI = DNI;
		this.nombre = nombre;
		this.salario = salario;
		this.activo = activo;
	}
	
	public TEmpleado(int id, String DNI, String nombre,double salario2, boolean activo) {
		this.id = id;
		this.DNI = DNI;
		this.nombre = nombre;
		this.salario = salario2;
		this.activo = activo;
	}

	public int getId()
	{
		return this.id;
	}
	public String getDNI()
	{
		return this.DNI;
	}
	public String getNombre()
	{
		return this.nombre;
	}
	public double getSalario()
	{
		return this.salario;
	}
	public boolean isActivo()
	{
		return this.activo;
	}
	
	public void setID(int id)
	{
		this.id = id;
	}
	public void setDNI(String DNI)
	{
		this.DNI = DNI;
	}
	public void setNombre(String nombre)
	{
		this.nombre = nombre;
	}
	public void setSalario(Double salario)
	{
		this.salario = salario;
	}
	public void setActivo(boolean activo)
	{
		this.activo = activo;
	}
	
}
