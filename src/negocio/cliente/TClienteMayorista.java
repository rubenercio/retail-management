package negocio.cliente;

public class TClienteMayorista extends TCliente{
	
	String nombreEmpresa;
	
	public TClienteMayorista(){
		
	}
	
	public TClienteMayorista(String email, boolean suscrito, String nombreEmpresa) {
		super(email, suscrito);
		this.nombreEmpresa = nombreEmpresa;
	}
	
	public TClienteMayorista(int id, String email, boolean suscrito, boolean activo, String nombreEmpresa) {
		super(id, email, suscrito, activo);
		this.nombreEmpresa = nombreEmpresa;
	}
	
	public TClienteMayorista(int id, String email, boolean suscrito, String nombreEmpresa) {
		super(id, email, suscrito);
		this.nombreEmpresa = nombreEmpresa;
	}

	public String getNombreEmpresa(){
		return nombreEmpresa;
	}
	
	public void setNombreEmpresa(String nombre){
		this.nombreEmpresa = nombre;
	}
}
