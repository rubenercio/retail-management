package negocio.venta;

import java.util.ArrayList;
import java.util.List;

import negocio.venta.TVenta;
import negocio.venta.TLineaVentaProducto;

public class TCarrito {

	private TVenta venta;
	private List<TLineaVentaProducto> productos;
	
	public TCarrito() {
		productos = new ArrayList<TLineaVentaProducto>();
	}
	
	public TCarrito(TVenta venta, List<TLineaVentaProducto> productos) {
		this.venta = venta;
		this.productos = productos;
	}

	public TVenta getVenta() {
		return venta;
	}

	public void setVenta(TVenta venta) {
		this.venta = venta;
	}

	public List<TLineaVentaProducto> getProductos() {
		return productos;
	}

	public void setProductos(List<TLineaVentaProducto> productos) {
		this.productos = productos;
	}
	
	public void addProducto(TLineaVentaProducto l) {
		if (productos == null) 
			productos = new ArrayList<>();
		
		productos.add(l);
	}
	
	public boolean quitarProducto(int id) {
		int i = 0;
		for(TLineaVentaProducto p : productos) {
			if(p.getIdProducto() == id) {
				productos.remove(i);
				return true;
			}
			i++;
		}
		return false;
	}
	
	public TLineaVentaProducto getProductoById(int id) {
		for (TLineaVentaProducto p : productos)
			if (p.getIdProducto() == id)
				return p;
		
		return null;
	}
}
