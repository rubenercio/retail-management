package negocio.lineaproveedorproducto;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.lineaProveedorProducto.LineaProveedorProductoDAO;
import integracion.producto.ProductoDAO;
import integracion.proveedor.ProveedorDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.producto.TProducto;
import negocio.proveedor.TProveedor;
import presentacion.controller.Evento;

public class LineaProveedorProductoSAImp implements LineaProveedorProductoSA {

	@Override
	public int vincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto) throws Exception {
		int id = -1;
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();
		ProveedorDAO proveedorDAO = FactoriaDAO.getInstancia().crearProveedorDAO();
		LineaProveedorProductoDAO lineaProveedorProductoDAO = FactoriaDAO.getInstancia().crearLineaProveedorProductoDAO();
		
		TProducto productoLeido = productoDAO.mostrarProducto(lineaProveedorProducto.getIdProducto());
		
		if (productoLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VINCULAR_PROV_PROD_PRODUCTO_NO_EXISTE));
		} else if (!productoLeido.isActivo()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VINCULAR_PROV_PROD_PRODUCTO_NO_ACTIVO));
		}
		TProveedor proveedorLeido = proveedorDAO.mostrarProveedor(lineaProveedorProducto.getIdProveedor());
		if (proveedorLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VINCULAR_PROV_PROD_PROVEEDOR_NO_EXISTE));
		} else if (!proveedorLeido.isActivo()){
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VINCULAR_PROV_PROD_PROVEEDOR_NO_ACTIVO));
		}
		
		TLineaProveedorProducto lineaProveedorProductoLeido = lineaProveedorProductoDAO.mostrarLineaProveedorProducto(lineaProveedorProducto.getIdProducto(), lineaProveedorProducto.getIdProveedor());
		if (lineaProveedorProductoLeido == null) {
			id = lineaProveedorProductoDAO.vincularProveedorProducto(lineaProveedorProducto);
			transaction.commit();
		} else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.VINCULAR_PROVEEDOR_PRODUCTO_YA_EXISTE));
		}
		
		return id;
	}

	@Override
	public int desvincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto) throws Exception {
		int res = -1;
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		LineaProveedorProductoDAO lineaProveedorProductoDAO = FactoriaDAO.getInstancia().crearLineaProveedorProductoDAO();
		TLineaProveedorProducto lineaProveedorProductoLeido  = lineaProveedorProductoDAO.mostrarLineaProveedorProducto(lineaProveedorProducto.getIdProducto(), lineaProveedorProducto.getIdProveedor());
		
		if (lineaProveedorProductoLeido == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.DESVINCULAR_PROVEEDOR_PRODUCTO_NO_EXISTE));
		}
		
		res = lineaProveedorProductoDAO.desvincularProveedorProducto(lineaProveedorProductoLeido.getId());
		transaction.commit();
		
		return res;
	}
	
}
