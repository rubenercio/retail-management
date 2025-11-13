package integracion.empleado;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import integracion.transactions.Transaction;
import integracion.transactions.manager.TransactionManager;
import negocio.empleado.TEmpleado;
import negocio.empleado.TEmpleadoTiempoCompleto;
import negocio.empleado.TEmpleadoTiempoParcial;

public class EmpleadoDAOImp implements EmpleadoDAO {
	
	@Override
	public int altaEmpleado(TEmpleado empleado) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		
		String query = "INSERT INTO EMPLEADO(dni, nombre, salario, activo) VALUES (?, ?, ?, TRUE);";
		
		int id = -1;

		
		try{
			PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setString(1, empleado.getDNI());
			ps.setString(2, empleado.getNombre());
			ps.setDouble(3, empleado.getSalario());
			
			ps.execute();
			ResultSet rs = ps.getGeneratedKeys();
			
			if(rs.next()){
				id = rs.getInt(1);
			}
			
			PreparedStatement ps2;

			if (empleado instanceof TEmpleadoTiempoCompleto) {
				query = "INSERT INTO empleado_tiempo_completo(id_empleado, horas_extra) VALUES (?, ?);";

				ps2 = connection.prepareStatement(query);
				ps2.setInt(1, id);
				ps2.setDouble(2, ((TEmpleadoTiempoCompleto) empleado).getHorasExtra());
			} else {
				query = "INSERT INTO empleado_tiempo_parcial(id_empleado, num_horas) VALUES (?, ?);";

				ps2 = connection.prepareStatement(query);
				ps2.setInt(1, id); 
				ps2.setInt(2, ((TEmpleadoTiempoParcial) empleado).getNumHoras());
			}
			ps2.execute();
			
			rs.close();
			ps.close();
			ps2.close();
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
			
		return id;
	}

	@Override
	public TEmpleado mostrarEmpleadoPorDNI(String DNI) {
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		String query = "SELECT * FROM EMPLEADO WHERE DNI = ? FOR UPDATE";
		TEmpleado empleado= null;
		
		try {
		
			PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setString(1, DNI);
			ResultSet ret = ps.executeQuery();
			
			if (ret.next()) {
				int resId = ret.getInt("id");
				String resNombre= ret.getString("nombre");
				String resDNI= ret.getString("dni");
				Double resSalario= ret.getDouble("salario");
				boolean activo = ret.getBoolean("activo");
				empleado = new TEmpleado(resId, resNombre, resDNI, resSalario, activo);
			}
			
			ps.close();
			ret.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return empleado;
	}
	
	@Override
	public TEmpleado mostrarEmpleadoPorId(int idEmpleado) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		String query = "SELECT * FROM EMPLEADO WHERE ID = ? FOR UPDATE";
		String queryCompleto = "SELECT horas_extra FROM empleado_tiempo_completo WHERE id_empleado = ? FOR UPDATE";
		String queryParcial = "SELECT num_horas FROM empleado_tiempo_parcial WHERE id_empleado = ? FOR UPDATE";
		TEmpleado empleado= null;
		
		try {
		
			PreparedStatement ps = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);
			ps.setInt(1, idEmpleado);
			ResultSet ret = ps.executeQuery();
			
			if (ret.next()) {
				int resId = ret.getInt("id");
				String resDNI= ret.getString("dni");
				String resNombre= ret.getString("nombre");				
				Double resSalario= ret.getDouble("salario");
				boolean activo = ret.getBoolean("activo");
				TEmpleado e = new TEmpleado(resId, resDNI, resNombre, resSalario, activo);
				
				ps = connection.prepareStatement(queryCompleto, PreparedStatement.RETURN_GENERATED_KEYS);
				ps.setInt(1, idEmpleado);
				ret = ps.executeQuery();
				if (ret.next()) {
					empleado = new TEmpleadoTiempoCompleto(e.getId(), e.getDNI(), e.getNombre(), e.getSalario(), 
								e.isActivo(), ret.getInt("horas_extra"));
				}
				else {
					ps = connection.prepareStatement(queryParcial, PreparedStatement.RETURN_GENERATED_KEYS);
					ps.setInt(1, idEmpleado);
					ret = ps.executeQuery();
					if (ret.next()) {
						empleado = new TEmpleadoTiempoParcial(e.getId(), e.getDNI(), e.getNombre(), e.getSalario(), 
								e.isActivo(), ret.getInt("num_horas"));
					}
				}
			}
			
			ps.close();
			ret.close();
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return empleado;
	}
	
	@Override
	public int bajaEmpleado(int idEmpleado) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int result = -1;
		String query = "UPDATE EMPLEADO SET ACTIVO = 0 WHERE ID = ?";
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			
			ps.setInt(1, idEmpleado);
			result = ps.executeUpdate();
			ps.close();
			result = idEmpleado;
		}catch(Exception e){
			System.out.println(e.getMessage());
		}
		return result;
	}

	@Override
	public int modificarEmpleado(TEmpleado empleado) {
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		int res = empleado.getId();
		
	
		String query = "UPDATE EMPLEADO SET DNI = ?, NOMBRE = ?, SALARIO = ?, ACTIVO = ? WHERE ID = ?";
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			
			
			ps.setString(1, empleado.getDNI());
			ps.setString(2, empleado.getNombre());
			ps.setDouble(3, empleado.getSalario());
			ps.setBoolean(4, empleado.isActivo());
			ps.setInt(5, empleado.getId());
			
			PreparedStatement ps2;

			if (empleado instanceof TEmpleadoTiempoCompleto) {
				query = "UPDATE EMPLEADO_TIEMPO_COMPLETO SET HORAS_EXTRA = ? WHERE ID_EMPLEADO = ?";
				
				ps2 = connection.prepareStatement(query);
				ps2.setInt(1, ((TEmpleadoTiempoCompleto) empleado).getHorasExtra());
				ps2.setInt(2, empleado.getId());
			} else {
				query = "UPDATE EMPLEADO_TIEMPO_PARCIAL SET NUM_HORAS = ? WHERE ID_EMPLEADO = ?";

				ps2 = connection.prepareStatement(query);
				ps2.setInt(1, ((TEmpleadoTiempoParcial) empleado).getNumHoras());
				ps2.setInt(2, empleado.getId());

			}
			ps.executeUpdate();
			ps2.executeUpdate();
			
			ps.close();
			ps2.close();
			
		} catch(Exception e){
			res = -1;
			System.out.println(e.getMessage());
		}
		return res;
	}
	
	@Override
	public List<TEmpleado> listarEmpleados() {
		
		Transaction transaction = TransactionManager.getInstance().getTransaction();
		Connection connection = (Connection) transaction.getResource();
		String query = "SELECT e.id, e.dni, e.nombre, e.salario, e.activo, c.horas_extra FROM empleado e JOIN empleado_tiempo_completo c ON e.id = c.id_empleado FOR UPDATE";
		List<TEmpleado> empleados = new ArrayList<>();
		
		try {
			PreparedStatement ps = connection.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			
			while (rs.next()) {

				int id = rs.getInt("id");
				String nombre = rs.getString("nombre");
			    String dni = rs.getString("dni");
			    double salario = rs.getDouble("salario");
				boolean activo = rs.getBoolean("activo");
				int horasExtra = rs.getInt("horas_extra");
				empleados.add(new TEmpleadoTiempoCompleto(id, dni, nombre, salario, activo, horasExtra));
			}
			
			query = "SELECT e.id, e.dni, e.nombre, e.salario, e.activo, p.num_horas FROM empleado e JOIN empleado_tiempo_parcial p ON e.id = p.id_empleado FOR UPDATE";
			ps = connection.prepareStatement(query);
			rs = ps.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String nombre = rs.getString("nombre");
			    String dni = rs.getString("dni");
			    double salario = rs.getDouble("salario");
				boolean activo = rs.getBoolean("activo");
				int numHoras = rs.getInt("num_horas");
				empleados.add(new TEmpleadoTiempoParcial(id, dni, nombre, salario, activo, numHoras));
			}
			
			rs.close();
			ps.close();
			
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		empleados.sort(Comparator.comparing(TEmpleado::getId));
		return empleados;
	}

	

}
