package negocio.turno;

import java.util.List;

public interface TurnoSA {
	
	int altaTurno(TTurno turno) throws Exception;
	int bajaTurno(int id) throws Exception;
	int modificarTurno(TTurno turno) throws Exception;
	TTurno mostrarTurno(int id) throws Exception;
	List<TTurno> listarTurno() throws Exception;

}
