package integracion.producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.producto.TProducto;
import negocio.venta.TLineaVentaProducto;

public class ProductoDAOImp implements ProductoDAO {

	@Override
	public int altaProducto(TProducto producto) {
		Transaction t = TransactionManager.getInstance().getTransaction();
		Connection c = (Connection) t.getResource();
		int id = -1;

		try {
			String altaProducto = "INSERT INTO PRODUCTO(NOMBRE, STOCK, PRECIO, ID_MARCA, ACTIVO) VALUES (?, ?, ?, ?, ?);";
			PreparedStatement ps = c.prepareStatement(altaProducto, PreparedStatement.RETURN_GENERATED_KEYS);

			ps.setString(1, producto.getNombre());
			ps.setInt(2, producto.getStock());
			ps.setDouble(3, producto.getPrecio());
			ps.setInt(4, producto.getIdMarca());
			ps.setBoolean(5, true);

			ps.execute();

			ResultSet rs = ps.getGeneratedKeys();

			if (rs.next()) {
				id = rs.getInt(1);
			}

			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return id;
	}

	@Override
	public int bajaProducto(int idProducto) {
		Transaction t = TransactionManager.getInstance().getTransaction(); 
		Connection c = (Connection) t.getResource(); 
		int ret = -1; 
		
		try {
			String bajaProducto = "UPDATE PRODUCTO SET ACTIVO = 0 WHERE ID =?";
			PreparedStatement ps = c.prepareStatement(bajaProducto);
			ps.setInt(1, idProducto);
			ps.executeUpdate();
			ret = idProducto;
			ps.close(); 
		} catch (Exception e) {
			ret =-1; 
			System.out.println(e.getMessage());
		}
		
		return ret; 
	}

	@Override
	public int modificarProducto(TProducto producto) {
		String s = "UPDATE producto SET nombre = ?, stock = ?, precio = ?, id_marca=?, activo = ? WHERE id = ?";
		int res;
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try{
			PreparedStatement ps = connection.prepareStatement(s);
			
			ps.setString(1, producto.getNombre());
			ps.setInt(2, producto.getStock());
			ps.setDouble(3, producto.getPrecio());
			ps.setInt(4, producto.getIdMarca());
			ps.setBoolean(5, producto.isActivo());
			ps.setInt(6, producto.getIdProducto());
			ps.executeUpdate();
			ps.close();
			
		}catch(SQLException e){
			res = -1;
			System.out.println(e.getMessage());
		}
		res = producto.getIdProducto();
		return res;
	}

	@Override
	public TProducto mostrarProducto(int idProducto) {
		TProducto res = null;
		String s = "SELECT * FROM producto WHERE id=? FOR UPDATE";
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try{
			PreparedStatement ps = connection.prepareStatement(s);
			ps.setInt(1, idProducto);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				res = new TProducto(rs.getInt("ID"), rs.getString("nombre"), rs.getInt("stock"), rs.getDouble("precio"), rs.getInt("id_marca"), rs.getBoolean("ACTIVO"));
			}
			ps.close();
			rs.close();
		}catch(SQLException e){
			System.out.println(e.getMessage());
		}
		
		  
		
		return res;
	}

	@Override
	public List<TProducto> listarProductos() {
		String sqlStat = "SELECT * FROM producto FOR UPDATE";
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		List<TProducto> productosLeidos = new ArrayList<>();

		try {
			Connection connection = (Connection) transaction.getResource();
			PreparedStatement ps = connection.prepareStatement(sqlStat);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				int idLeido = rs.getInt("id");
				String nombreLeido = rs.getString("nombre");
				Double precioLeido = rs.getDouble("precio");
				int cantidadLeido = rs.getInt("stock"); // FALLA AQUI
				int idMarcaLeido = rs.getInt("id_marca");
				boolean activo = rs.getBoolean("activo");

				TProducto productoLeido = new TProducto(idLeido, nombreLeido, precioLeido, cantidadLeido, idMarcaLeido, activo);
				productosLeidos.add(productoLeido);
			}

			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		// ordena la lista en función de los IDs de los productos, de manera
		// ascendente
		productosLeidos
				.sort((producto1, producto2) -> Integer.compare(producto1.getIdProducto(), producto2.getIdProducto()));
		return productosLeidos;
	}

	@Override
	public List<TProducto> listarProductosPorMarca(int idMarca) {
		String sqlStat = "SELECT * FROM producto WHERE id_marca=? FOR UPDATE";

		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		List<TProducto> productos = new ArrayList<>();

		try {
			PreparedStatement ps = connection.prepareStatement(sqlStat);
			ps.setInt(1, idMarca);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				TProducto p = new TProducto(rs.getInt("id"), rs.getString("nombre"), rs.getDouble("precio"),
						rs.getInt("stock"), rs.getInt("id_marca"), rs.getBoolean("activo"));
				productos.add(p);
			}

			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return productos;
	}

	public List<TProducto> listarProductosPorProveedor(int idProveedor) {
		String sqlStat = "SELECT p.id, p.nombre, p.stock, p.precio, p.id_marca, p.activo FROM producto p JOIN lineaproveedorproducto l ON "
				+ "p.id = l.id_producto WHERE l.id_proveedor = ? FOR UPDATE";

		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		List<TProducto> productos = new ArrayList<>();

		try {
			PreparedStatement ps = connection.prepareStatement(sqlStat);
			ps.setInt(1, idProveedor);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				TProducto p = new TProducto(rs.getInt("ID"), rs.getString("NOMBRE"),rs.getDouble("PRECIO"),
						rs.getInt("STOCK"), rs.getInt("ID_MARCA"), rs.getBoolean("ACTIVO"));
				productos.add(p);
			}

			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return productos;
	}

	@Override
	public int modificarStock(int idProducto, int cantidad, boolean restar) {
		String query = "UPDATE Producto SET stock = stock - ? WHERE id = ?";
	
		int result = -1;

		try {
			if(!restar)
				query = "UPDATE Producto SET stock = stock + ? WHERE id = ?";
			
			Transaction transaction = TransactionManager.getInstance().createTransaction();
			Connection connection = (Connection) transaction.getResource();
			PreparedStatement ps = connection.prepareStatement(query, java.sql.Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, cantidad);
			ps.setInt(2, idProducto);
			result = ps.executeUpdate();

			ps.close();
		} catch (SQLException ex) {
			ex.printStackTrace();
		}

		return result;
	}

	@Override
	public List<TProducto> mostrarProductosPorVenta(int idVenta) {
		String query = "SELECT p.id, p.nombre, p.stock, p.precio, p.id_marca, p.activo FROM producto p JOIN lineaproductoventa l ON p.id = l.id_venta WHERE l.id_venta = ?";
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		List<TProducto> productos = new ArrayList<>();

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, idVenta);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				TProducto p = new TProducto(rs.getInt("ID"), rs.getString("NOMBRE"), rs.getDouble("PRECIO"),
						rs.getInt("stock"), rs.getInt("ID_MARCA"), rs.getBoolean("ACTIVO"));
				productos.add(p);
			}

			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return productos;
	}

	@Override
	public int desvincularProductoVenta(int idVenta, int idProducto, int cantidad) {
		String queryActualizarStock = "UPDATE producto SET stock = stock + ? WHERE id = ?";
		  
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		int id = -1;

		try {
			PreparedStatement ps = connection.prepareStatement(queryActualizarStock);
			ps.setInt(1, cantidad);
			ps.setInt(2, idProducto);
			ps.execute();


			String queryEliminar = "DELETE FROM lineaventaproducto WHERE id_venta = ? AND id_producto = ? FOR UPDATE";
			PreparedStatement ps2 = connection.prepareStatement(queryEliminar);
			ps2.setInt(1, idVenta);
			ps2.setInt(2, idProducto);
			ps2.execute();
			ResultSet rs = ps2.getGeneratedKeys();
			
			if(rs.next()){
				id = rs.getInt(1);
			}
			ps.close();
			ps2.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return id;
	}

	@Override
	public List<TLineaVentaProducto> mostrarProductosPorVentaLinea(int idVenta) {
		String query = "SELECT * FROM lineaproductoventa WHERE id_venta = ? FOR UPDATE";
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		List<TLineaVentaProducto> productos = new ArrayList<>();

		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, idVenta);
			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				TLineaVentaProducto p = new TLineaVentaProducto(rs.getInt("id_venta"), rs.getInt("id_producto"), rs.getInt("CANTIDAD"));
				productos.add(p);
			}

			
			rs.close();
			ps.close();

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return productos;
	}

}
