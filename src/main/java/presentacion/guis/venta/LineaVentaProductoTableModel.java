package presentacion.guis.venta;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.venta.TLineaVentaProducto;

public class LineaVentaProductoTableModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;

    protected class VentaProductoModel {
        private int idProducto;
        private int unidades;
        private double precioUnitario;

        public VentaProductoModel(int idProducto, int unidades, double precioUnitario) {
            this.idProducto = idProducto;
            this.unidades = unidades;
            this.precioUnitario = precioUnitario;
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
        
        public double getPrecioUnitario() {
        	return precioUnitario;
        }
        
        public void setPrecioUnitario(double precioUnitario) {
        	this.precioUnitario = precioUnitario;
        }
    }

    public static final int COLUMNS = 3;
    private List<VentaProductoModel> productos;

    public LineaVentaProductoTableModel() {
        productos = new ArrayList<>();
    }

    @Override
    public int getColumnCount() {
        return COLUMNS;
    }

    @Override
    public int getRowCount() {
        return productos.size();
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "ID";
            case 1:
                return "Unidades";
            case 2: 
            	return "Precio unitario";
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
            case 2:
            	return productos.get(rowIndex).getPrecioUnitario();
        }
        return null;
    }

    public void addProduct(TLineaVentaProducto lineaVentaProducto) {
    	
        productos.add(new VentaProductoModel(lineaVentaProducto.getIdProducto(), lineaVentaProducto.getCantidad(), lineaVentaProducto.getPrecioUnitario()));
        fireTableDataChanged();
    }
    
    public void addProducts(List<TLineaVentaProducto> lineasVentaProducto) {
    	for (TLineaVentaProducto lvp : lineasVentaProducto) {
    		productos.add(new VentaProductoModel(lvp.getIdProducto(), lvp.getCantidad(), lvp.getPrecioUnitario()));
    	}
    	fireTableDataChanged();
    }
}
