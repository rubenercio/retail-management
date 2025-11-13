package negocio.turno;

import java.io.Serializable;

public class TTurno implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String tipo;
    private boolean activo;

    
    public TTurno() {}

    public TTurno(int id, String tipo, boolean activo) {
        this.id = id;
        this.tipo = tipo;
    
        this.activo = activo;
    }
    
    public TTurno (String tipo){
    	this.tipo = tipo;
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    
    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
