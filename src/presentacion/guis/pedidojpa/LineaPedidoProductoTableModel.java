package presentacion.guis.pedidojpa;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import negocio.pedido.TLineaPedido;

public class LineaPedidoProductoTableModel extends AbstractTableModel {
	  private static final long serialVersionUID = 1L;

	    protected class PedidoProductoModel {
	        private int idProducto;
	        private int unidades;
	        private double precioUnitario;

	        public PedidoProductoModel(int idProducto, int unidades, double precioUnitario) {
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
	    private List<PedidoProductoModel> productos;

	    public LineaPedidoProductoTableModel() {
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

	    public void addProduct(TLineaPedido lineaPedido) {
	        productos.add(new PedidoProductoModel(
        		lineaPedido.getIdProducto(),
        		lineaPedido.getCantidad(),
        		lineaPedido.getPrecioUnitario()
	        ));
	        fireTableDataChanged();
	    }

	    public void addProducts(List<TLineaPedido> lineasPedido) {
	        for (TLineaPedido lp : lineasPedido) {
	            productos.add(new PedidoProductoModel(
	            		lp.getIdProducto(),
	                lp.getCantidad(),
	                lp.getPrecioUnitario()
	            ));
	        }
	        fireTableDataChanged();
	    }
}
