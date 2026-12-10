package negocio.productoJPA;

public class TBebida extends TProductoJPA{

	private boolean alcohol;	// Si la bebida tiene alcohol o no
	private String sabor;
	private String nombreBebida;
	
	public TBebida(){
		super();
	}
	
	public TBebida(int id){
		super(id);
	}
	
	public TBebida(boolean alcohol, String sabor, String nombreBebida){
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}
	
	public TBebida(int id, boolean alcohol, String sabor, String nombreBebida){
		super(id);
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}
	
	public TBebida(String nombre, double precio, int stock, boolean alcohol, String sabor, String nombreBebida){
		super(nombre, precio, stock);
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}
	
	public TBebida(int id, String nombre, double precio, int stock, boolean alcohol, String sabor, String nombreBebida){
		super(id, nombre, precio, stock);
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}
	
	public TBebida(int id, String nombre, double precio, int stock, boolean activo, boolean alcohol, String sabor, String nombreBebida){
		super(id, nombre, precio, stock, activo);
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}

	public boolean isAlcohol() {
		return alcohol;
	}

	public void setAlcohol(boolean alcohol) {
		this.alcohol = alcohol;
	}

	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	public String getNombreBebida() {
		return nombreBebida;
	}

	public void setNombreBebida(String nombreBebida) {
		this.nombreBebida = nombreBebida;
	}
	
}
