package integracion.factoriaDAO;

import integracion.cliente.ClienteDAO;
import integracion.empleado.EmpleadoDAO;
import integracion.lineaProveedorProducto.LineaProveedorProductoDAO;
import integracion.marca.MarcaDAO;
import integracion.producto.ProductoDAO;
import integracion.proveedor.ProveedorDAO;
import integracion.venta.VentaDAO;

public abstract class FactoriaDAO {
	
	private static FactoriaDAO instancia;

	public synchronized static FactoriaDAO getInstancia() {
		if (instancia == null) instancia = new FactoriaDAOImp();
		return instancia;
	}
	public abstract ClienteDAO crearClienteDAO();
	public abstract EmpleadoDAO crearEmpleadoDAO();
	public abstract MarcaDAO crearMarcaDAO();
	public abstract ProductoDAO creaProductoDAO();
	public abstract ProveedorDAO crearProveedorDAO();
	public abstract VentaDAO crearVentaDAO();
	public abstract LineaProveedorProductoDAO crearLineaProveedorProductoDAO();
}
