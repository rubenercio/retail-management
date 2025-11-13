package presentacion.command;

import presentacion.command.cliente.CommandAltaCliente;
import presentacion.command.cliente.CommandBajaCliente;
import presentacion.command.cliente.CommandListarClientes;
import presentacion.command.cliente.CommandModificarCliente;
import presentacion.command.cliente.CommandModificarObtenerCliente;
import presentacion.command.cliente.CommandMostrarCliente;
import presentacion.command.clienteJPA.CommandAltaClienteJPA;
import presentacion.command.clienteJPA.CommandBajaClienteJPA;
import presentacion.command.clienteJPA.CommandListarClientesJPA;
import presentacion.command.clienteJPA.CommandModificarClienteJPA;
import presentacion.command.clienteJPA.CommandMostrarClienteJPA;
import presentacion.command.clienteJPA.CommandObtenerModificarClienteJPA;
import presentacion.command.empleado.CommandAltaEmpleado;
import presentacion.command.empleado.CommandBajaEmpleado;
import presentacion.command.empleado.CommandListarEmpleados;
import presentacion.command.empleado.CommandModificarEmpleado;
import presentacion.command.empleado.CommandModificarObtenerEmpleado;
import presentacion.command.empleado.CommandMostrarEmpleado;
import presentacion.command.empleadoJPA.CommandAltaEmpleadoJPA;
import presentacion.command.empleadoJPA.CommandBajaEmpleadoJPA;
import presentacion.command.empleadoJPA.CommandCalcularNominaPorTurno;
import presentacion.command.empleadoJPA.CommandListarEmpleadosJPA;
import presentacion.command.empleadoJPA.CommandListarEmpleadosJPAPorTurno;
import presentacion.command.empleadoJPA.CommandModificarEmpleadoJPA;
import presentacion.command.empleadoJPA.CommandMostrarEmpleadosJPA;
import presentacion.command.empleadoJPA.CommandObtenerModificarEmpleadoJPA;
import presentacion.command.ingredienteJPA.CommandAltaIngrediente;
import presentacion.command.ingredienteJPA.CommandBajaIngrediente;
import presentacion.command.ingredienteJPA.CommandListarIngrediente;
import presentacion.command.ingredienteJPA.CommandListarIngredientesPorPizza;
import presentacion.command.ingredienteJPA.CommandModificarIngrediente;
import presentacion.command.ingredienteJPA.CommandMostrarIngrediente;
import presentacion.command.ingredienteJPA.CommandObtenerModificarIngrediente;
import presentacion.command.lineaproveedorproducto.CommandDesvincularProveedorProducto;
import presentacion.command.lineaproveedorproducto.CommandVincularProveedorProducto;
import presentacion.command.marca.CommandAltaMarca;
import presentacion.command.marca.CommandBajaMarca;
import presentacion.command.marca.CommandModificarMarca;
import presentacion.command.marca.CommandModificarObtenerMarca;
import presentacion.command.marca.CommandMostrarMarca;
import presentacion.command.pedido.CommandCerrarPedido;
import presentacion.command.pedido.CommandDetallesPedido;
import presentacion.command.pedido.CommandDevolverPedido;
import presentacion.command.pedido.CommandDevolverPedidoEscogerProductos;
import presentacion.command.pedido.CommandListarPedidos;
import presentacion.command.pedido.CommandListarPedidosPorCliente;
import presentacion.command.pedido.CommandListarPedidosPorEmpleado;
import presentacion.command.pedido.CommandListarPedidosPorProducto;
import presentacion.command.pedido.CommandMostrarPedido;
import presentacion.command.producto.CommandAltaProducto;
import presentacion.command.producto.CommandBajaProducto;
import presentacion.command.producto.CommandListarProductos;
import presentacion.command.producto.CommandListarProductosPorMarca;
import presentacion.command.producto.CommandListarProductosJPAPorPedido;
import presentacion.command.producto.CommandListarProductosPorProveedor;
import presentacion.command.producto.CommandListarProductosPorVenta;
import presentacion.command.producto.CommandModificarObtenerProducto;
import presentacion.command.producto.CommandModificarProducto;
import presentacion.command.producto.CommandMostrarProducto;
import presentacion.command.productoJPA.CommandAltaProductoJPA;
import presentacion.command.productoJPA.CommandBajaProductoJPA;
import presentacion.command.productoJPA.CommandDesvincularPizzaIngrediente;
import presentacion.command.productoJPA.CommandListarPizzasPorIngrediente;
import presentacion.command.productoJPA.CommandListarProductoJPA;
import presentacion.command.productoJPA.CommandModificarObtenerProductoJPA;
import presentacion.command.productoJPA.CommandModificarProductoJPA;
import presentacion.command.productoJPA.CommandMostrarProductoJPA;
import presentacion.command.productoJPA.CommandVincularPizzaIngrediente;
import presentacion.command.proveedor.CommandAltaProveedor;
import presentacion.command.proveedor.CommandBajaProveedor;
import presentacion.command.proveedor.CommandListarProveedores;
import presentacion.command.proveedor.CommandListarProveedoresPorProducto;
import presentacion.command.proveedor.CommandModificarObtenerProveedor;
import presentacion.command.proveedor.CommandModificarProveedor;
import presentacion.command.proveedor.CommandMostrarProveedor;
import presentacion.command.query.CommandEmpleadoConMasVentas;
import presentacion.command.query.CommandProductoMasVendido;
import presentacion.command.turnoJPA.CommandAltaTurnoJPA;
import presentacion.command.turnoJPA.CommandBajaTurnoJPA;
import presentacion.command.turnoJPA.CommandListarTurnoJPA;
import presentacion.command.turnoJPA.CommandModificarObtenerTurnoJPA;
import presentacion.command.turnoJPA.CommandModificarTurnoJPA;
import presentacion.command.turnoJPA.CommandMostrarTurnoJPA;
import presentacion.command.venta.CommandCerrarVenta;
import presentacion.command.venta.CommandDetallesVenta;
import presentacion.command.venta.CommandListarVentas;
import presentacion.command.venta.CommandListarVentasPorCliente;
import presentacion.command.venta.CommandListarVentasPorEmpleado;
import presentacion.command.venta.CommandDevolverVenta;
import presentacion.command.venta.CommandDevolverVentaEscogerProductos;
import presentacion.command.venta.CommandMostrarVenta;
import presentacion.command.marca.CommandListarMarcas;
import presentacion.controller.Evento;

public class CommandFactoryImp extends CommandFactory {
	@Override
	public Command getCommand(Integer commandId) {
		Command command = null;
		switch (commandId) {
		// Commands Marca
		case Evento.ALTA_MARCA:
			command = new CommandAltaMarca();
			break;
		case Evento.MODIFICAR_MARCA:
			command = new CommandModificarMarca();
			break;
		case Evento.MODIFICAR_OBTENER_MARCA:
			command = new CommandModificarObtenerMarca();
			break;
		case Evento.LISTAR_MARCAS:
			command = new CommandListarMarcas();
			break;
		case Evento.MOSTRAR_MARCA:
			command = new CommandMostrarMarca();
			break;
		case Evento.BAJA_MARCA:
			command = new CommandBajaMarca();
			break;
		//Commands Proveedor
		case Evento.ALTA_PROVEEDOR:
			command = new CommandAltaProveedor();
			break;
		case Evento.MODIFICAR_PROVEEDOR:
			command = new CommandModificarProveedor();
			break;
		case Evento.MODIFICAR_OBTENER_PROVEEDOR:
			command = new CommandModificarObtenerProveedor();
			break;
		case Evento.LISTAR_PROVEEDOR:
			command = new CommandListarProveedores();
			break;
		case Evento.LISTAR_PROVEEDORES_POR_PRODUCTO:
			command = new CommandListarProveedoresPorProducto();
			break;
		case Evento.MOSTRAR_PROVEEDOR:
			command = new CommandMostrarProveedor();
			break;
		case Evento.BAJA_PROVEEDOR:
			command = new CommandBajaProveedor();
			break;
		//Commands Clientes
		case Evento.ALTA_CLIENTE:
			command = new CommandAltaCliente();
			break;	
		case Evento.BAJA_CLIENTE:
			command = new CommandBajaCliente();
			break;
		case Evento.MODIFICAR_CLIENTE:
			command = new CommandModificarCliente();
			break;
		case Evento.MODIFICAR_OBTENER_CLIENTE:
			command = new CommandModificarObtenerCliente();
			break;
		case Evento.MOSTRAR_CLIENTE:
			command = new CommandMostrarCliente();
			break;
		case Evento.LISTAR_CLIENTES:
			command = new CommandListarClientes();
			break;
		//Commands Empleado	
		case Evento.ALTA_EMPLEADO:
			command = new CommandAltaEmpleado();
			break;		
		case Evento.BAJA_EMPLEADO:
			command = new CommandBajaEmpleado();
			break;
		case Evento.MOSTRAR_EMPLEADO:
			command = new CommandMostrarEmpleado();
			break;
		case Evento.LISTAR_EMPLEADOS:
			command = new CommandListarEmpleados();
			break;
		case Evento.MODIFICAR_EMPLEADO:
			command = new CommandModificarEmpleado();
			break;
		case Evento.MODIFICAR_OBTENER_EMPLEADO:
			command = new CommandModificarObtenerEmpleado();
			break;
		// Query EMPLEADO
		case Evento.EMPLEADO_CON_MAS_VENTAS:
			command = new CommandEmpleadoConMasVentas();
			break;
		//Commands Producto
		case Evento.ALTA_PRODUCTO:
			command = new CommandAltaProducto();
			break;
		case Evento.BAJA_PRODUCTO:
			command = new CommandBajaProducto();
			break;
		case Evento.MOSTRAR_PRODUCTO:
			command = new CommandMostrarProducto();
			break;
		case Evento.LISTAR_PRODUCTOS:
			command = new CommandListarProductos();
			break;
		case Evento.LISTAR_PRODUCTOS_POR_MARCA:
			command = new CommandListarProductosPorMarca();
			break;
		case Evento.LISTAR_PRODUCTOS_POR_VENTA:
			command = new CommandListarProductosPorVenta();
			break;
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR:
			command = new CommandListarProductosPorProveedor();
			break;
		case Evento.MODIFICAR_PRODUCTO:
			command = new CommandModificarProducto();
			break;
		case Evento.MODIFICAR_OBTENER_PRODUCTO:
			command = new CommandModificarObtenerProducto();
			break;
		// QUERY PRODUCTO
		case Evento.PRODUCTO_MAS_VENDIDO:
			command = new CommandProductoMasVendido();
			break;
		// Commands LineaProveedorProducto
		case Evento.VINCULAR_PROVEEDOR_PRODUCTO:
			command = new CommandVincularProveedorProducto();
			break;
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO:
			command = new CommandDesvincularProveedorProducto();
			break;
			//Commands Venta
		case Evento.CERRAR_VENTA:
			command = new CommandCerrarVenta();
			break;
		case Evento.MODIFICAR_VENTA_ESCOGER_PRODUCTOS:
			command = new CommandDevolverVentaEscogerProductos();
			break;
		case Evento.DEVOLVER_VENTA:
			command = new CommandDevolverVenta();
			break;
		case Evento.LISTAR_VENTAS:
			command = new CommandListarVentas();
			break;
		case Evento.MOSTRAR_VENTA:
			command = new CommandMostrarVenta();
			break;
		case Evento.LISTAR_VENTAS_POR_EMPLEADO:
			command = new CommandListarVentasPorEmpleado();
			break;
		case Evento.LISTAR_VENTAS_POR_CLIENTE:
			command = new CommandListarVentasPorCliente();
			break;
		case Evento.DETALLES_VENTA:
			command = new CommandDetallesVenta();
			break;
			
		//COMMANDS CLIENTEJPA
		case Evento.MODIFICAR_CLIENTE_JPA:
			command = new CommandModificarClienteJPA();
			break;
		case Evento.ALTA_CLIENTE_JPA:
			command = new CommandAltaClienteJPA();
			break;
		case Evento.MODIFICAR_OBTENER_CLIENTE_JPA:
			command = new CommandObtenerModificarClienteJPA();
			break;
		case Evento.BAJA_CLIENTE_JPA:
			command = new CommandBajaClienteJPA();
			break;
		case Evento.LISTAR_CLIENTE_JPA:
			command = new CommandListarClientesJPA();
			break;
		case Evento.MOSTRAR_CLIENTE_JPA:
			command = new CommandMostrarClienteJPA();
			break;
		//COMMANDS INGREDIENTEJPA
		case Evento.ALTA_INGREDIENTE_JPA:
			command = new CommandAltaIngrediente(); //CAMBIAR
			break;
		case Evento.MOSTRAR_INGREDIENTE_JPA:
			command = new CommandMostrarIngrediente();
			break;
		case Evento.LISTAR_INGREDIENTES_JPA:
			command = new CommandListarIngrediente();
			break;
		case Evento.BAJA_INGREDIENTE_JPA:
			command = new CommandBajaIngrediente();
			break;
		case Evento.MODIFICAR_INGREDIENTE_JPA:
			command = new CommandModificarIngrediente();
			break;
		case Evento.MODIFICAR_OBTENER_INGREDIENTE_JPA:
			command = new CommandObtenerModificarIngrediente();
			break;
		case Evento.LISTAR_INGREDIENTES_JPA_POR_PIZZA:
			command = new CommandListarIngredientesPorPizza();
			break;
		//COMMANDS TURNOJPA
		case Evento.ALTA_TURNO_JPA:
			command = new CommandAltaTurnoJPA();
			break;
		case Evento.BAJA_TURNO_JPA:
			command = new CommandBajaTurnoJPA();
			break;
		case Evento.MOSTRAR_TURNO_JPA:
			command = new CommandMostrarTurnoJPA();
			break;
		case Evento.LISTAR_TURNO_JPA:
			command = new CommandListarTurnoJPA();
			break;
		case Evento.MODIFICAR_OBTENER_TURNO_JPA:
			command = new CommandModificarObtenerTurnoJPA();
			break;
		case Evento.MODIFICAR_TURNO_JPA:
			command = new CommandModificarTurnoJPA();
			break;
			
		//Commands Producto JPA
		case Evento.ALTA_PRODUCTO_JPA:
			command = new CommandAltaProductoJPA();
			break;
		case Evento.BAJA_PRODUCTO_JPA:
			command =new CommandBajaProductoJPA();
			break;
		case Evento.MODIFICAR_PRODUCTO_JPA:
			command = new CommandModificarProductoJPA();
			break;
		case Evento.MODIFICAR_OBTENER_PRODUCTO_JPA:
			command = new CommandModificarObtenerProductoJPA();
			break;
		case Evento.MOSTRAR_PRODUCTO_JPA:
			command = new CommandMostrarProductoJPA();
			break;
		case Evento.LISTAR_PRODUCTOS_JPA:
			command = new CommandListarProductoJPA();
			break;
		case Evento.LISTAR_PRODUCTOS_POR_PEDIDO_JPA:
			command = new CommandListarProductosJPAPorPedido();
			break;
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE:
			command = new CommandVincularPizzaIngrediente();
			break;
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE:
			command = new CommandDesvincularPizzaIngrediente();
			break;
		case Evento.LISTAR_PIZZAS_POR_INGREDIENTE:
			command = new CommandListarPizzasPorIngrediente();
			break;
			
		//Commands Empleado JPA
		case Evento.ALTA_EMPLEADO_JPA:
			command = new CommandAltaEmpleadoJPA(); 
			break; 
		case Evento.BAJA_EMPLEADO_JPA:
			command = new CommandBajaEmpleadoJPA(); //CAMBIAR
			break;
		
		case Evento.MODIFICAR_OBTENER_EMPLEADO_JPA:
			command = new CommandObtenerModificarEmpleadoJPA();
			break;
		case Evento.MODIFICAR_EMPLEADO_JPA:
			command = new CommandModificarEmpleadoJPA();
			break;
		case Evento.LISTAR_EMPLEADOS_JPA:
			command = new CommandListarEmpleadosJPA();
			break;
		case Evento.MOSTRAR_EMPLEADO_JPA:
			command = new CommandMostrarEmpleadosJPA();
			break;
		case Evento.LISTAR_EMPLEADOS_JPA_POR_ID_TURNO:
			command = new CommandListarEmpleadosJPAPorTurno();
			break;
		case Evento.CALCULAR_NOMINA_TURNO:
			command = new CommandCalcularNominaPorTurno();
			break;
			
		// Commands Pedido JPA
		case Evento.CERRAR_PEDIDO:
			command = new CommandCerrarPedido();
			break;
		case Evento.PEDIDO_LISTAR:
			command = new CommandListarPedidos();
			break;
		case Evento.PEDIDO_MOSTRAR:
			command = new CommandMostrarPedido();
			break;
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO:
			command = new CommandListarPedidosPorEmpleado();
			break;
		case Evento.PEDIDO_LISTAR_POR_CLIENTE:
			command = new CommandListarPedidosPorCliente();
			break;
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO:
			command = new CommandListarPedidosPorProducto();
			break;
		case Evento.DETALLES_PEDIDO	:
			command = new CommandDetallesPedido();
			break;
		case Evento.MODIFICAR_PEDIDO_ESCOGER_PRODUCTOS:
			command = new CommandDevolverPedidoEscogerProductos();
			break;
		case Evento.DEVOLVER_PEDIDO:
			command = new CommandDevolverPedido();
			break;
		}
		
		return command;
	}
}