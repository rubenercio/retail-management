package negocio.proveedor;

public class TProveedor {
	
	private int id;
	private String nif;
	private String nombre;
	private String contacto;
	private boolean activo;
	
	public TProveedor(String nombre) {
		this.nombre = nombre;
	}
	
	public TProveedor(String nombre, String nif, String contacto) {
		this.nombre = nombre;
		this.nif = nif;
		this.contacto = contacto;
		activo = true;
	}
	
	public TProveedor(int id, String nombre){
		this.id = id;
		this.nombre = nombre;
	}
	
	public TProveedor(int id, String nif, String nombre, String contacto, boolean activo) {
		this.id = id;
		this.nif = nif;
		this.nombre = nombre;
		this.contacto = contacto;
		this.activo = activo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getContacto() {
		return contacto;
	}

	public void setContacto(String contacto) {
		this.contacto = contacto;
	}
	
	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}
 
}
