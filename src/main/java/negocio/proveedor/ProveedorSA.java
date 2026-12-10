package negocio.proveedor;

import java.util.List;

public interface ProveedorSA {
	public int altaProveedor(TProveedor proveedor) throws Exception;
	public int bajaProveedor(int idProveedor) throws Exception;
	public int modificarProveedor(TProveedor proveedor) throws Exception;
	public TProveedor mostrarProveedor(int idProveedor) throws Exception;
	public List<TProveedor> listarProveedores() throws Exception;
	public List<TProveedor> listarProveedoresPorProducto(int idProducto) throws Exception;
}
