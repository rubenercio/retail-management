
package negocio.empleadoJPA;

import java.io.Serializable;

public class TEmpleadoTiempoParcialJPA extends TEmpleadoJPA implements Serializable{


	private int numHoras;
	
	public TEmpleadoTiempoParcialJPA(){
		
	}
	
	public TEmpleadoTiempoParcialJPA(String nombre, String dni, double salario, int numHoras, int idTurno) {
		super(nombre, dni, salario, idTurno);
		this.numHoras = numHoras;

		
	}
	
	public TEmpleadoTiempoParcialJPA(int id, String nombre, String dni, double salario, int numHoras){
		super(id, nombre, dni, salario );
		this.numHoras = numHoras ;
	}
	
	
	public TEmpleadoTiempoParcialJPA(int id, String nombre, String dni, double salario, int numHoras , boolean activo, int idTurno){
		super(id, nombre, dni, salario, activo, idTurno);
		this.numHoras = numHoras ;
	}
	public TEmpleadoTiempoParcialJPA(int id, String nombre, String dni, Double salario, Integer numHoras2, boolean activo,
			int idTurno) {
		// TODO Auto-generated constructor stub
		super(id, nombre, dni, salario, activo, idTurno);
		this.numHoras = numHoras2;
	}

	public TEmpleadoTiempoParcialJPA(int id, String nombre, String dni, Double salario, boolean activo, int idTurno,
			Integer numHoras2) {
		// TODO Auto-generated constructor stub
		super(id, nombre, dni,  salario, activo, idTurno);
		this.numHoras= numHoras2;
	}

	public int getNumHoras() {
		return numHoras;
	}

	public void setNumHoras(int numHoras) {
		this.numHoras = numHoras;
	}

}