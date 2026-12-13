package negocio.ingrediente;

public class TIngrediente {
	private int id;
	private String nombre;
	private boolean activo;
	
	public TIngrediente(int id) {
		this.id = id;
	}
	
	public TIngrediente(String nombre) {
		this.nombre = nombre;
	}
	
	public TIngrediente(int id, String nombre) {
		this.id = id;
		this.nombre = nombre;
	}

	public TIngrediente(int id, String nombre, Boolean activo) {
		this.id = id;
		this.nombre = nombre;
		this.activo = activo;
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
	
	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}
}
