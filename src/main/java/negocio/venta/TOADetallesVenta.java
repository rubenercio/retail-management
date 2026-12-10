package negocio.venta;

import java.util.List;

public class TOADetallesVenta {
	private TVenta venta;
	private List<TLineaVentaProducto> lineasVentaProduto;
	
	public TOADetallesVenta(TVenta venta, List<TLineaVentaProducto> lineasVentaProduto) {
		this.venta = venta;
		this.lineasVentaProduto = lineasVentaProduto;
	}
	
	public TVenta getVenta() {
		return venta;
	}
	
	public void setVenta(TVenta venta) {
		this.venta = venta;
	}
	
	public List<TLineaVentaProducto> getLineasVentaProducto() {
		return lineasVentaProduto;
	}
	
	public void setLineasVentaProducto(List<TLineaVentaProducto> lineasVentaProduto) {
		this.lineasVentaProduto = lineasVentaProduto;
	}
	
}
