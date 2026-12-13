package negocio.venta;

import java.util.List;

public interface VentaSA {
	public int altaVenta(TCarrito carrito) throws Exception;
	public TVenta mostrarVenta(int idVenta) throws Exception;
	public TOADetallesVenta detallesVenta(int idVenta) throws Exception;
	public List<TVenta> listarVentas() throws Exception;
	public List<TVenta> listarVentasPorEmpleado(int idEmpleado) throws Exception;
	public List<TVenta> listarVentasPorCliente(int idCliente) throws Exception;
	public int devolverVenta(TLineaVentaProducto lineaVentaProducto) throws Exception;
}
