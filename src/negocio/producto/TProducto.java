package negocio.producto;

public class TProducto {
	private int idProducto;
	private int idMarca;
	private int stock;
	private double precio;
	private boolean activo;
	private String nombre;
	

	public TProducto(int idProducto, String nombre, double precio, int stock, int idMarca) {
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		this.idMarca = idMarca;
	}
	
	public TProducto(int idProducto, String nombre, double precio, int stock, int idMarca, boolean activo) {
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		this.idMarca = idMarca;
		this.activo = activo;
	}
	
	public TProducto(int idProducto, String nombre, int stock, double precio, int idMarca, boolean activo) {
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		this.idMarca = idMarca;
		this.activo = activo;
	}

	public TProducto(String nombre, double precio, int stock, int idMarca) {
		this.nombre = nombre;
		this.precio = precio;
		this.stock = stock;
		this.idMarca = idMarca;
	}
	
	public TProducto(int id, String nombre) {
		this.idProducto = id;
		this.nombre = nombre;
	}

	public TProducto(double precio) {
		this.precio = precio;
	}

	public TProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public TProducto() {
	}

	public TProducto(int idProducto, int stock) {
		this.idProducto = idProducto;
		this.stock = stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public int getStock() {
		return stock;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean activo) {
		this.activo = activo;
	}

	public int getIdMarca() {
		return idMarca;
	}

	public void setIdMarca(int idMarca) {
		this.idMarca = idMarca;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
}

