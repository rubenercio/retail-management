package negocio.ingrediente;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Version;
import negocio.productoJPA.ONPizza;


@Entity

@NamedQueries({
	@NamedQuery(name = "negocio.ingrediente.ONIngrediente.findAll", query = "SELECT ingrediente FROM ONIngrediente ingrediente"),
	@NamedQuery(name = "negocio.ingrediente.ONIngrediente.findByNombre", query = "select c from ONIngrediente c where :nombre = c.nombre"), 
})

public class ONIngrediente implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Version
	private long version;
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@ManyToMany
	private List<ONPizza> pizzas;
	
	private String nombre;
	
	private boolean activo;
	
	public ONIngrediente() {
		
	}
	
	public ONIngrediente(int id, String nombre) {
		this.id = id;
		this.nombre = nombre;
		pizzas = new ArrayList<ONPizza>();
	}
	
	public ONIngrediente(int id, String nombre, Boolean activo) {
		this.id = id;
		this.nombre = nombre;
		this.activo = activo;
		pizzas = new ArrayList<ONPizza>();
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
	

	public List<ONPizza> getLineasPizza() {
		return pizzas;
	}
	
	public void setLineasPizza(List<ONPizza> pizzas) {
		this.pizzas = pizzas;
	}

	public void addPizza(ONPizza pizza){
		if(pizzas == null){
			pizzas = new ArrayList<>();
		}
		this.pizzas.add(pizza);
	}
	
	public void eliminarPizza(ONPizza pizza){
		if(pizzas != null){
			this.pizzas.remove(pizza);
		}
	}
}
