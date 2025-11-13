package negocio.marca;

import java.util.List;

public interface MarcaSA {
	public int altaMarca(TMarca tMarca) throws Exception;
	public int bajaMarca(int idMarca) throws Exception;
	public TMarca mostrarMarca(int idMarca) throws Exception;
	public int modificarMarca(TMarca tMarca) throws Exception;
	public List<TMarca> listarMarca() throws Exception; 
}
