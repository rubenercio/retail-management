package negocio.cliente;

public class TClienteParticular extends TCliente{
	
	String nombre;
	
	public TClienteParticular(){
		
	}
	
	public TClienteParticular(String email, boolean suscrito, String nombre) {
		super(email, suscrito);
		this.nombre = nombre;
	}
	
	public TClienteParticular(int id, String email, boolean suscrito, boolean activo, String nombre) {
		super(id, email, suscrito, activo);
		this.nombre = nombre;
	}
	
	public TClienteParticular(int id, String email, boolean suscrito, String nombre) {
		super(id, email, suscrito);
		this.nombre = nombre;
	}
	
	public String getNombre(){
		return nombre;
	}
	
	public void setNombre(String nombre){
		this.nombre = nombre;
	}
}
