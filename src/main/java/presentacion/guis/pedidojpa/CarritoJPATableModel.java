package presentacion.guis.pedidojpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

public class CarritoJPATableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;

	protected class CarritoModel {
        private int idProducto;
        private int unidades;

        public CarritoModel(int idProducto, int unidades) {
            this.idProducto = idProducto;
            this.unidades = unidades;
        }

        public int getIDProducto() {
            return idProducto;
        }

        public int getUnidades() {
            return unidades;
        }

        public void setUnidades(int uds) {
            unidades = uds;
        }
    }
	
	private static final int COLUMNS = 2;
	private List<CarritoModel> productos;
	
	public CarritoJPATableModel() {
		productos = new ArrayList<>();
	}
	
	@Override
	public int getRowCount() {
		return productos.size();
	}

	@Override
	public int getColumnCount() {
		return COLUMNS;
	}
	
    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "ID";
            case 1:
                return "Unidades";
            default:
                return "";
        }
    }
    
    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            case 0:
                return productos.get(rowIndex).getIDProducto();
            case 1:
                return productos.get(rowIndex).getUnidades();
        }
        return null;
    }

    public void addProduct(int id, int unidades) {
        productos.add(new CarritoModel(id, unidades));
        fireTableDataChanged();
    }

    public void removeProduct(int id) {
        for (CarritoModel v : productos) {
            if (id == v.getIDProducto()) {
                productos.remove(v);
                fireTableDataChanged();
                return;
            }
        }
    }
    
    public void addQuantity(int id, int quantity) {
        for (CarritoModel v : productos) {
            if (id == v.getIDProducto()) {
            	v.setUnidades(v.getUnidades() + quantity);
                fireTableDataChanged();
                return;
            }
        }
    }

    public void removeQuantity(int id, int quantity) {
        for (CarritoModel v : productos) {
            if (id == v.getIDProducto()) {
                if (v.getUnidades() - quantity < 0)
                    removeProduct(id);
                else
                    v.setUnidades(v.getUnidades() - quantity);
                fireTableDataChanged();
                return;
            }
        }
    }

	
	
}
