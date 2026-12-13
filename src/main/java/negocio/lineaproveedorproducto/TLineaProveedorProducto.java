package negocio.lineaproveedorproducto;

public class TLineaProveedorProducto {
	
	private int id;
	private int idProducto;
	private int idProveedor;
	
	
	public TLineaProveedorProducto(int id, int idProducto, int idProveedor) {
		this.id = id;
		this.idProducto = idProducto;
		this.idProveedor = idProveedor;
	}
	
	public TLineaProveedorProducto(int idProducto, int idProveedor) {
		this.idProducto = idProducto;
		this.idProveedor = idProveedor;
	}
	
	public int getId(){
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}
	
	public int getIdProducto() {
		return idProducto;
	}
	
	public void setIdProducto(int idProducto)  {
		this.idProducto = idProducto;
	}
	
	public int getIdProveedor() {
		return idProveedor;
	}
	
	public void setIdProveedor(int idProveedor) {
		this.idProveedor = idProveedor;
	}
}
