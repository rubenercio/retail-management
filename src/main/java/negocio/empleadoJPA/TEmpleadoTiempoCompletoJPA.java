package negocio.empleadoJPA;

import java.io.Serializable;

public class TEmpleadoTiempoCompletoJPA extends TEmpleadoJPA implements Serializable{


	private int horasExtra;
	
	public TEmpleadoTiempoCompletoJPA(){
		
	}
	
	public TEmpleadoTiempoCompletoJPA(String nombre, String dni, double salario, int horasExtra) {
		super(nombre, dni, salario);
		this.horasExtra = horasExtra;

		
	}
	
	public TEmpleadoTiempoCompletoJPA(int id, String nombre, String dni, double salario, int horasExtra){
		super(id, nombre, dni, salario );
		this.horasExtra = horasExtra ;
	}
	
	
	public TEmpleadoTiempoCompletoJPA(int id, String nombre, String dni, double salario, int horasExtra , boolean activo, int idTurno){
		super(id, nombre, dni, salario, activo, idTurno);
		this.horasExtra = horasExtra ;
	}

	public TEmpleadoTiempoCompletoJPA( String nombre,String dni, Double salario, Integer horasE, Integer idTurno) {
		super( nombre, dni, salario, idTurno);
		this.horasExtra = horasE ;
	}

	public int getHorasExtra() {
		return horasExtra;
	}

	public void setNumHoras(int horasExtra) {
		this.horasExtra = horasExtra;
	}

	public int getNumHoras() {
		
		return this.horasExtra;
	}



}