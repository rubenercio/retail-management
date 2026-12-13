package negocio.empleadoJPA;

public class TEmpleadoJPA {
	protected int id;
	protected String nombre;
	protected String DNI;
	protected double salario;
	protected boolean activo;
	protected int idTurno;
	public TEmpleadoJPA() {
		
	}
	
	public TEmpleadoJPA(String nombre ,String DNI, double salario)
	{
		this.DNI = DNI;
		this.nombre = nombre;
		this.salario = salario;
	}
	
	public TEmpleadoJPA(int id, String nombre, String dni,  double salario)
	{
		this.id=id;		
		this.nombre = nombre;
		this.DNI = dni;
		this.salario = salario;
	}
	
	public TEmpleadoJPA(int id, String nombre, String DNI,double salario2, boolean activo, int idTurno) {
		this.id = id;
		this.DNI = DNI;
		this.nombre = nombre;
		this.salario = salario2;
		this.activo = activo;
		this.idTurno=idTurno;
	}

	public TEmpleadoJPA(String nombre,String dni, Double salario, Integer idTurno) {
		// TODO Auto-generated constructor stub
		this.DNI = dni;
		this.nombre = nombre;
		this.salario = salario;
		this.idTurno=idTurno;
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
	public int getIdTurno(){
		return idTurno;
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
	public void setIdTurno(int id){
		this.idTurno=id;
	}
}

