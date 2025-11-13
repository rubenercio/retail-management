package negocio.productoJPA;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.ManyToMany;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import negocio.ingrediente.*;

@Entity
@NamedQueries({
    @NamedQuery(name = "negocio.productoJPA.ONPizza.findAll", query = "SELECT pizza FROM ONPizza pizza"),
})
public class ONPizza extends ONProducto implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private String tamano;
	private String masa;
	
	@ManyToMany
	private List<ONIngrediente> ingredientes;
	
	public ONPizza(){
		super();
		this.ingredientes = new ArrayList<>();
	}
	
	
	public ONPizza(int id,String nombre, double precio, int stock, String tamano, String masa, List<ONIngrediente> ingredientes, boolean activa){
		super(id, nombre, precio, stock, activa);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = ingredientes;
	}
	public ONPizza(int id,String nombre, double precio, int stock, String tamano, String masa,  boolean activa){
		super(id, nombre, precio, stock, activa);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = new ArrayList<>();
	}
	
	public String getTamano(){
		return this.tamano;
	}
	
	public void setTamano(String tamano){
		this.tamano = tamano;
	} 
	
	public String getMasa(){
		return this.masa;
	}
	
	public void setMasa(String masa){
		this.masa = masa;
	}
	
	public List<ONIngrediente> getIngredientes(){
		return this.ingredientes;
	}
	
	public void setIngredientes(List<ONIngrediente> ingredientes){
		this.ingredientes = ingredientes;
	}
	
	public void addIngrediente(ONIngrediente ingrediente){
		if(ingredientes == null){
			ingredientes = new ArrayList<>();
		}
		this.ingredientes.add(ingrediente);
	}
	
	public void eliminarIngrediente(ONIngrediente ingrediente){
		if(ingredientes != null){
			this.ingredientes.remove(ingrediente);
		}
	}
}
