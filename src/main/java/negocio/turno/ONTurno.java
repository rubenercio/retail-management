package negocio.turno;

import java.io.Serializable;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Version;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;

import negocio.empleadoJPA.ONEmpleado;

@Entity

@NamedQueries({
    @NamedQuery(name = "negocio.turno.ONTurno.findAll", query = "SELECT turno FROM ONTurno turno"),
    @NamedQuery(name = "negocio.turno.ONTurno.findByTipo", query = "SELECT t FROM ONTurno t where :tipo = t.tipo"),
})
public class ONTurno implements Serializable {

    private static final long serialVersionUID = 1L;

    @Version
    private long version;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

   
    @OneToMany(mappedBy = "turno")
    private List<ONEmpleado> empleados;
    
    private String tipo;
    private boolean activo;
    
    public ONTurno(int id){
    	this.id = id;
    }
    
    public ONTurno() {}

    public ONTurno(int id, String tipo, boolean activo) {
        this.id = id;
        this.tipo = tipo;
        this.activo = activo;
    }
    
    public ONTurno(TTurno turno){
    	this.id = turno.getId();
    	this.tipo = turno.getTipo();
    	this.activo = turno.isActivo();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<ONEmpleado> getEmpleados() {
        return empleados;
    }

    public void setEmpleado(List<ONEmpleado> empleados) {
        this.empleados = empleados;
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
}/*
package negocio.turno;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Version;
import javax.persistence.Column;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import negocio.empleadoJPA.ONEmpleado;

@Entity
@NamedQueries({
    @NamedQuery(name = "negocio.turno.ONTurno.findAll", query = "SELECT turno FROM ONTurno turno"),
})
public class ONTurno implements Serializable {

    private static final long serialVersionUID = 1L;

    @Version
    private long version;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "tipo")
    private String tipo;

    @ManyToOne
    private ONEmpleado empleado;

    public ONTurno() {}

    public ONTurno(int id, String tipo, ONEmpleado empleado) {
        this.id = id;
        this.tipo = tipo;
        this.empleado = empleado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public ONEmpleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(ONEmpleado empleado) {
        this.empleado = empleado;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }
}*/
