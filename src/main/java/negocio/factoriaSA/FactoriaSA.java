package negocio.factoriaSA;

import negocio.cliente.ClienteSA;
import negocio.clienteJPA.ClienteJPASA;
import negocio.empleado.EmpleadoSA;
import negocio.empleadoJPA.EmpleadoJPASA;
import negocio.ingrediente.IngredienteSA;
import negocio.lineaproveedorproducto.LineaProveedorProductoSA;
import negocio.marca.MarcaSA;
import negocio.pedido.PedidoSA;
import negocio.producto.ProductoSA;
import negocio.productoJPA.ProductoJPASA;
import negocio.proveedor.ProveedorSA;
import negocio.turno.TurnoSA;
import negocio.venta.VentaSA;

public abstract class FactoriaSA {
	private static FactoriaSA instancia;

	public synchronized static FactoriaSA getInstancia() {
		if (instancia == null) instancia = new FactoriaSAImp();
		return instancia;
	}
	public abstract ClienteSA crearClienteSA();
	public abstract EmpleadoSA crearEmpleadoSA();
	public abstract MarcaSA crearMarcaSA();
	public abstract ProductoSA creaProductoSA();
	public abstract ProveedorSA crearProveedorSA();
	public abstract VentaSA crearVentaSA();
	public abstract LineaProveedorProductoSA crearLineaProveedorProductoSA();
	public abstract ClienteJPASA crearClienteJPASA();
	public abstract EmpleadoJPASA crearEmpleadoJPASA();
	public abstract IngredienteSA crearIngredienteSA();
	public abstract PedidoSA crearPedidoSA();
	public abstract ProductoJPASA crearProductoJPASA();
	public abstract TurnoSA crearTurnoSA();

}
