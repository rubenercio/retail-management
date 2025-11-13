package integracion.query;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.empleado.TEmpleado;

public class EmpleadoConMasVentasQuery implements Query {
	
	private String query = "SELECT v.id_empleado, e.dni, e.nombre, e.salario, e.activo, COUNT(*) AS cantidad FROM venta v "
			+ "JOIN empleado e ON v.id_empleado = e.id GROUP BY v.id_empleado "
			+ "HAVING COUNT(*) = (SELECT MAX(cantidad) FROM (SELECT COUNT(*) AS cantidad FROM venta v "
			+ "GROUP BY v.id_empleado) AS subconsulta)";
	
	@Override
	public Object execute(Object param) {
		TEmpleado res = null;
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				res = new TEmpleado(rs.getInt("id_empleado"), rs.getString("dni"), rs.getString("nombre"), rs.getDouble("salario"), 
						rs.getBoolean("activo"));
			}
			rs.close();
			ps.close();
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		return res;
	}

}
