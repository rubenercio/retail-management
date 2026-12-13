package integracion.query;

public class FactoriaQueryImp extends FactoriaQuery {
	
	@Override
	public Query createQuery(String name) {
		switch (name) {
		case "productoMasVendido":
			return new ProductoMasVendidoQuery();
		case "empleadoConMasVentas":
			return new EmpleadoConMasVentasQuery();
		}
		
		return null;
	}
}