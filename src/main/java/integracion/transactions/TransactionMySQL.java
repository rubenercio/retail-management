package integracion.transactions;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import integracion.transactions.manager.TransactionManager;

public class TransactionMySQL implements Transaction{
	private Connection connection;
	public static final String url = "jdbc:mysql://localhost:3306/tienda-dao";
	public static final String user = "root";
	public static final String password = "";

	public void start() {

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			this.connection = DriverManager.getConnection(url, user, password);
			this.connection.setAutoCommit(false);

		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public void commit() {
		try {
			if (connection != null) {
				this.connection.commit();
				this.connection.close();
			}
			TransactionManager.getInstance().removeTransaction();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void rollback() {
		try {
			if (connection != null) {
				this.connection.rollback();
				this.connection.close();
			}
			TransactionManager.getInstance().removeTransaction();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public Object getResource() {
		return connection;
	}
}
