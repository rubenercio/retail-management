package integracion.lineaProveedorProducto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.lineaproveedorproducto.TLineaProveedorProducto;

public class LineaProveedorProductoDAOImp implements LineaProveedorProductoDAO {

	@Override
	public int vincularProveedorProducto(TLineaProveedorProducto lineaProveedorProducto) {
		String sqlStat = "INSERT INTO lineaProveedorProducto(id_producto, id_proveedor) VALUES (?, ?)";

		int id = -1;
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();

		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat, java.sql.Statement.RETURN_GENERATED_KEYS);

			ps.setInt(1, lineaProveedorProducto.getIdProducto());
			ps.setInt(2, lineaProveedorProducto.getIdProveedor());

			ps.execute();

			ResultSet ret = ps.getGeneratedKeys();
			while (ret.next())
				id = ret.getInt(1);

			ps.close();
			ret.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return id;
	}

	@Override
	public int desvincularProveedorProducto(int idLineaProveedorProducto) {
		String sqlStat = "DELETE FROM lineaproveedorproducto WHERE id = ?";

		Transaction trans = TransactionManager.getInstance().createTransaction();
		Connection conn = (Connection) trans.getResource();
		int res = -1;

		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat);

			ps.setInt(1, idLineaProveedorProducto);

			res = ps.executeUpdate();

			ps.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return res;
	}
	
	@Override
	public TLineaProveedorProducto mostrarLineaProveedorProducto(int idProducto, int idProveedor) {
		String sqlStat = "SELECT * FROM lineaproveedorproducto WHERE id_proveedor = ? AND id_producto = ? FOR UPDATE";
		TLineaProveedorProducto res = null;
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();

		try {
			PreparedStatement ps = connection.prepareStatement(sqlStat);
			ps.setInt(1, idProveedor);
			ps.setInt(2, idProducto);
			ResultSet rs = ps.executeQuery();

			if (rs.next()) {
				res = new TLineaProveedorProducto(rs.getInt("id"), rs.getInt("id_proveedor"), 
						rs.getInt("id_producto"));
			}

			rs.close();
			ps.close();

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return res;
	}

}
