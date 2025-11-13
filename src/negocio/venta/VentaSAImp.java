package negocio.venta;

import java.util.List;

import integracion.cliente.ClienteDAO;
import integracion.empleado.EmpleadoDAO;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.producto.ProductoDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import integracion.venta.VentaDAO;
import negocio.cliente.TCliente;
import negocio.empleado.TEmpleado;
import negocio.producto.TProducto;
import presentacion.controller.Evento;

public class VentaSAImp implements VentaSA {

	@Override
	public int altaVenta(TCarrito carrito) throws Exception {
		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
		EmpleadoDAO empleadoDAO = FactoriaDAO.getInstancia().crearEmpleadoDAO();

		Transaction trans = TransactionManager.getInstance().createTransaction();
		if (trans == null)
			trans = TransactionManager.getInstance().getTransaction();
		trans.start();

		int idVenta = -1;
		TCliente cliente = clienteDAO.mostrarCliente(carrito.getVenta().getIdCliente());

		if (cliente == null) {
			trans.rollback();
			throw new Exception(String.valueOf(Evento.ALTA_VENTA_CLIENTE_NO_EXISTE));
		} else if (!cliente.isActivo()) {
			trans.rollback();
			throw new Exception(String.valueOf(Evento.ALTA_VENTA_CLIENTE_INACTIVO));
		}

		TEmpleado empleado = empleadoDAO.mostrarEmpleadoPorId(carrito.getVenta().getIdEmpleado());
		if (empleado == null) {
			trans.rollback();
			throw new Exception(String.valueOf(Evento.ALTA_VENTA_EMPLEADO_NO_EXISTE));
		} else if (!empleado.isActivo()) {
			trans.rollback();
			throw new Exception(String.valueOf(Evento.ALTA_VENTA_EMPLEADO_INACTIVO));
		}

		carrito.getVenta().setFecha(new java.sql.Date(System.currentTimeMillis()));

		idVenta = ventaDAO.crearVenta(carrito.getVenta());
		carrito.getVenta().setId(idVenta);

		float precioTotal = 0;
		for (TLineaVentaProducto p : carrito.getProductos()) {
			TProducto producto = productoDAO.mostrarProducto(p.getIdProducto());

			if (producto == null) {
				trans.rollback();
				throw new Exception(String.valueOf(Evento.ALTA_VENTA_PRODUCTO_NO_EXISTE));
			} else if (!producto.isActivo()) {
				trans.rollback();
				throw new Exception(String.valueOf(Evento.ALTA_VENTA_PRODUCTO_INACTIVO));
			}

			if (producto.getStock() < p.getCantidad()) {
				trans.rollback();
				throw new Exception(String.valueOf(Evento.ALTA_VENTA_SIN_EXISTENCIAS));
			}

			double precioUnitario = producto.getPrecio();
			p.setPrecioUnitario(precioUnitario);

			productoDAO.modificarStock(p.getIdProducto(), p.getCantidad(), true);
			precioTotal += p.getPrecioUnitario() * p.getCantidad();

			p.setIdVenta(idVenta);
			ventaDAO.cerrarVenta(p);
		}

		carrito.getVenta().setPrecioTotal(precioTotal);
		ventaDAO.modificarVenta(carrito.getVenta());

		trans.commit();

		return idVenta;
	}

	@Override
	public TVenta mostrarVenta(int idVenta) throws Exception {
		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		Transaction transaction = TransactionManager.getInstance().createTransaction();

		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();

		TVenta venta = ventaDAO.mostrarVenta(idVenta);

		if (venta == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_NO_EXISTE));
		}
		else
			transaction.commit();

		return venta;
	}

	@Override
	public TOADetallesVenta detallesVenta(int idVenta) throws Exception {
		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		TVenta venta = ventaDAO.mostrarVenta(idVenta);
		
		if (venta == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_NO_EXISTE));
		}
		
		
		List<TLineaVentaProducto> lineasVentaProductos = ventaDAO.listarLineasVentaProducto(idVenta);
		
		TOADetallesVenta detallesVenta = new TOADetallesVenta(venta, lineasVentaProductos);
		
		transaction.commit();
		
		return detallesVenta;
	}

	@Override
	public List<TVenta> listarVentas() throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();

		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		List<TVenta> ventas = ventaDAO.listarVentas();
		if (ventas.isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_SIN_VENTAS));
		}

		transaction.commit();

		return ventas;
	}

	@Override
	public List<TVenta> listarVentasPorEmpleado(int idEmpleado) throws Exception {
		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		EmpleadoDAO empleadoDAO = FactoriaDAO.getInstancia().crearEmpleadoDAO();

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();

		TEmpleado empleado = empleadoDAO.mostrarEmpleadoPorId(idEmpleado);
		if (empleado == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_EMPLEADO_NO_EXISTE));
		}
		if (!empleado.isActivo()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_EMPLEADO_NO_ACTIVO));
		}
		List<TVenta> list = ventaDAO.listarVentasPorEmpleado(idEmpleado);
		if (list == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_EMPLEADO_SIN_VENTAS));
		}

		else
			transaction.commit();

		return list;
	}

	@Override
	public List<TVenta> listarVentasPorCliente(int idCliente) throws Exception {
		ClienteDAO clienteDAO = FactoriaDAO.getInstancia().crearClienteDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();

		TCliente cliente = clienteDAO.mostrarCliente(idCliente);
		if (cliente == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_CLIENTE_NO_EXISTE));
		}
		if (!cliente.isActivo()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_CLIENTE_NO_ACTIVO));
		}

		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		List<TVenta> ventas = ventaDAO.listarVentasPorCliente(idCliente);
		if (ventas.isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VENTA_LISTAR_POR_CLIENTE_SIN_VENTAS));
		}

		transaction.commit();

		return ventas;
	}

	@Override
	public int devolverVenta(TLineaVentaProducto lineaVentaProducto) throws Exception {
		VentaDAO ventaDAO = FactoriaDAO.getInstancia().crearVentaDAO();
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		if(lineaVentaProducto.getCantidad() < 1)
		{
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.DEVOLVER_VENTA_CANTIDAD_MENOR_QUE_1));
		}
		TProducto productoLeido = productoDAO.mostrarProducto(lineaVentaProducto.getIdProducto());
		
		if(productoLeido == null)
		{
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.DEVOLVER_VENTA_PRODUCTO_NO_EXISTE));
		}
		
		List<TLineaVentaProducto> productosLeidos = productoDAO.mostrarProductosPorVentaLinea(lineaVentaProducto.getIdVenta());

		boolean encontrado = false, excedeCantidad = false;
		int cantidadResultante = 0;
		
		for(TLineaVentaProducto p : productosLeidos)
		{
			if(p.getIdProducto() == lineaVentaProducto.getIdProducto())
			{
				encontrado = true;
				if(p.getCantidad() < lineaVentaProducto.getCantidad())
					excedeCantidad = true;
				else
					cantidadResultante = p.getCantidad() - lineaVentaProducto.getCantidad();
			}		
		}
		
		if(!encontrado)
		{
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.DEVOLVER_VENTA_PRODUCTO_NO_EN_LA_VENTA));
		}
		if(excedeCantidad)
		{
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.DEVOLVER_VENTA_CANTIDAD_EXCEDIDA));
		}
		
		//Modificar stock
		productoDAO.modificarStock(lineaVentaProducto.getIdProducto(), lineaVentaProducto.getCantidad(), false);
		
		ventaDAO.devolverVenta(lineaVentaProducto);
		//Modificar precio de la venta
		TVenta venta = ventaDAO.mostrarVenta(lineaVentaProducto.getIdVenta());
		
		TProducto producto = productoDAO.mostrarProducto(lineaVentaProducto.getIdProducto());
		
		venta.setPrecioTotal(cantidadResultante * producto.getPrecio());
		
		ventaDAO.modificarVenta(venta);
		


		transaction.commit();

		return lineaVentaProducto.getIdProducto();
	}

}
