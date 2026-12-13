package negocio.ingrediente;

import java.util.List;


public interface IngredienteSA {
	int altaIngrediente(TIngrediente tIngrediente) throws Exception;
	int bajaIngrediente(int id) throws Exception;
	int modificarIngrediente(TIngrediente tIngrediente) throws Exception;
	TIngrediente mostrarIngrediente(int id) throws Exception;
	List<TIngrediente> listarIngredientes() throws Exception;
	List<TIngrediente> listarIngredientesPorPizza(int idPizza) throws Exception;
	

}
