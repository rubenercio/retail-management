package negocio.pedido;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.MapsId;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Version;

import negocio.clienteJPA.ONCliente;
import negocio.empleadoJPA.ONEmpleado;
import negocio.empleadoJPA.ONEmpleadoTiempoCompleto;
import negocio.empleadoJPA.ONEmpleadoTiempoParcial;

@Entity

@NamedQueries({
	@NamedQuery(name = "negocio.pedido.ONPedido.findAll", query = "SELECT pedido FROM ONPedido pedido")
})

public class ONPedido implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Version
	private long version;
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Temporal(TemporalType.DATE)
	private Date fecha;
	
	private double precioTotal;
		
	@ManyToOne
	private ONCliente cliente;
	
	@ManyToOne
	private ONEmpleado empleado;
	
	@OneToMany(mappedBy = "pedido")
	private List<ONLineaPedido> lineas;
	
	public ONPedido() {
		
	}
	
	public ONPedido(int id, Date fecha, double precioTotal) {
		this.id = id;
		this.fecha = fecha;
		this.precioTotal = precioTotal;
		lineas = new ArrayList<ONLineaPedido>();
	}
	
	public ONPedido(TCarritoJPA carrito, ONEmpleadoTiempoCompleto empleadoTiempoCompleto) {
	    this.id = carrito.getPedido().getId();
	    this.empleado = empleadoTiempoCompleto; 
	    this.cliente = new ONCliente(carrito.getPedido().getIdCliente());
	    this.lineas = new ArrayList<>();
	    this.fecha = carrito.getPedido().getFecha();
	    this.precioTotal = carrito.getPedido().getPrecioTotal();
	}

	public ONPedido(TCarritoJPA carrito, ONEmpleadoTiempoParcial empleadoTiempoParcial) {
	    this.id = carrito.getPedido().getId();
	    this.empleado = empleadoTiempoParcial; 
	    this.cliente = new ONCliente(carrito.getPedido().getIdCliente());
	    this.lineas = new ArrayList<>();
	    this.fecha = carrito.getPedido().getFecha();
	    this.precioTotal = carrito.getPedido().getPrecioTotal();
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
		return cliente.getId();
	}
	
	public void setIdCliente(int idCliente) {
		cliente.setId(idCliente);
	}
	
	
	public int getIdEmpleado() {
		return empleado.getId();
	}
	
	public void setIdEmpleado(int idEmpleado) {
		empleado.setId(idEmpleado);
	}
	
	public List<ONLineaPedido> getLineas() {
		return lineas;
	}
	
	public void setLineas(List<ONLineaPedido> lineas) {
		this.lineas = lineas;
	}
}
