package negocio.venta;

public class TLineaVentaProducto {
	protected int idVenta, idProducto, cantidad;
	protected double precioUnitario;
	
	public TLineaVentaProducto(int idVenta, int idProducto)
	{
		this.idVenta = idVenta;
		this.idProducto = idProducto;
	}
	
	public TLineaVentaProducto(int idVenta, int idProducto, int cantidad)
	{
		this.idVenta = idVenta;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
	}
	
	public TLineaVentaProducto(int idProducto, int idVenta, int cantidad, double precioUnitario) {
		this.idProducto = idProducto;
		this.idVenta = idVenta;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
	}
	
	public int getIdVenta()
	{
		return this.idVenta;
	}
	public int getIdProducto()
	{
		return this.idProducto;
	}
	public int getCantidad()
	{
		return this.cantidad;
	}
	public double getPrecioUnitario()
	{
		return this.precioUnitario;
	}
	
	public void setIdVenta(int idVenta)
	{
		this.idVenta = idVenta;
	}
	public void setIdProducto(int idProducto)
	{
		this.idProducto = idProducto;
	}
	public void setPrecioUnitario(double precioUnitario)
	{
		this.precioUnitario = precioUnitario;
	}
	public void setCantidad(int cantidad)
	{
		this.cantidad = cantidad;
	}
}
