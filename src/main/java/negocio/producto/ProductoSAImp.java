package negocio.producto;

import java.util.ArrayList;
import java.util.List;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.marca.MarcaDAO;
import integracion.producto.ProductoDAO;
import integracion.proveedor.ProveedorDAO;
import integracion.query.FactoriaQuery;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import integracion.venta.VentaDAO;
import negocio.marca.TMarca;
import negocio.proveedor.TProveedor;
import negocio.venta.TLineaVentaProducto;
import negocio.venta.TVenta;
import presentacion.controller.Evento;

public class ProductoSAImp implements ProductoSA{

	@Override
	public int altaProducto(TProducto producto) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();
		TMarca marca = daoMarca.mostrarMarca(producto.getIdMarca());
		
		if(marca==null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_NO_EXISTE));
		}
		
		if(!marca.isActivo()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_INACTIVA));
		}
		int id = -1;   
		
		if (producto.getNombre() == null || producto.getNombre().isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_NOMBRE_VACIO));
		}
		
		if (producto.getStock() <= 0){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_STOCK_NEGATIVO));
		}	
		else if (producto.getPrecio() <= 0) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_PRECIO_NEGATIVO));
		}
		
		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		
		id = daoProducto.altaProducto(producto);
		transaction.commit();
		
		return id;
	}

	@Override
	public int bajaProducto(int idProducto) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		
		int res = 0;
		TProducto productoLeido = productoDAO.mostrarProducto(idProducto);
		
		if (productoLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_NO_EXISTE));
		} else if (!productoLeido.isActivo()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_YA_INACTIVO));
		}
		
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		List<TProveedor> proveedoresVinculados = proveedorDAO.listarProveedoresPorProducto(idProducto);
		
		if (!proveedoresVinculados.isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_VINCULACION_PROVEEDOR_ACTIVA));
		}
		
		res = productoDAO.bajaProducto(idProducto);
		transaction.commit();
		
		return res;
	}

	@Override
	public int modificarProducto(TProducto producto) throws Exception {
		int res = -2;
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();
		
		if(producto.getNombre() == null || producto.getNombre().isEmpty()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_NOMBRE_VACIO));
		}
		
		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		TProducto productoLeido = daoProducto.mostrarProducto(producto.getIdProducto());
		
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();
		TMarca marca = daoMarca.mostrarMarca(producto.getIdMarca());
		if(productoLeido== null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_NO_EXISTE));
		}
		
		if (productoLeido.isActivo() && !producto.isActivo()) {
    		transaction.rollback();
	      	throw new Exception(String.valueOf(Evento.PRODUCTO_MODIFICAR_NO_ACTIVO));
    	}
		
		if(marca==null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_NO_EXISTE));
		}
		if(!marca.isActivo()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_INACTIVA));
		}
		
		if (producto.getStock() <= 0){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_STOCK_NEGATIVO));
		} 
		
		if (producto.getPrecio() <= 0){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PRODUCTO_PRECIO_NEGATIVO));
		}
			
		
		res = daoProducto.modificarProducto(producto);
		transaction.commit();
		
		return res;
	}

	@Override
	public TProducto mostrarProducto(int idProducto) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		TProducto res = daoProducto.mostrarProducto(idProducto);
		
		if (res != null) {
			transaction.commit();
		}
		else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MOSTRAR_PRODUCTO_NO_EXISTE));
		}
		return res;
	}

	@Override
	public List<TProducto> listarProductos() throws Exception {
		List<TProducto> listaProductos = null;

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		transaction.start();

		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		listaProductos = daoProducto.listarProductos();

		if (listaProductos != null) {
			transaction.commit();
		} else {
			transaction.rollback();
		}

		return listaProductos;
	}

	@SuppressWarnings("unused")
	@Override
	public List<TProducto> mostrarProductosPorMarca(int idMarca) throws Exception {
		List<TProducto> listaProductos = null;

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		transaction.start();

		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();
		TMarca marcaLeida = daoMarca.mostrarMarca(idMarca);
		if (marcaLeida == null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_MARCA_NO_EXISTE));
		}
		
		if (!marcaLeida.isActivo()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_MARCA_INACTIVA));
		}
		
		listaProductos = daoProducto.listarProductosPorMarca(idMarca);

		List<Integer> listaIds = new ArrayList<>();

		for (TProducto producto : listaProductos) {
			listaIds.add(producto.getIdProducto());
		}

		List<TProducto> listaProductosMarca = new ArrayList<>();

		for (int id : listaIds) {
			listaProductosMarca.add(daoProducto.mostrarProducto(id));
		}

		if (listaProductosMarca != null) {
			transaction.commit();
		} else {
			transaction.rollback();
		}

		return listaProductosMarca;
	}


	@SuppressWarnings("unused")
	@Override
	public List<TProducto> mostrarProductosPorVenta(int idVenta) throws Exception {
		List<TProducto> listaProductos = null;

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		transaction.start();

		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		VentaDAO daoVenta = FactoriaDAO.getInstancia().crearVentaDAO();
		TVenta ventaLeida = daoVenta.mostrarVenta(idVenta);
		if (ventaLeida == null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE));
		}
		
		
		listaProductos = daoProducto.mostrarProductosPorVenta(idVenta);

		List<Integer> listaIds = new ArrayList<>();

		for (TProducto producto : listaProductos) {
			listaIds.add(producto.getIdProducto());
		}

		List<TProducto> listaProductosVenta = new ArrayList<>();

		for (int id : listaIds) {
			listaProductosVenta.add(daoProducto.mostrarProducto(id));
		}

		if (listaProductosVenta != null) {
			transaction.commit();
		} else {
			transaction.rollback();
		}

		return listaProductosVenta;
	}
	public List<TLineaVentaProducto> mostrarProductosPorVentaDevolver(int idVenta) throws Exception {
		List<TLineaVentaProducto> listaProductos = null;

		Transaction transaction = TransactionManager.getInstance().createTransaction();
		transaction.start();

		ProductoDAO daoProducto = FactoriaDAO.getInstancia().creaProductoDAO();
		VentaDAO daoVenta = FactoriaDAO.getInstancia().crearVentaDAO();
		TVenta ventaLeida = daoVenta.mostrarVenta(idVenta);
		if (ventaLeida == null){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE_DEVOLVER));
		}
		
		listaProductos = daoProducto.mostrarProductosPorVentaLinea(idVenta);
		
		if(listaProductos.isEmpty()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS_DEVOLVER));
		}

		transaction.commit();

		return listaProductos;
	}



	@Override
	public List<TProducto> mostrarProductosPorProveedor(int idProveedor) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if  (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		TProveedor provLeido = proveedorDAO.mostrarProveedor(idProveedor);
		if (provLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_NO_EXISTE));
		}
		if (!provLeido.isActivo()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_INACTIVO));
		}
		
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		List<TProducto> productosPorProveedor = productoDAO.listarProductosPorProveedor(idProveedor);
		transaction.commit();
		
		return productosPorProveedor;
	}

	@Override
	public TProducto productoMasVendido() throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if  (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		TProducto productoMasVendido = (TProducto) FactoriaQuery.getInstancia().createQuery("productoMasVendido").execute(null);
		transaction.commit();
		
		return productoMasVendido;
	}

}
