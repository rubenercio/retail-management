package integracion.proveedor;

import java.util.List;
import negocio.proveedor.TProveedor;

public interface ProveedorDAO {
	
	public int altaProveedor(TProveedor proveedor);
	public int bajaProveedor(int idProveedor);
	public int modificarProveedor(TProveedor proveedor);
	public TProveedor mostrarProveedor(int idProveedor);
	public List<TProveedor> listarProveedores();
	public List<TProveedor> listarProveedoresPorProducto(int idProducto);
	public TProveedor mostrarProvNif(String nif);

}
