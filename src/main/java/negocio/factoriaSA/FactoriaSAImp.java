package negocio.factoriaSA;

import negocio.cliente.ClienteSA;
import negocio.cliente.ClienteSAImp;
import negocio.clienteJPA.ClienteJPASA;
import negocio.clienteJPA.ClienteJPASAImp;
import negocio.empleado.EmpleadoSA;
import negocio.empleado.EmpleadoSAImp;
import negocio.empleadoJPA.EmpleadoJPASA;
import negocio.empleadoJPA.EmpleadoJPASAImp;
import negocio.ingrediente.IngredienteSA;
import negocio.ingrediente.IngredienteSAImp;
import negocio.lineaproveedorproducto.LineaProveedorProductoSA;
import negocio.lineaproveedorproducto.LineaProveedorProductoSAImp;
import negocio.marca.MarcaSA;
import negocio.marca.MarcaSAImp;
import negocio.pedido.PedidoSA;
import negocio.pedido.PedidoSAImp;
import negocio.producto.ProductoSA;
import negocio.producto.ProductoSAImp;
import negocio.productoJPA.ProductoJPASA;
import negocio.productoJPA.ProductoJPASAImp;
import negocio.proveedor.ProveedorSA;
import negocio.proveedor.ProveedorSAImp;
import negocio.turno.TurnoSA;
import negocio.turno.TurnoSAImp;
import negocio.venta.VentaSA;
import negocio.venta.VentaSAImp;

public class FactoriaSAImp extends FactoriaSA{

	@Override
	public ClienteSA crearClienteSA() {
		return new ClienteSAImp();
	}

	@Override
	public EmpleadoSA crearEmpleadoSA() {
		return new EmpleadoSAImp();
	}

	@Override
	public MarcaSA crearMarcaSA() {
		return new MarcaSAImp();
	}

	@Override
	public ProductoSA creaProductoSA() {
		return new ProductoSAImp();
	}

	@Override
	public ProveedorSA crearProveedorSA() {
		return new ProveedorSAImp();
	}

	@Override
	public VentaSA crearVentaSA() {
		return new VentaSAImp();
	}

	@Override
	public LineaProveedorProductoSA crearLineaProveedorProductoSA() {
		return new LineaProveedorProductoSAImp();
	}

	@Override
	public ClienteJPASA crearClienteJPASA() {
		return new ClienteJPASAImp();
	}

	@Override
	public EmpleadoJPASA crearEmpleadoJPASA() {
		return new EmpleadoJPASAImp();
	}

	@Override
	public IngredienteSA crearIngredienteSA() {
		return new IngredienteSAImp();
	}


	@Override
	public PedidoSA crearPedidoSA() {
		return new PedidoSAImp();
	}

	@Override
	public ProductoJPASA crearProductoJPASA() {
		return new ProductoJPASAImp();
	}

	@Override
	public TurnoSA crearTurnoSA() {
		return new TurnoSAImp();
	}

}
