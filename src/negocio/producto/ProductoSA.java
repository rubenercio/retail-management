package negocio.producto;

import java.util.List;

import negocio.venta.TLineaVentaProducto;

public interface ProductoSA {
	public int altaProducto(TProducto producto) throws Exception;
	public int bajaProducto (int idProducto) throws Exception;
	public int modificarProducto(TProducto producto) throws Exception;
	public TProducto mostrarProducto(int idProducto) throws Exception;
	public List<TProducto> listarProductos() throws Exception;
	public List<TProducto> mostrarProductosPorMarca(int idMarca) throws Exception;
	public List<TProducto> mostrarProductosPorProveedor(int idProveedor) throws Exception;
	public List<TProducto> mostrarProductosPorVenta(int idVenta) throws Exception;
	public List<TLineaVentaProducto> mostrarProductosPorVentaDevolver(int idVenta) throws Exception;
	public TProducto productoMasVendido() throws Exception;
}
