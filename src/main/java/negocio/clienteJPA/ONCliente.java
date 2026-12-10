package negocio.clienteJPA;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Version;

import negocio.pedido.ONLineaPedido;
import negocio.pedido.ONPedido;

@Entity

@NamedQueries({
	@NamedQuery(name = "negocio.clienteJPA.ONCliente.findAll", query = "select cliente from ONCliente cliente"), 
	@NamedQuery(name = "negocio.clienteJPA.ONCliente.findByDNI", query = "select c from ONCliente c where :dni = c.dni"), 
})

public class ONCliente implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Version
	protected long version;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@OneToMany(mappedBy = "cliente")
	private List<ONPedido> pedidos;
	
	private String nombre;
	
	private String dni;
	
	private boolean activo;
	
	public ONCliente(int id){
		this.id = id;
	}
	
	public ONCliente(int id, String nombre, String dni, boolean activo) {
		this.id = id;
		this.nombre = nombre;
		this.dni = dni;
		this.activo = activo;
	}
	
	public ONCliente(TClienteJPA cliente){
		this.id = cliente.getId();
		this.nombre = cliente.getNombre();
		this.dni = cliente.getDni();
		this.activo = cliente.isActivo();
	}
	
	public ONCliente() {
		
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
		this.nombre = nombre;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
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

	public void setVersion(long version) {
		this.version = version;
	}
	
	public List<ONPedido> getPedidos(){
		return this.pedidos;
	}
	
	public void setPedidos(List<ONPedido> pedidos){
		this.pedidos = pedidos;
	}
}
