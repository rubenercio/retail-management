package negocio.productoJPA;



public class TProductoJPA {
	

	protected int id;

	protected String nombre;
	
	protected double precio;
	
	protected int stock;

	protected boolean activo;
	
	protected int version;

	
	public TProductoJPA() {
		
	}
	
	public TProductoJPA(int id) {
		this.id = id;
	}

	public TProductoJPA(String nombre, double precio, int stock) {
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}
	public TProductoJPA(int id, String nombre, double precio, int stock) {
		this.id = id;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
	}

	public TProductoJPA(int id, String nombre, double precio, int stock, boolean activo) {
		this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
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
		this.nombre= nombre;
	}

	public double getPrecio() {
		return this.precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getStock() {
		return this.stock;
	}

	public void setStock(int stock) {
		this.stock= stock;
	}
	
	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	public long getVersion() {
		return version;
	}

	public void setVersion(int version) {
		this.version = version;
	}
}
