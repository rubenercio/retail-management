package integracion.marca;

import java.util.List;

import negocio.marca.TMarca;

public interface MarcaDAO {

	public int altaMarca(TMarca marca);
	
	public int bajaMarca(int idMarca);
	
	public int modificarMarca(TMarca marca);
	
	public TMarca mostrarMarca(int idMarca);
	
	public List<TMarca> listarMarcas();  
	
	public TMarca mostrarMarcaPorNombre(String nombreMarca);
}
