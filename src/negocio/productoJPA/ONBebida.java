package negocio.productoJPA;

import java.io.Serializable;

import javax.persistence.Entity;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;


@Entity
@NamedQueries({
	@NamedQuery(name = "negocio.productoJPA.ONBebida.findAll", query = "SELECT bebida FROM ONBebida bebida"),
})

public class ONBebida extends ONProducto implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private boolean alcohol;
	private String sabor;
	private String nombreBebida;
	
	public ONBebida(){
		super();
	}
	
	public ONBebida(int id, String nombre, double precio, int stock, boolean activo, boolean alcohol, String sabor, String nombreBebida){
		super(id, nombre, precio, stock, activo);
		this.alcohol = alcohol;
		this.sabor = sabor;
		this.nombreBebida = nombreBebida;
	}

	public boolean getAlcohol() {
		return alcohol;
	}

	public void setAlcohol(boolean alcohol) {
		this.alcohol = alcohol;
	}

	public String getSabor() {
		return sabor;
	}

	public void setSabor(String sabor) {
		this.sabor = sabor;
	}

	public String getNombreBebida() {
		return nombreBebida;
	}

	public void setNombreBebida(String nombreBebida) {
		this.nombreBebida = nombreBebida;
	}
}
