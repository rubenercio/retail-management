package integracion.cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.cliente.TCliente;
import negocio.cliente.TClienteMayorista;
import negocio.cliente.TClienteParticular;

public class ClienteDAOImp implements ClienteDAO {
	static String altaCliente = "INSERT INTO cliente(email, suscrito_boletin, activo) VALUES (?, ?, TRUE);";
	static String altaClienteParticular = "INSERT INTO cliente_particular(id_cliente, nombre) VALUES (?, ?);";
	static String altaClienteMayorista = "INSERT INTO cliente_mayorista(id_cliente, nombre_empresa) VALUES (?, ?);";
	static String busquedaPorEmail = "SELECT * FROM cliente WHERE email = ? FOR UPDATE";
	static String modificarCliente = "UPDATE cliente SET email=?, suscrito_boletin=?, activo=? WHERE ID=?";
	static String modificarClienteMayorista = "UPDATE cliente_mayorista SET nombre_empresa=? WHERE id_cliente=?";
	static String modificarClienteParticular = "UPDATE cliente_particular SET nombre=? WHERE id_cliente=?";
	
	@Override
	public int altaCliente(TCliente cliente) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int id=-1;
		
		try {
			PreparedStatement ps = connection.prepareStatement(altaCliente, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setString(1, cliente.getEmail());
			ps.setBoolean(2, cliente.getSuscrito());
			
			ps.execute();
			ResultSet rs = ps.getGeneratedKeys();
			
			if(rs.next()){
				id=rs.getInt(1);
			}
			
			PreparedStatement ps2;
			
			if (cliente instanceof TClienteParticular) {
				ps2 = connection.prepareStatement(altaClienteParticular);
				ps2.setInt(1, id);
				ps2.setString(2, ((TClienteParticular) cliente).getNombre());
			} else {
				ps2 = connection.prepareStatement(altaClienteMayorista);
				ps2.setInt(1, id);
				ps2.setString(2, ((TClienteMayorista) cliente).getNombreEmpresa());
			}
			ps2.execute();
			rs.close();
			ps.close();
			ps2.close();
		} catch(Exception e){
			System.out.println(e.getMessage());
			e.printStackTrace();
		}
		return id;
	}
	@Override
	public TCliente buscarClientePorEmail(String email) {
		Transaction trans = TransactionManager.getInstance().getTransaction();
		Connection conn = (Connection) trans.getResource();
		TCliente clienteLeido = null;
		
		try {
			PreparedStatement ps = conn.prepareStatement(busquedaPorEmail);
			ps.setString(1, email);
			ResultSet ret = ps.executeQuery();
			
			if (ret.next()) {
				int idLeido = ret.getInt("id");
				String emailLeido = ret.getString("email");
				boolean suscritoLeido = ret.getBoolean("suscrito_boletin");
				boolean activo = ret.getBoolean("activo");
				
				clienteLeido = new TCliente(idLeido, emailLeido ,suscritoLeido, activo);
			}
			
			ps.close();
			ret.close();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return clienteLeido;
	}
	
	@Override
	public int bajaCliente(int idCliente) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int r = -1;
		String query = "UPDATE CLIENTE SET ACTIVO = FALSE WHERE ID = ?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ps.setInt(1, idCliente);
			ps.executeUpdate();
			ps.close();
			r = idCliente;
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return r;
	}

	@Override
	public int modificarCliente(TCliente cliente) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int result;
		
		try {
			PreparedStatement ps = connection.prepareStatement(modificarCliente);
			ps.setString(1, cliente.getEmail());
			ps.setBoolean(2, cliente.getSuscrito());
			ps.setBoolean(3, cliente.isActivo());
			ps.setInt(4, cliente.getId());
			
			ps.executeUpdate();
			ps.close();
			
			//SEGUIR
			PreparedStatement ps2;			
			if (cliente instanceof TClienteMayorista) {
				ps2 = connection.prepareStatement(modificarClienteMayorista);
				ps2.setString(1, ((TClienteMayorista) cliente).getNombreEmpresa());
				ps2.setInt(2, cliente.getId());
				ps2.executeUpdate();
				ps2.close();
			} else if (cliente instanceof TClienteParticular) {
				ps2 = connection.prepareStatement(modificarClienteParticular);
				ps2.setString(1, ((TClienteParticular) cliente).getNombre());
				ps2.setInt(2, cliente.getId());
				ps2.executeUpdate();
				ps2.close();
			}			
		} catch (Exception e) {
			result = -1;
			System.out.println(e.getMessage());
		}
		result = cliente.getId();
		return result;
	}
	
	@Override
	public TCliente mostrarCliente(int idCliente) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		String query = "SELECT * FROM cliente WHERE id = ?";
		String queryParticular = "SELECT nombre FROM cliente_particular WHERE id_cliente = ? FOR UPDATE";
		String queryMayorista = "SELECT nombre_empresa FROM cliente_mayorista WHERE id_cliente = ? FOR UPDATE";
		TCliente cliente = null;
		
		try {
			
			PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setInt(1, idCliente);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				TCliente c = new TCliente(rs.getInt("id"), rs.getString("email"), rs.getBoolean("suscrito_boletin"), rs.getBoolean("activo"));
				PreparedStatement ps2 = connection.prepareStatement(queryParticular, PreparedStatement.RETURN_GENERATED_KEYS);
				ps2.setInt(1, idCliente);
				rs = ps2.executeQuery();
				if (rs.next()) {
					cliente = new TClienteParticular(c.getId(), c.getEmail(), c.getSuscrito(), c.isActivo(), rs.getString("nombre"));
				}
				else {
					ps2 = connection.prepareStatement(queryMayorista, PreparedStatement.RETURN_GENERATED_KEYS);
					ps2.setInt(1, idCliente);
					rs = ps2.executeQuery();
					if (rs.next()) {
						cliente = new TClienteMayorista(c.getId(), c.getEmail(), c.getSuscrito(), c.isActivo(), rs.getString("nombre_empresa"));
					}
				}
				ps2.close();
			}			
			
			rs.close();
			ps.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return cliente;
	}
	

	@Override
	public List<TCliente> listarClientes() {
		// TODO Auto-generated method stub
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		List<TCliente> clientes = new ArrayList<>();
		
		try {
			PreparedStatement ps = connection.prepareStatement("SELECT c.id, c.email, c.suscrito_boletin, c.activo, m.nombre_empresa FROM cliente c JOIN cliente_mayorista m ON c.id = m.id_cliente FOR UPDATE");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				TClienteMayorista m = new TClienteMayorista();
				
				m.setID(rs.getInt("ID"));
				m.setEmail(rs.getNString("email"));
				m.setSuscrito(rs.getBoolean("suscrito_boletin"));
				m.setActivo(rs.getBoolean("activo"));
				m.setNombreEmpresa(rs.getString("nombre_empresa"));
				
				clientes.add(m);
			}
			
			ps = connection.prepareStatement("SELECT c.id, c.email, c.suscrito_boletin, c.activo, p.nombre FROM cliente c JOIN cliente_particular p ON c.id = p.id_cliente FOR UPDATE");
		    rs = ps.executeQuery();
		    
		    while (rs.next()) {
		    	TClienteParticular p = new TClienteParticular();
		    	
		    	p.setID(rs.getInt("ID"));
				p.setEmail(rs.getNString("email"));
				p.setSuscrito(rs.getBoolean("suscrito_boletin"));
				p.setActivo(rs.getBoolean("activo"));
				p.setNombre(rs.getString("nombre"));
				
				clientes.add(p);
		    }
		    
		    rs.close();
			ps.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		clientes.sort(Comparator.comparing(TCliente::getId));
		return clientes;
	}
	
}
