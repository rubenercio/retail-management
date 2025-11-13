
package negocio.empleadoJPA;

import java.io.Serializable;

import javax.persistence.Entity;

@Entity
public class ONEmpleadoTiempoParcial extends ONEmpleado implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	

	protected int numHoras;
	
	public ONEmpleadoTiempoParcial(){
		
	}

	public ONEmpleadoTiempoParcial(TEmpleadoTiempoParcialJPA empleadoTiempoParcial){
		super(empleadoTiempoParcial.getId(), empleadoTiempoParcial.getNombre(),empleadoTiempoParcial.getDNI() , empleadoTiempoParcial.getSalario(), empleadoTiempoParcial.isActivo() , empleadoTiempoParcial.getIdTurno());
		this.numHoras = empleadoTiempoParcial.getNumHoras();
	}
	
	public ONEmpleadoTiempoParcial(String nombre, String dni, double salario, int numHoras, int idTurno){
	//	super(dni, nombre, salario , idTurno);
		this.numHoras = numHoras;
	}
	
	public ONEmpleadoTiempoParcial(int id, String nombre, String dni, double salario, int numHoras){
		//super(id, nombre, dni  salario );
		this.numHoras = numHoras ;
	}
	
	public ONEmpleadoTiempoParcial(int id, String nombre, String dni, double salario, int numHoras, boolean activo){
		//super(id, nombre, dni, salario, activo);
		this.numHoras = numHoras ;

	}

	public int getNumHoras() {
		return this.numHoras;
	}


	public void setNumHoras(int numHoras) {
		this.numHoras = numHoras;
	}
	
	public double calcularNomina(double tarifaHorasExtra){
		return salario;
	}
}
