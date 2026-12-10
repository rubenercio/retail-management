package negocio.pedido;

import java.util.Date;

public class TPedido {
	private int id;
	private Date fecha;
	private double precioTotal;
	private int id_cliente;
	private int id_empleado;
	
	public TPedido(int id, Date fecha, double precioTotal, int id_cliente, int id_empleado) {
		this.id = id;
		this.fecha = fecha;
		this.precioTotal = precioTotal;
		this.id_cliente = id_cliente;
		this.id_empleado = id_empleado;
	}
	
	
	public TPedido(int idEmpleado, int idCliente) {
		this.id_cliente = idCliente;
		this.id_empleado = idEmpleado;
	}
	
	public TPedido(int id) {
		this.id = id;
	}
	
	public int getId() {
		return id;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public Date getFecha() {
		return fecha;
	}
	
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	
	public double getPrecioTotal() {
		return precioTotal;
	}
	
	public void setPrecioTotal(double precioTotal) {
		this.precioTotal = precioTotal;
	}
	
	public int getIdCliente() {
		return id_cliente;
	}
	
	public void setIdCliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	
	public int getIdEmpleado() {
		return id_empleado;
	}
	
	public void setIdEmpleado(int id_empleado) {
		this.id_empleado = id_empleado;
	}
}
