package negocio.empleadoJPA;



import java.io.Serializable;

import javax.persistence.Entity;

@Entity
public class ONEmpleadoTiempoCompleto extends ONEmpleado implements Serializable {
	
	
	private static final long serialVersionUID = 1L;
	

	protected int horasExtra;
	
	public ONEmpleadoTiempoCompleto(){	}

	public ONEmpleadoTiempoCompleto(TEmpleadoTiempoCompletoJPA empleado){
		super(empleado.getId(), empleado.getNombre(), empleado.getDNI(), empleado.getSalario(), empleado.isActivo(), empleado.getIdTurno());
		this.horasExtra = empleado.getHorasExtra();
	}
	
	public ONEmpleadoTiempoCompleto(String nombre, String dni, double salario, int horasExtra){
		//super(nombre, dni);
		this.horasExtra = horasExtra;
	}
	
	public ONEmpleadoTiempoCompleto(int id, String nombre, String dni, double salario, int horasExtra){
		//super(id, nombre, dni  salario );
		this.horasExtra = horasExtra ;
	}
	
	public ONEmpleadoTiempoCompleto(int id, String nombre, String dni, double salario, int horasExtra, boolean activo){
		//super(id, nombre, dni, salario, activo);
		this.horasExtra = horasExtra ;

	}

	public int getNumHoras() {
		return this.horasExtra;
	}

	public void setNumHoras(int horasExtra) {
		this.horasExtra = horasExtra;
	}
	
	public double calcularNomina(double tarifaHorasExtra){
		return salario + (tarifaHorasExtra * horasExtra);
	}
}