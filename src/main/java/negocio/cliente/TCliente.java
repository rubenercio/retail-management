package negocio.cliente;
public class TCliente {
	private int id;
	private boolean activo , suscrito;
	private String email;
	
	public TCliente() {
		
	}
	
	public TCliente(int id){
		this.id = id;
	}
	
	public TCliente(String email, boolean suscrito){
		this.email = email;
		this.suscrito = suscrito;
	}
	
	public TCliente(int id, String email, boolean suscrito){
		this.id = id;
		this.email = email;
		this.suscrito = suscrito;
	}
	
	public TCliente(int id, String email, boolean suscrito, boolean activo){
		this.id = id;
		this.email = email;
		this.suscrito = suscrito;
		this.activo = activo;
	}
	
	public int getId(){
		return id;
	}
	
	public void setID(int id){
    	this.id = id;
    }
	
	public String getEmail(){
		return email;
	}
	
	public void setEmail(String email){
		this.email = email;
	}
	
	public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public boolean getSuscrito() {
        return suscrito;
    }

    public void setSuscrito(boolean suscrito) {
        this.suscrito = suscrito;
    }
}
