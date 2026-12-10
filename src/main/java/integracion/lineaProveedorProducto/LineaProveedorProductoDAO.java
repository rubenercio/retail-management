package integracion.lineaProveedorProducto;

import negocio.lineaproveedorproducto.TLineaProveedorProducto;

public interface LineaProveedorProductoDAO {
	public int vincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto);
	public int desvincularProveedorProducto(int idLineaProveedorProducto);
	public TLineaProveedorProducto mostrarLineaProveedorProducto(int idProducto, int idProveedor);
}
