package integracion.producto;

import java.util.List;

import negocio.producto.TProducto;
import negocio.venta.TLineaVentaProducto;

public interface ProductoDAO {

	public int altaProducto(TProducto producto);
	public int bajaProducto(int idProducto);
	public int modificarProducto(TProducto producto);
	public int modificarStock(int idProducto, int cantidad, boolean restar);
	public TProducto mostrarProducto(int idProducto);
	public List<TProducto> listarProductos();
	public List<TProducto> listarProductosPorMarca(int idMarca);
	public List<TProducto> listarProductosPorProveedor(int idProveedor);
	public List<TProducto> mostrarProductosPorVenta(int idVenta);
	public List<TLineaVentaProducto> mostrarProductosPorVentaLinea(int idVenta);
	public int desvincularProductoVenta(int idVenta, int idProducto, int cantidad);
	
}
