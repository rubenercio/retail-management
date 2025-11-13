package negocio.lineaproveedorproducto;

public interface LineaProveedorProductoSA {
	public int vincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto) throws Exception;
	public int desvincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto) throws Exception;
}
