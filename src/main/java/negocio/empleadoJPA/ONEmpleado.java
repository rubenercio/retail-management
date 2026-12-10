package negocio.empleadoJPA;

import java.io.Serializable;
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
import javax.persistence.ManyToOne;
import javax.persistence.Version;

import negocio.pedido.ONLineaPedido;
import negocio.pedido.ONPedido;
import negocio.turno.ONTurno;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@NamedQueries({
    @NamedQuery(name = "negocio.empleado.ONEmpleado.findAll", query = "SELECT e FROM ONEmpleado e"),
    @NamedQuery(name = "negocio.empleado.ONEmpleado.findByDni", query = "SELECT e FROM ONEmpleado e WHERE e.dni = :dni"),
    @NamedQuery(name = "negocio.empleado.ONEmpleado.findByTurnoId", query = "SELECT e FROM ONEmpleado e WHERE e.turno.id = :idTurno")
})
public abstract class ONEmpleado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected int id;

    protected String nombre;

    protected String dni;

    protected double salario;

    protected boolean activo;
    
    @ManyToOne
    private ONTurno turno;

    @OneToMany(mappedBy = "empleado")
	private List<ONPedido> pedidos;
    
    @Version
    protected long version;

    public ONEmpleado() {}

    public ONEmpleado(String nombre, String dni, double salario) {
        this.nombre = nombre;
        this.dni = dni;
        this.salario = salario;
        this.activo = true;
    }

    public ONEmpleado(int id, String nombre, String dni, double salario, boolean activo, int idTurno) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.salario = salario;
        this.activo = activo;
        this.turno = new ONTurno();
        turno.setId(idTurno);
    }
    
    public ONEmpleado(int id) {
        this.id = id;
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

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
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
	
	public ONTurno getTurno(){
		return this.turno;
	}
	
	public void setTurno(ONTurno turno){
		this.turno = turno;
	}
	
	public int getIdTurno(){
		return turno.getId();
	}
	
	public void setIdTurno(int idTurno){
		 this.turno = new ONTurno();
	      turno.setId(idTurno);
	}
	
	public abstract double calcularNomina(double tarifaHorasExtra);

}