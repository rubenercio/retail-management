package integracion.marca;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.marca.TMarca;

public class MarcaDAOImp implements MarcaDAO {
	
	@Override
	public int altaMarca(TMarca tMarca) {
		
		String s = "INSERT INTO Marca(nombre, activo) VALUES(?, ?)";
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int id = -1;
		
		try {
			PreparedStatement ps = connection.prepareStatement(s, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setString(1, tMarca.getNombre());
			ps.setBoolean(2, true);
			
			ps.execute();
			ResultSet rs = ps.getGeneratedKeys();
			if (rs.next()) {
				id = rs.getInt(1);
			}
			rs.close();
			ps.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return id;
	}

	@Override
	public int bajaMarca(int idMarca) {
		String sqlStat = "UPDATE marca SET activo = false WHERE id = ?";
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		int r = -1;
		try {
			PreparedStatement ps = conn.prepareStatement(sqlStat, java.sql.Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1, idMarca);
			ps.executeUpdate();
			ps.close();
			r = idMarca;
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return r;
	}

	@Override
	public int modificarMarca(TMarca tMarca) {
	    // Validar el ID antes de realizar la operación
	    if (tMarca.getId() < 0) {
	        return -1; // Retorna -1 para indicar que el ID es inválido
	    }

	    String s = "UPDATE marca SET nombre = ?, activo = ? WHERE id = ?";
	    
	    Transaction transaction = TransactionManager.getInstance().getTransaction();
	    Connection connection = (Connection) transaction.getResource();
	    
	    int filasAfectadas = 0; // Variable para contar filas afectadas
	    
	    try {
	        PreparedStatement ps = connection.prepareStatement(s);
	        ps.setString(1, tMarca.getNombre());
	        ps.setBoolean(2, tMarca.isActivo());
	        ps.setInt(3, tMarca.getId());
	        
	        filasAfectadas = ps.executeUpdate(); // Captura el número de filas afectadas
	        ps.close();
	    } catch (Exception e) {
	        System.out.println("Error al modificar la marca: " + e.getMessage());
	    }
	    
	    return filasAfectadas; // Devuelve el número de filas afectadas
	}


	@Override
	public TMarca mostrarMarca(int idMarca) {
		String s = "SELECT * FROM marca WHERE id = ? FOR UPDATE";
		TMarca res = null;
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try {
			PreparedStatement ps = connection.prepareStatement(s);
			ps.setInt(1, idMarca);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				 res = new TMarca(rs.getInt("ID"), rs.getString("NOMBRE"), rs.getBoolean("ACTIVO"));
			}
			ps.close();
			rs.close();
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		
		return res;
	}

	@Override
	public List<TMarca> listarMarcas() {
		List<TMarca> listaMarcas = new ArrayList<TMarca>();
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try{

			PreparedStatement ps = connection.prepareStatement("SELECT * FROM marca for update");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				TMarca marcaLeida = new TMarca(rs.getInt("id"), rs.getString("nombre"), rs.getBoolean("activo"));
				listaMarcas.add(marcaLeida);
			}
			ps.close();
			rs.close();
			
		}	 catch(SQLException e){
			System.out.println(e.getMessage());
		}
		return listaMarcas;
	}

	@Override
	public TMarca mostrarMarcaPorNombre(String nombreMarca) {
		String sqlStat = "SELECT * FROM marca WHERE nombre = ? FOR UPDATE";
		
		TMarca marcaLeida = null;
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		try{
			PreparedStatement ps = connection.prepareStatement(sqlStat);
			ps.setString(1, nombreMarca);
			
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()){
				int idLeido = rs.getInt("id");
				String nombreLeido = rs.getString("nombre");
				boolean activo = rs.getBoolean("activo");
				
				marcaLeida = new TMarca(idLeido, nombreLeido, activo);
			}
			
			ps.close();
			rs.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return marcaLeida;
	}

}
