package negocio.proveedor;

import java.util.List;
import integracion.factoriaDAO.FactoriaDAO;
import integracion.producto.ProductoDAO;
import integracion.proveedor.ProveedorDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.producto.TProducto;
import presentacion.controller.Evento;

public class ProveedorSAImp implements ProveedorSA{

	@Override
	public int altaProveedor(TProveedor proveedor) throws Exception {
		int idProveedor = -1;
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProveedorDAO daoProveedor = FactoriaDAO.getInstancia().crearProveedorDAO();
		
		if(proveedor.getNif() == null || proveedor.getNif().isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_ALTA_FORMATO_NIF_ERRONEO));
		}
		TProveedor nifProv = daoProveedor.mostrarProvNif(proveedor.getNif());
		if(nifProv == null){
			idProveedor = daoProveedor.altaProveedor(proveedor);
			transaction.commit();
		}
		else{
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_ALTA_NIF_REPETIDO));
		}
		
		return idProveedor;
	}

	@Override
	public int bajaProveedor(int idProveedor) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();

		int res;
		TProveedor proveedorLeido = proveedorDAO.mostrarProveedor(idProveedor);

		if (proveedorLeido == null) {
			res = -1;
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_BAJA_NO_EXISTE));
		}
		if (!proveedorLeido.isActivo()) {
			res = -2;
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_BAJA_NO_ACTIVO));
		}
		
		List<TProducto> prodsVinculados = productoDAO.listarProductosPorProveedor(idProveedor);
		if (!prodsVinculados.isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_BAJA_CON_PRODUCTOS));
		}

		res = proveedorDAO.bajaProveedor(idProveedor);
		transaction.commit();

		return res;
	}
	@Override
	public int modificarProveedor(TProveedor proveedor) throws Exception {
		int res = -2;
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();
		
		if (proveedor.getNombre() == null || proveedor.getNombre().isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_MODIFICAR_FORMATO_ERRONEO));
		}
		
		ProveedorDAO daoProveedor = FactoriaDAO.getInstancia().crearProveedorDAO();
		TProveedor proveedorLeido = daoProveedor.mostrarProveedor(proveedor.getId());
		
		if (proveedorLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_MODIFICAR_NO_EXISTE));
		}
		
		if (proveedorLeido.isActivo() && !proveedor.isActivo()) {
    		transaction.rollback();
	      	throw new Exception(String.valueOf(Evento.PROVEEDOR_MODIFICAR_NO_ACTIVO));
    	}
		
		res = daoProveedor.modificarProveedor(proveedor);
		transaction.commit();
		
		return res;
	}

	@Override
	public TProveedor mostrarProveedor(int idProveedor) throws Exception {
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		TProveedor proveedorLeido = null;
		proveedorLeido = proveedorDAO.mostrarProveedor(idProveedor);
		
		if (proveedorLeido != null) {
			transaction.commit();
		} else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.PROVEEDOR_MOSTRAR_NO_EXISTE));
		}
		return proveedorLeido;
	}

	@Override
	public List<TProveedor> listarProveedores() throws Exception {
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		List<TProveedor> proveedoresLeidos = proveedorDAO.listarProveedores();
		transaction.commit();
		
		return proveedoresLeidos;
	}

	@Override
	public List<TProveedor> listarProveedoresPorProducto(int idProducto) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if  (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		TProducto prodLeido = productoDAO.mostrarProducto(idProducto);
		if (prodLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.LISTAR_PROVEEDORES_POR_PRODUCTO_PRODUCTO_NO_EXISTE));
		}
		
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		List<TProveedor> proveedoresPorProducto = proveedorDAO.listarProveedoresPorProducto(idProducto);
		transaction.commit();
		
		return proveedoresPorProducto;
	}
}
