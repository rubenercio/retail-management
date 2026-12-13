package integracion.proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.proveedor.TProveedor;

public class ProveedorDAOImp implements ProveedorDAO {
	
	@Override
	public int altaProveedor(TProveedor proveedor) {
		Integer idProv = -1;
		Connection conexion;
		PreparedStatement pStatement;
		ResultSet rs;
		try {
			conexion = (Connection) TransactionManager.getInstance().getTransaction().getResource();
			pStatement = conexion.prepareStatement("INSERT INTO proveedor (nif,nombre,contacto,activo) VALUES (?, ?, ?, ?)", 
					PreparedStatement.RETURN_GENERATED_KEYS);
			pStatement.setString(1, proveedor.getNif());
			pStatement.setString(2, proveedor.getNombre());
			pStatement.setString(3,proveedor.getContacto());
			pStatement.setBoolean(4, true);
			
			pStatement.executeUpdate();
			rs = pStatement.getGeneratedKeys();
			if (rs.next()) {
				idProv = rs.getInt(1);
			}
			pStatement.close();
			rs.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		
		return idProv;
	}
	
	public TProveedor mostrarProvNif(String nif) {
		String sqlStat = "SELECT * FROM proveedor WHERE nif = ? for update";
		Connection conexion;
		PreparedStatement pStatement;
		ResultSet rs;
		TProveedor provLeido = null;
		conexion = (Connection) TransactionManager.getInstance().getTransaction().getResource();
		
		try {
			pStatement = conexion.prepareStatement(sqlStat);
			pStatement.setString(1, nif);
			
			rs = pStatement.executeQuery();
			
			if (rs.next()) {
				int idLeido = rs.getInt("id");
				String nifLeido = rs.getString("nif");
				String nombreLeido = rs.getString("nombre");
				String contactoLeido = rs.getString("contacto");
				boolean activo = rs.getBoolean("activo");
				
				provLeido = new TProveedor(idLeido, nifLeido, nombreLeido, contactoLeido, activo);
				
			}
			
			pStatement.close();
			rs.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return provLeido;
	}
	
	@Override
	public int bajaProveedor(int idProveedor) {
		String sqlStat = "UPDATE proveedor SET activo = false WHERE id = ?";
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		int r = -1;
		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat, java.sql.Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, idProveedor);
			ps.executeUpdate();
			ps.close();
			r = idProveedor;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return r;
	}
	
	@Override
	public int modificarProveedor(TProveedor proveedor) {
		String s = "UPDATE proveedor SET nif = ?, nombre = ?, contacto = ?, activo = ? WHERE id = ?";
		int res;
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		try {
			PreparedStatement ps = connection.prepareStatement(s);
			ps.setString(1, proveedor.getNif());
			ps.setString(2, proveedor.getNombre());
			ps.setString(3, proveedor.getContacto());
			ps.setBoolean(4, proveedor.isActivo());
			ps.setInt(5, proveedor.getId());
			ps.executeUpdate();
			ps.close();
		} catch (Exception e) {
			res = -1;
			System.out.println(e.getMessage());
		}
		res = proveedor.getId();
		return res;
	}
	
	@Override
	public TProveedor mostrarProveedor(int idProveedor) {
		String sqlStat = "SELECT * FROM proveedor WHERE id = ?";
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		TProveedor proveedorLeido = null;
		
		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat);
			ps.setInt(1, idProveedor);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				int id = rs.getInt("id");
				String nif = rs.getString("nif");
				String nombre = rs.getString("nombre");
				String contacto = rs.getString("contacto");
				boolean activo = rs.getBoolean("activo");
				
				proveedorLeido = new TProveedor(id, nif, nombre, contacto, activo);
			}
			ps.close();
			rs.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return proveedorLeido;
	}
	
	@Override
	public List<TProveedor> listarProveedores() {
		String sqlStat = "SELECT * FROM proveedor FOR UPDATE";
		
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		
		List<TProveedor> proveedoresLeidos = new ArrayList<>();
		
		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {
				int id = rs.getInt("id");
				String nif = rs.getString("nif");
				String nombre = rs.getString("nombre");
				String contacto = rs.getString("contacto");
				boolean activo = rs.getBoolean("activo");
				
				TProveedor proveedorLeido = new TProveedor(id, nif, nombre, contacto, activo);
				
				proveedoresLeidos.add(proveedorLeido);
			}
			ps.close();
			rs.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return proveedoresLeidos;
	}

	@Override
	public List<TProveedor> listarProveedoresPorProducto(int idProducto) {
		String sqlStat = "SELECT p.id, p.nombre, p.nif, p.contacto, p.activo FROM proveedor p JOIN lineaproveedorproducto l "
				+ "ON p.id = l.id_proveedor WHERE l.id_producto = ? FOR UPDATE";
		
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		
		List<TProveedor> proveedoresLeidos = new ArrayList<>();
		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat);
			ps.setInt(1, idProducto);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String nif = rs.getString("nif");
				String nombre = rs.getString("nombre");
				String contacto = rs.getString("contacto");
				boolean activo = rs.getBoolean("activo");
				
				TProveedor proveedorLeido = new TProveedor(id, nif, nombre, contacto, activo);
				
				proveedoresLeidos.add(proveedorLeido);
			}
			rs.close();
			ps.close();
		} catch (Exception e) {
			System.err.println("Error listar proveedores por producto: " + e.getMessage());
		}
		return proveedoresLeidos;
	}
}
