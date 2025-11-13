package negocio.marca;

import java.util.List;

import integracion.factoriaDAO.FactoriaDAO;
import integracion.marca.MarcaDAO;
import integracion.producto.ProductoDAO;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.producto.TProducto;
import presentacion.controller.Evento;

public class MarcaSAImp implements MarcaSA {

	@Override
	public int altaMarca(TMarca tMarca) throws Exception {
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		if (tMarca.getNombre() == null || tMarca.getNombre().isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_FORMATO_NOMBRE_ERRONEO));
		}
		
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();

		
		TMarca res = daoMarca.mostrarMarcaPorNombre(tMarca.getNombre());
		int id = -1;
		if(res == null){
			id = daoMarca.altaMarca(tMarca);
			transaction.commit();
		} else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_CON_MISMO_NOMBRE));
		}
		
		return id;
	}
	
	@Override
	public int bajaMarca(int idMarca) throws Exception {
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		MarcaDAO marcaDAO = FactoriaDAO.getInstancia().crearMarcaDAO();
		ProductoDAO productoDAO = FactoriaDAO.getInstancia().creaProductoDAO();

		int res;
		TMarca marcaLeida = marcaDAO.mostrarMarca(idMarca);

		if (marcaLeida == null) {
			res = -1;
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_NO_EXISTE));
		}
		if (!marcaLeida.isActivo()) {
			res = -2;
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_YA_INACTIVA));
		}
		List<TProducto> prods = productoDAO.listarProductosPorMarca(idMarca);
		for (TProducto prod : prods) {
			if (prod.isActivo()) {
				transaction.rollback();
				throw new Exception(String.valueOf(Evento.MARCA_CON_PRODUCTOS_ACTIVOS));
			}
		}

		res = marcaDAO.bajaMarca(idMarca);
		transaction.commit();

		return res;
	}

	@Override
	public TMarca mostrarMarca(int idMarca) throws Exception {
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();
		TMarca res = daoMarca.mostrarMarca(idMarca);
		
		if (res != null) {
			transaction.commit();
		}
		else {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_NO_EXISTE));
		}
		
		return res;
	}

	@Override
	public int modificarMarca(TMarca tMarca) throws Exception {
		int res = -2;
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		if (transaction == null) {
			transaction = TransactionManager.getInstance().getTransaction();
		}
		transaction.start();
		
		if (tMarca.getNombre() == null || tMarca.getNombre().isEmpty()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_FORMATO_NOMBRE_ERRONEO));
		}
		
		MarcaDAO daoMarca = FactoriaDAO.getInstancia().crearMarcaDAO();
		TMarca marcaLeida = daoMarca.mostrarMarca(tMarca.getId());
		if (marcaLeida == null) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_NO_EXISTE));
		}
		
	  	if (marcaLeida.isActivo() && !tMarca.isActivo()) {
    		transaction.rollback();
	      	throw new Exception(String.valueOf(Evento.MARCA_MODIFICAR_NO_ACTIVO));
    	}
    	
		
		TMarca marcaLeidaNombre = daoMarca.mostrarMarcaPorNombre(tMarca.getNombre());
		if (marcaLeidaNombre != null && marcaLeidaNombre.getId() != tMarca.getId()) {
			transaction.rollback();
			throw new Exception(String.valueOf(Evento.MARCA_CON_MISMO_NOMBRE));
		}
		
		res = daoMarca.modificarMarca(tMarca);
		transaction.commit();
		
		return res;
	}

	@Override
	public List<TMarca> listarMarca() throws Exception {
		MarcaDAO marcaDAO = FactoriaDAO.getInstancia().crearMarcaDAO();
		
		Transaction transaction = TransactionManager.getInstance().createTransaction();
		
		if (transaction == null)
			transaction = TransactionManager.getInstance().getTransaction();
		transaction.start();
		
		List<TMarca> marcas = null;
		marcas = marcaDAO.listarMarcas();
		transaction.commit();
		
		return marcas;   
	}

	

}
