package integracion.query;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.producto.TProducto;

public class ProductoMasVendidoQuery implements Query {
	private String query  = 
			"SELECT p.id, p.nombre, total_vendido "
            + "FROM producto p "
            + "JOIN ( "
            + "    SELECT id_producto, SUM(cantidad) AS total_vendido "
            + "    FROM lineaproductoventa "
            + "    GROUP BY id_producto "
            + ") AS ventas_totales ON p.id = ventas_totales.id_producto "
            + "WHERE total_vendido = ( "
            + "    SELECT MAX(total_vendido) "
            + "    FROM ( "
            + "        SELECT SUM(cantidad) AS total_vendido "
            + "        FROM lineaproductoventa "
            + "        GROUP BY id_producto "
            + "    ) AS max_ventas "
            + ");";

	
	@Override
	public Object execute(Object param) {
		TProducto res = null;
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try {
			
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				res = new TProducto(rs.getInt("p.id"), rs.getString("p.nombre"));
			}
			rs.close();
			ps.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		return res;
	}

}
