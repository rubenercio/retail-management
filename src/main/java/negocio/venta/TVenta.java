package negocio.venta;

import java.util.Date;

public class TVenta {

	private int id;
	private Date fecha;
	private int idEmpleado;
	private int idCliente;
	private double precioTotal;
	
	public TVenta(Date fecha)
	{
		this.fecha = fecha;
	}
	
	public TVenta(Date fecha, int idEmpleado, int idCliente)
	{
		this.fecha = fecha;
		this.idEmpleado = idEmpleado;
		this.idCliente = idCliente;
	}
	
	public TVenta(int id, Date fecha)
	{
		this.fecha = fecha;
		this.id = id;
	}
	
	public TVenta(int id, Date fecha, double precioTotal, int idEmpleado, int idCliente)
	{
		this.id = id;
		this.fecha = fecha;
		this.precioTotal = precioTotal;
		this.idEmpleado = idEmpleado;
		this.idCliente = idCliente;
	}
	public TVenta(Date fecha, double precioTotal, int idEmpleado, int idCliente)
	{
		this.fecha = fecha;
		this.precioTotal = precioTotal;
		this.idEmpleado = idEmpleado;
		this.idCliente = idCliente;
	}
	
	public TVenta(int idEmpleado, int idCliente) {
		this.idEmpleado = idEmpleado;
		this.idCliente = idCliente;
	}

	public TVenta(int id) {
		this.id = id;
	}

	public int getId()
	{
		return this.id;
	}
	public Date getFecha()
	{
		return this.fecha;
	}
	public double getPrecioTotal()
	{
		return this.precioTotal;
	}
	public int getIdEmpleado()
	{
		return this.idEmpleado;
	}
	public int getIdCliente()
	{
		return this.idCliente;
	}

	
	
	public void setId(int id)
	{
		this.id = id;
	}
	public void setFecha(Date fecha)
	{
		this.fecha = fecha;
	}
	public void setPrecioTotal(double precioTotal)
	{
		this.precioTotal = precioTotal;
	}
	public void setIdEmpleado(int idEmpleado)
	{
		this.idEmpleado = idEmpleado;
	}
	public void setIdCliente(int idCliente)
	{
		this.idCliente = idCliente;
	}

	
}
