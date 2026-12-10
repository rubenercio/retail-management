package negocio.clienteJPA;

import java.io.Serializable;

public class TClienteJPA implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private int id;
	private String nombre;
	private String dni;
	private boolean activo;
	
	public TClienteJPA(int id, String nombre, String dni) {

		this.id = id;
		this.nombre = nombre;
		this.dni = dni;

	}

	public TClienteJPA(String nombre, String dni) {

		this.nombre = nombre;
		this.dni = dni;
		this.activo = true;

	}
	
	public TClienteJPA( String nombre, String dni, Boolean activo) {
		this.nombre = nombre;
		this.dni = dni;
		this.activo = activo;

	}

	public TClienteJPA(int id, String nombre, String dni, Boolean activo) {

		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
		this.activo = activo;

	}

	public TClienteJPA(int id) {
		this.id = id;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

}
