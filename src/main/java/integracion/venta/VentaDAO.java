package integracion.venta;

import java.sql.SQLException;
import java.util.List;

import negocio.venta.TLineaVentaProducto;
import negocio.venta.TVenta;

public interface VentaDAO {
	public int crearVenta(TVenta venta) throws SQLException;
	public int cerrarVenta(TLineaVentaProducto venta) throws SQLException;
	public int devolverVenta(TLineaVentaProducto lineaVentaProducto) throws SQLException;
	public TVenta mostrarVenta(int id) throws SQLException;
	public List<TVenta> listarVentas() throws SQLException;
	public List<TVenta> listarVentasPorEmpleado(int idEmpleado);
	public List<TVenta> listarVentasPorCliente(int idCliente) throws SQLException;
	public int modificarVenta(TVenta venta) throws SQLException;
	public List<TLineaVentaProducto> listarLineasVentaProducto(int idVenta) throws SQLException;
}
