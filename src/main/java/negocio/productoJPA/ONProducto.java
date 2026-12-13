package negocio.productoJPA;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Version;

import negocio.pedido.ONLineaPedido;


@Entity

@Inheritance(strategy = InheritanceType.JOINED)
@NamedQueries({ 
	@NamedQuery(name = "negocio.productoJPA.ONProducto.findAll", query = "SELECT p FROM ONProducto p ORDER BY p.id ASC"),
	})

public class ONProducto implements Serializable {

	private static final long serialVersionUID = 6023389118591910590L;

	@Version
	protected long version;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	protected int id;

	@OneToMany(mappedBy = "producto")
	protected List<ONLineaPedido> lineas;

	protected String nombre;
	
	protected double precio;
	
	protected int stock;

	protected boolean activo;


	public ONProducto() {
	}

	public ONProducto(int id, String nombre, double precio, int stock, boolean activo) {
		this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
		this.activo = activo;
		lineas = new ArrayList<ONLineaPedido>();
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

	public List<ONLineaPedido> getPedidos() {
		return lineas;
	}

	public void setPedidos(List<ONLineaPedido> lineas) {
		this.lineas = lineas;
	}


	public long getVersion() {
		return version;
	}

	public void setVersion(long version) {
		this.version = version;
	}
}

	