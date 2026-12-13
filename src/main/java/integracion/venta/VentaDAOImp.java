package integracion.venta;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.venta.TVenta;
import negocio.venta.TLineaVentaProducto;

public class VentaDAOImp implements VentaDAO {
	@Override
	public int crearVenta(TVenta venta) throws SQLException {
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    String query = "INSERT INTO venta(fecha, precio_total, id_empleado, id_cliente) VALUES(?,?,?,?)";
	    int id = -1;

	    try {
	        PreparedStatement ps = connection.prepareStatement(query, java.sql.Statement.RETURN_GENERATED_KEYS);
	        ps.setDate(1, new java.sql.Date(System.currentTimeMillis())); // Fecha actual
	        ps.setDouble(2, 0.0);
	        ps.setInt(3, venta.getIdEmpleado());
	        ps.setInt(4, venta.getIdCliente());

	        ps.executeUpdate();

	        ResultSet ret = ps.getGeneratedKeys();
	        if (ret.next()) {
	            id = ret.getInt(1);
	        }

	        ps.close();
	        ret.close();
	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	        transaction.rollback();
	    }

	    return id;
	}

	

	@Override
	public int cerrarVenta(TLineaVentaProducto lineaVenta) throws SQLException {
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    String queryInsertLinea = "INSERT INTO lineaproductoventa(id_venta, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
	    int result = -1;

	    try {
	        PreparedStatement psInsert = connection.prepareStatement(queryInsertLinea);
	        psInsert.setInt(1, lineaVenta.getIdVenta());
	        psInsert.setInt(2, lineaVenta.getIdProducto());
	        psInsert.setInt(3, lineaVenta.getCantidad());
	        psInsert.setDouble(4, lineaVenta.getPrecioUnitario());

	        int rowsAffected = psInsert.executeUpdate();
	        
	        // Verificar si la inserción fue exitosa
	        if (rowsAffected > 0) {
	            result = 1;
	        }

	        psInsert.close();
	    } catch (SQLException e) {
	        System.out.println("Error en cerrarVenta: " + e.getMessage());
	        transaction.rollback();
	    }

	    return result;
	}



	@Override
	public TVenta mostrarVenta(int id) throws SQLException {
		
	    String s = "SELECT * FROM venta WHERE id = ? FOR UPDATE";
	    TVenta res = null;

	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    try {
	        PreparedStatement ps = connection.prepareStatement(s);
	        ps.setInt(1, id); 

	        ResultSet rs = ps.executeQuery();
	        if (rs.next()) {
	            // Crear el objeto TVenta con los datos obtenidos de la consulta
	            res = new TVenta(rs.getDate("fecha"));
	            res.setId(rs.getInt("id"));
	            res.setPrecioTotal(rs.getDouble("precio_total"));
	            res.setIdEmpleado(rs.getInt("id_empleado"));
	            res.setIdCliente(rs.getInt("id_cliente"));
	        }
	     
	        rs.close();
	        ps.close();
	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	        throw e;  
	    }

	    return res;
	}


	@Override
	public List<TVenta> listarVentas() throws SQLException {
		String query = "SELECT * FROM venta FOR UPDATE";
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		List<TVenta> ventas = new ArrayList<TVenta>();
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				TVenta v = new TVenta(rs.getInt("id"), rs.getDate("fecha"), rs.getDouble("precio_total"), 
						rs.getInt("id_empleado"), rs.getInt("id_cliente"));
				ventas.add(v);
			}
			rs.close();
			ps.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return ventas;
	}
	
	@Override
	public List<TVenta> listarVentasPorEmpleado(int idEmpleado) {
	    List<TVenta> ventas = new ArrayList<>();

	    TransactionManager transactionManager = TransactionManager.getInstance();
	    Connection connection = (Connection) transactionManager.createTransaction().getResource();

	    String query = "SELECT id AS venta_id, fecha, precio_total, id_empleado, id_cliente " +
	                   "FROM VENTA WHERE id_empleado = ? FOR UPDATE";

	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, idEmpleado);
	        
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                TVenta tVenta = new TVenta(
	                    rs.getInt("venta_id"),
	                    rs.getDate("fecha"),
	                    rs.getDouble("precio_total"),
	                    rs.getInt("id_empleado"),
	                    rs.getInt("id_cliente")
	                );
	                ventas.add(tVenta);
	            }
	        }
	    } catch (SQLException e) {    
	        System.out.println("Error al listar ventas por empleado: " + e.getMessage());
	    }
	    return ventas;
	}




	@Override
	public List<TVenta> listarVentasPorCliente(int idCliente) throws SQLException {
	    String query = "SELECT id, fecha, precio_total, id_empleado, id_cliente "
	    		+ "FROM VENTA WHERE id_cliente = ? FOR UPDATE";
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    List<TVenta> ventas = new ArrayList<>();

	    try (PreparedStatement ps = connection.prepareStatement(query)) {
	        ps.setInt(1, idCliente);
	        
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                TVenta v = new TVenta(
	                    rs.getInt("id"),
	                    rs.getDate("fecha"),
	                    rs.getDouble("precio_total"),
	                    rs.getInt("id_empleado"),
	                    rs.getInt("id_cliente")
	                );
	                ventas.add(v);
	            }
	        }
	    } catch (SQLException e) {
	        System.out.println("Error al listar ventas por cliente: " + e.getMessage());
	    }

	    return ventas;
	}

	@Override
	public int devolverVenta(TLineaVentaProducto lineaVentaProducto) throws SQLException {
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    String query = "UPDATE lineaproductoventa SET cantidad = cantidad - ? WHERE id_venta = ? AND id_producto = ?";
	    int result = -1;

	    try {
	        PreparedStatement ps = connection.prepareStatement(query);
	        ps.setInt(1, lineaVentaProducto.getCantidad());
	        ps.setInt(2, lineaVentaProducto.getIdVenta());
	        ps.setInt(3, lineaVentaProducto.getIdProducto());

	        int rowsAffected = ps.executeUpdate();
	        
	        if (rowsAffected > 0) {
	            result = 1;
	        }

	        ps.close();
	    } catch (SQLException e) {
	        System.out.println("Error en devolverVenta: " + e.getMessage());
	        transaction.rollback();
	    }

	    return result;
	}

	
	@Override
	public int modificarVenta(TVenta venta) throws SQLException {
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    String query = "UPDATE venta SET fecha = ?, precio_total = ?, id_empleado = ?, id_cliente = ? WHERE id = ?";
	    int id = -1;
	    try {
	        PreparedStatement ps = connection.prepareStatement(query);
	        ps.setDate(1, (Date) venta.getFecha());
	        ps.setDouble(2, venta.getPrecioTotal());
	        ps.setInt(3, venta.getIdEmpleado());
	        ps.setInt(4, venta.getIdCliente());
	        ps.setInt(5, venta.getId());

	        int rowsAffected = ps.executeUpdate();
	        
	        if (rowsAffected > 0) {
	            id = venta.getId();
	        }

	        ps.close();
	    } catch (SQLException e) {
	        System.out.println(e.getMessage());
	        transaction.rollback();
	    }
	    return id;
	}



	@Override
	public List<TLineaVentaProducto> listarLineasVentaProducto(int idVenta) throws SQLException {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();

	    String query = "SELECT * FROM lineaproductoventa WHERE id_venta = ?";
	    
	    List<TLineaVentaProducto> lineasVentaProducto = new ArrayList<>();
	    
	    try {
	    	PreparedStatement ps = connection.prepareStatement(query);
	    	ps.setInt(1, idVenta);
	    	
	    	ResultSet rs =ps.executeQuery();
	    	
	    	while (rs.next()) {
	    		TLineaVentaProducto lvp = new TLineaVentaProducto(rs.getInt("id_producto"),  
	    						rs.getInt("id_venta"), rs.getInt("cantidad"), rs.getDouble("precio_unitario"));

	    		lineasVentaProducto.add(lvp);
			}

			rs.close();
			ps.close();
	    	
	    } catch (SQLException e) {
	    	System.out.println(e.getMessage());
	    }
	    
		return lineasVentaProducto;
	}

}
