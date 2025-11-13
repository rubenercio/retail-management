package presentacion.guis.venta;


import javax.swing.JFrame;
import javax.swing.JOptionPane;

import presentacion.controller.Evento;
import presentacion.guis.IGUI;

public class GUIErroresVenta extends JFrame implements IGUI {
	private static final long serialVersionUID = 1L;

	@Override
	public void actualizar(int evento, Object datos) {
		switch (evento) {
		case Evento.ALTA_VENTA_CLIENTE_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El cliente no está registrado", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_CLIENTE_INACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente se encuentra inactivo", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_EMPLEADO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El empleado no está registrado", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_EMPLEADO_INACTIVO:
			JOptionPane.showMessageDialog(this, "El empleado se encuentra inactivo", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "Al menos uno de los productos seleccionados no está registrado", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_PRODUCTO_INACTIVO:
			JOptionPane.showMessageDialog(this, "Al menos uno de los productos seleccionados se encuentra inactivo", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.ALTA_VENTA_SIN_EXISTENCIAS:
			JOptionPane.showMessageDialog(this, "No hay tantas existencias", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_EMPLEADO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El empleado no está registrado", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_EMPLEADO_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El empleado se encuentra inactivo", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_EMPLEADO_SIN_VENTAS:
			JOptionPane.showMessageDialog(this, "El empleado no tiene ventas adjudicadas", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_CLIENTE_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El cliente no está registrado", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_CLIENTE_NO_ACTIVO:
			JOptionPane.showMessageDialog(this, "El cliente se encuentra inactivo", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_POR_CLIENTE_SIN_VENTAS:
			JOptionPane.showMessageDialog(this, "El cliente no tiene ventas adjudicadas", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.DEVOLVER_VENTA_CANTIDAD_EXCEDIDA:
			JOptionPane.showMessageDialog(this, "La venta no tiene tantos productos", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;

		case Evento.VENTA_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "La venta no existe", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.VENTA_LISTAR_SIN_VENTAS:
			JOptionPane.showMessageDialog(this, "No hay ventas registradas", "ERROR Venta",
					JOptionPane.INFORMATION_MESSAGE);
			break;
		case Evento.DEVOLVER_VENTA_PRODUCTO_NO_EXISTE:
			JOptionPane.showMessageDialog(this, "El producto no existe", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.DEVOLVER_VENTA_PRODUCTO_NO_EN_LA_VENTA:
			JOptionPane.showMessageDialog(this, "El producto no se encuentra en la Venta", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;	
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS_DEVOLVER:
			JOptionPane.showMessageDialog(this, "La venta no tiene productos", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE_DEVOLVER:
			JOptionPane.showMessageDialog(this, "La venta no existe", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
		case Evento.DEVOLVER_VENTA_CANTIDAD_MENOR_QUE_1:
			JOptionPane.showMessageDialog(this, "La cantidad del producto no puede ser menor que 1", "ERROR Venta",
					JOptionPane.ERROR_MESSAGE);
			break;
			
			
			
		default:
			JOptionPane.showMessageDialog(this, "Evento desconocido", "ERROR INESPERADO",
					JOptionPane.ERROR_MESSAGE);
			break;
		}
		
			
	}
	
}


