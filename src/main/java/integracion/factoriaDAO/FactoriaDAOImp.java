package integracion.factoriaDAO;

import integracion.cliente.ClienteDAO;
import integracion.cliente.ClienteDAOImp;
import integracion.empleado.EmpleadoDAO;
import integracion.empleado.EmpleadoDAOImp;
import integracion.lineaProveedorProducto.LineaProveedorProductoDAO;
import integracion.lineaProveedorProducto.LineaProveedorProductoDAOImp;
import integracion.marca.MarcaDAO;
import integracion.marca.MarcaDAOImp;
import integracion.producto.ProductoDAO;
import integracion.producto.ProductoDAOImp;
import integracion.proveedor.ProveedorDAO;
import integracion.proveedor.ProveedorDAOImp;
import integracion.venta.VentaDAO;
import integracion.venta.VentaDAOImp;

public class FactoriaDAOImp extends FactoriaDAO {

	@Override
	public ClienteDAO crearClienteDAO() {
		return new ClienteDAOImp();
	}

	@Override
	public EmpleadoDAO crearEmpleadoDAO() {
		return new EmpleadoDAOImp();
	}

	@Override
	public MarcaDAO crearMarcaDAO() {
		return new MarcaDAOImp();
	}

	@Override
	public ProductoDAO creaProductoDAO() {
		return new ProductoDAOImp();
	}

	@Override
	public ProveedorDAO crearProveedorDAO() {
		return new ProveedorDAOImp();
	}

	@Override
	public VentaDAO crearVentaDAO() {
		return new VentaDAOImp();
	}

	@Override
	public LineaProveedorProductoDAO crearLineaProveedorProductoDAO() {
		return new LineaProveedorProductoDAOImp();
	}

}
