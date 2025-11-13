package negocio.productoJPA;

import java.util.ArrayList;
import java.util.List;
import negocio.ingrediente.*;

public class TPizza extends TProductoJPA{
	private String tamano; //Pequeña, mediana o familiar
	private String masa; //Fina u original
	private List<TIngrediente> ingredientes;
	
	
	public TPizza(){
		super();
	}
	
	public TPizza(int id){
		super(id);
	}
	
	public TPizza(String tamano, String masa){
		super();
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = new ArrayList<>();
	}
	
	public TPizza(int id, String tamano, String masa, List<TIngrediente> ingredientes){
		super(id);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = ingredientes;
	}
	
	public TPizza(String nombre, double precio, int stock, String tamano, String masa, List<TIngrediente> ingredientes){
		super(nombre, precio, stock);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = ingredientes;
	}
	
	public TPizza(int id,String nombre, double precio, int stock, String tamano, String masa, List<TIngrediente> ingredientes){
		super(id, nombre, precio, stock);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = ingredientes;
	}
	
	public TPizza(int id,String nombre, double precio, int stock, String tamano, String masa, List<TIngrediente> ingredientes, boolean activa){
		super(id, nombre, precio, stock, activa);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = ingredientes;
	}
	
	public TPizza(int id,String nombre, double precio, int stock, String tamano, String masa, boolean activa){
		super(id, nombre, precio, stock, activa);
		this.tamano = tamano;
		this.masa = masa;
		this.ingredientes = new ArrayList<>();
	}
	
	public TPizza(String nombre, double precio, int stock, String tamano, String masa){
		super(nombre, precio, stock);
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
	
	public List<TIngrediente> getIngredientes(){
		return this.ingredientes;
	}
	
	public void setIngredientes(List<TIngrediente> ingredientes){
		this.ingredientes = ingredientes;
	}
	
	public void addIngrediente(TIngrediente ingrediente){
		if(ingredientes == null){
			ingredientes = new ArrayList<>();
		}
		this.ingredientes.add(ingrediente);	
	}
	
	public void eliminarIngrediente(TIngrediente ingrediente){
		if(ingredientes != null){
			this.ingredientes.remove(ingrediente);
		}
	}
	
}
