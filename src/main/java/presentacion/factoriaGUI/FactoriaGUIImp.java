package presentacion.factoriaGUI;

import javax.swing.JOptionPane;

import negocio.ingrediente.ONIngrediente;
import presentacion.controller.Evento;
import presentacion.guis.GUIPrincipal;
import presentacion.guis.GUIPrincipalDAO;
import presentacion.guis.GUIPrincipalJPA;
import presentacion.guis.IGUI;
import presentacion.guis.cliente.GUIAltaCliente;
import presentacion.guis.cliente.GUIBajaCliente;
import presentacion.guis.cliente.GUICliente;
import presentacion.guis.cliente.GUIErroresCliente;
import presentacion.guis.cliente.GUIModificarCliente;
import presentacion.guis.clientejpa.GUIAltaClienteJPA;
import presentacion.guis.clientejpa.GUIBajaClienteJPA;
import presentacion.guis.clientejpa.GUIClienteJPA;
import presentacion.guis.clientejpa.GUIErroresClienteJPA;
import presentacion.guis.clientejpa.GUIModificarClienteJPA;
import presentacion.guis.empleado.GUIAltaEmpleado;
import presentacion.guis.empleado.GUIBajaEmpleado;
import presentacion.guis.empleado.GUIEmpleado;
import presentacion.guis.empleado.GUIErroresEmpleado;
import presentacion.guis.empleado.GUIModificarEmpleado;
import presentacion.guis.empleadojpa.GUIAltaEmpleadoJPA;
import presentacion.guis.empleadojpa.GUIBajaEmpleadoJPA;
import presentacion.guis.empleadojpa.GUICalcularNominaPorTurno;
import presentacion.guis.empleadojpa.GUIEmpleadoJPA;
import presentacion.guis.empleadojpa.GUIErroresEmpleadoJPA;
import presentacion.guis.empleadojpa.GUIModificarEmpleadoJPA;
import presentacion.guis.ingredientejpa.GUIAltaIngredienteJPA;
import presentacion.guis.ingredientejpa.GUIBajaIngredienteJPA;
import presentacion.guis.ingredientejpa.GUIErroresIngredienteJPA;
import presentacion.guis.ingredientejpa.GUIIngredienteJPA;
import presentacion.guis.ingredientejpa.GUIModificarIngredienteJPA;
import presentacion.guis.lineaproveedorproducto.GUIDesvincularProveedorProducto;
import presentacion.guis.lineaproveedorproducto.GUIVincularProveedorProducto;
import presentacion.guis.marca.GUIAltaMarca;
import presentacion.guis.marca.GUIBajaMarca;
import presentacion.guis.marca.GUIErroresMarca;
import presentacion.guis.marca.GUIMarca;
import presentacion.guis.marca.GUIModificarMarca;
import presentacion.guis.pedidojpa.GUIAbrirPedidoJPA;
import presentacion.guis.pedidojpa.GUIDetallesPedido;
import presentacion.guis.pedidojpa.GUIDevolverPedido;
import presentacion.guis.pedidojpa.GUIErroresPedido;
import presentacion.guis.pedidojpa.GUIEscogerPedido;
import presentacion.guis.pedidojpa.GUIModificarProductosPedidoJPA;
import presentacion.guis.pedidojpa.GUIPedidoJPA;
import presentacion.guis.producto.GUIAltaProducto;
import presentacion.guis.producto.GUIBajaProducto;
import presentacion.guis.producto.GUIErroresProducto;
import presentacion.guis.producto.GUIModificarProducto;
import presentacion.guis.producto.GUIProducto;
import presentacion.guis.productojpa.GUIAltaProductoJPA;
import presentacion.guis.productojpa.GUIBajaProductoJPA;
import presentacion.guis.productojpa.GUIDesvincularPizzaIngrediente;
import presentacion.guis.productojpa.GUIErroresProductoJPA;
import presentacion.guis.productojpa.GUIModificarProductoJPA;
import presentacion.guis.productojpa.GUIProductoJPA;
import presentacion.guis.productojpa.GUIVincularPizzaIngrediente;
import presentacion.guis.proveedor.GUIAltaProveedor;
import presentacion.guis.proveedor.GUIBajaProveedor;
import presentacion.guis.proveedor.GUIModificarProveedor;
import presentacion.guis.proveedor.GUIProveedor;
import presentacion.guis.turnojpa.GUIAltaTurnoJPA;
import presentacion.guis.turnojpa.GUIBajaTurnoJPA;
import presentacion.guis.turnojpa.GUIErroresTurnoJPA;
import presentacion.guis.turnojpa.GUIModificarTurnoJPA;
import presentacion.guis.turnojpa.GUITurnoJPA;
import presentacion.guis.venta.GUIAbrirVenta;
import presentacion.guis.venta.GUIDetallesVenta;
import presentacion.guis.venta.GUIDevolverVenta;
import presentacion.guis.venta.GUIErroresVenta;
import presentacion.guis.venta.GUIEscogerVenta;
import presentacion.guis.venta.GUIModificarProductosVenta;
import presentacion.guis.venta.GUIVenta;

public class FactoriaGUIImp extends FactoriaGUI {

	@Override
	public IGUI generateGUI(int evento) {
		switch (evento) {
		case Evento.GUI_PRINCIPAL:
			return new GUIPrincipal();
		case Evento.GUI_PRINCIPAL_DAO:
			return new GUIPrincipalDAO();
		case Evento.GUI_PRINCIPAL_JPA:
			return new GUIPrincipalJPA();
			
		// MARCA
		case Evento.GUI_MARCA:
		case Evento.LISTAR_MARCAS:
		case Evento.MOSTRAR_MARCA:
		case Evento.MOSTRAR_MARCA_NO_EXISTE:
			return new GUIMarca();
			
		case Evento.GUI_ALTA_MARCA:
		case Evento.ALTA_MARCA:
			return new GUIAltaMarca();
			
		case Evento.GUI_BAJA_MARCA:
		case Evento.BAJA_MARCA:
			return new GUIBajaMarca();
			
		case Evento.GUI_MODIFICAR_MARCA:
		case Evento.MODIFICAR_MARCA:
		case Evento.MODIFICAR_OBTENER_MARCA:
			return new GUIModificarMarca();
			
		case Evento.MARCA_NO_EXISTE:
		case Evento.MARCA_YA_INACTIVA:
		case Evento.MARCA_INACTIVA:
		case Evento.MARCA_CON_PRODUCTOS_ACTIVOS:
		case Evento.MARCA_CON_MISMO_NOMBRE:
			return new GUIErroresMarca();
		
		//Producto
		case Evento.GUI_PRODUCTO:
		case Evento.LISTAR_PRODUCTOS:
		case Evento.MOSTRAR_PRODUCTO:
		case Evento.MOSTRAR_PRODUCTO_NO_EXISTE:
		case Evento.LISTAR_PRODUCTOS_POR_MARCA:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA:
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR:
		case Evento.LISTAR_PRODUCTOS_POR_MARCA_NO_EXISTE:
		case Evento.LISTAR_PRODUCTOS_POR_MARCA_INACTIVA:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_INACTIVA:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS:
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_NO_EXISTE:
		case Evento.LISTAR_PRODUCTOS_POR_PROVEEDOR_INACTIVO:
		case Evento.PRODUCTO_MAS_VENDIDO:
			return new GUIProducto();
			
		case Evento.GUI_ALTA_PRODUCTO:
		case Evento.ALTA_PRODUCTO:
			return new GUIAltaProducto();
			
		case Evento.GUI_BAJA_PRODUCTO:
		case Evento.BAJA_PRODUCTO:
			return new GUIBajaProducto();
			
		
		case Evento.GUI_MODIFICAR_PRODUCTO:
			return new GUIModificarProducto();
		case Evento.MODIFICAR_PRODUCTO:
		case Evento.MODIFICAR_OBTENER_PRODUCTO:
			return new GUIModificarProducto();
		
		case Evento.PRODUCTO_NO_EXISTE:
		case Evento.PRODUCTO_YA_INACTIVO:
		case Evento.PRODUCTO_STOCK_NEGATIVO:
		case Evento.PRODUCTO_PRECIO_NEGATIVO:
		case Evento.PRODUCTO_VINCULACION_PROVEEDOR_ACTIVA:
		case Evento.PRODUCTO_NOMBRE_VACIO:
			return new GUIErroresProducto();
			
		// PROVEEDOR
		case Evento.GUI_PROVEEDOR:
		case Evento.LISTAR_PROVEEDOR:
		case Evento.LISTAR_PROVEEDORES_POR_PRODUCTO:
		case Evento.MOSTRAR_PROVEEDOR:
		case Evento.PROVEEDOR_MOSTRAR_NO_EXISTE:
		case Evento.LISTAR_PROVEEDORES_POR_PRODUCTO_PRODUCTO_NO_EXISTE:
			return new GUIProveedor();
			
		case Evento.GUI_ALTA_PROVEEDOR:
		case Evento.ALTA_PROVEEDOR:
		case Evento.PROVEEDOR_ALTA_FORMATO_NIF_ERRONEO:
		case Evento.PROVEEDOR_ALTA_NIF_REPETIDO:
			return new GUIAltaProveedor();
			
		case Evento.GUI_BAJA_PROVEEDOR:
		case Evento.BAJA_PROVEEDOR:
		case Evento.PROVEEDOR_BAJA_NO_EXISTE:
		case Evento.PROVEEDOR_BAJA_NO_ACTIVO:
		case Evento.PROVEEDOR_BAJA_CON_PRODUCTOS:
			return new GUIBajaProveedor();
			
		case Evento.GUI_MODIFICAR_PROVEEDOR:
		case Evento.MODIFICAR_PROVEEDOR:
		case Evento.MODIFICAR_OBTENER_PROVEEDOR:
		case Evento.PROVEEDOR_MODIFICAR_NO_ACTIVO:
		case Evento.PROVEEDOR_MODIFICAR_NO_EXISTE:
		case Evento.PROVEEDOR_MODIFICAR_FORMATO_ERRONEO:
			return new GUIModificarProveedor();
			
		// CLIENTE
		case Evento.GUI_ALTA_CLIENTE:
		case Evento.ALTA_CLIENTE:
			return new GUIAltaCliente();
			
		case Evento.GUI_BAJA_CLIENTE:
		case Evento.BAJA_CLIENTE:
			return new GUIBajaCliente();
			
		case Evento.GUI_MODIFICAR_CLIENTE:
		case Evento.MODIFICAR_CLIENTE:
		case Evento.MODIFICAR_OBTENER_CLIENTE:
			return new GUIModificarCliente();
			
			
		case Evento.CLIENTE_MODIFICAR_MAIL_REPETIDO:
		case Evento.CLIENTE_MODIFICAR_NO_ACTIVO:
		case Evento.CLIENTE_MODIFICAR_NO_EXISTE:
		case Evento.CLIENTE_MODIFICAR_DATOS_ERRONEOS:
		case Evento.CLIENTE_BAJA_CON_VENTAS:
		case Evento.CLIENTE_BAJA_NO_ACTIVO:
		case Evento.CLIENTE_BAJA_NO_EXISTE:
		case Evento.EmailExistente:
		case Evento.DatosErroneos:
			return new GUIErroresCliente();

			
		case Evento.GUI_CLIENTE:
		case Evento.MOSTRAR_CLIENTE:
		case Evento.LISTAR_CLIENTES:
		case Evento.CLIENTE_MOSTRAR_NO_EXISTE:
			return new GUICliente();
			
		
			
		// EMPLEADO
		case Evento.GUI_EMPLEADO:
		case Evento.MOSTRAR_EMPLEADO:
		case Evento.LISTAR_EMPLEADOS:
		case Evento.EMPLEADO_CON_MAS_VENTAS:
		case Evento.EMPLEADO_MOSTRAR_NO_EXISTE:
			return new GUIEmpleado();
			
		case Evento.GUI_ALTA_EMPLEADO:
		case Evento.ALTA_EMPLEADO:
		case Evento.EMPLEADO_ALTA_FORMATO_ERRONEO:
		case Evento.EMPLEADO_ALTA_DNI_REPETIDO:
			return new GUIAltaEmpleado();
			
		case Evento.GUI_BAJA_EMPLEADO:
		case Evento.BAJA_EMPLEADO:
		case Evento.EMPLEADO_BAJA_NO_EXISTE:
		case Evento.EMPLEADO_BAJA_NO_ACTIVO:
		case Evento.EMPLEADO_BAJA_CON_VENTAS:
			return new GUIBajaEmpleado();
			
		case Evento.MODIFICAR_EMPLEADO:
		case Evento.GUI_MODIFICAR_EMPLEADO:
		case Evento.MODIFICAR_OBTENER_EMPLEADO:
		case Evento.EMPLEADO_MODIFICAR_FORMATO_ERRONEO:
		case Evento.EMPLEADO_MODIFICAR_NO_ACTIVO:
		case Evento.EMPLEADO_MODIFICAR_NO_EXISTENTE:
		case Evento.EMPLEADO_MODIFICAR_DNI_INVALIDO:
			return new GUIModificarEmpleado();
				
		case Evento.EMPLEADO_DNI_FORMATO_ERRONEO:
		case Evento.EMPLEADO_HORAS_EXTRA_NEGATIVO:
		case Evento.EMPLEADO_NUM_HORAS_NEGATIVO:
		case Evento.EMPLEADO_SALARIO_NEGATIVO:
			return new GUIErroresEmpleado();
			
		// LINEAPROVEEDORPRODUCTO
		case Evento.GUI_VINCULAR_PROVEEDOR_PRODUCTO:
		case Evento.VINCULAR_PROVEEDOR_PRODUCTO:
		case Evento.VINCULAR_PROV_PROD_PRODUCTO_NO_EXISTE:
		case Evento.VINCULAR_PROV_PROD_PRODUCTO_NO_ACTIVO:
		case Evento.VINCULAR_PROV_PROD_PROVEEDOR_NO_EXISTE:
		case Evento.VINCULAR_PROV_PROD_PROVEEDOR_NO_ACTIVO:
		case Evento.VINCULAR_PROVEEDOR_PRODUCTO_YA_EXISTE:
			return new GUIVincularProveedorProducto();
			
		case Evento.GUI_DESVINCULAR_PROVEEDOR_PRODUCTO:
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO:
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO_NO_EXISTE:
		case Evento.DESVINCULAR_PROVEEDOR_PRODUCTO_YA_INACTIVO:
			return new GUIDesvincularProveedorProducto();
			
		//Venta		
		case Evento.GUI_VENTA:
		case Evento.LISTAR_VENTAS:
		case Evento.MOSTRAR_VENTA:
		case Evento.LISTAR_VENTAS_POR_EMPLEADO:
		case Evento.LISTAR_VENTAS_POR_CLIENTE:
			return new GUIVenta();
			
		
		case Evento.GUI_ABRIR_VENTA:
			return new GUIAbrirVenta();
			
			
		case Evento.GUI_MODIFICAR_PRODUCTOS_VENTA:
		case Evento.ALTA_VENTA:
			return new GUIModificarProductosVenta();
			
		case Evento.GUI_MODIFICAR_VENTA:
			return new GUIDevolverVenta();
			
		case Evento.GUI_ESCOGER_VENTA:
			return new GUIEscogerVenta();
			
		case Evento.MODIFICAR_VENTA_ESCOGER_PRODUCTOS:
		case Evento.DEVOLVER_VENTA:
			return new GUIDevolverVenta();
			
		case Evento.GUI_DETALLES_VENTA:
		case Evento.DETALLES_VENTA:
			return new GUIDetallesVenta();
			
		case Evento.ALTA_VENTA_CLIENTE_NO_EXISTE:	
		case Evento.ALTA_VENTA_CLIENTE_INACTIVO:
		case Evento.ALTA_VENTA_EMPLEADO_NO_EXISTE:
		case Evento.ALTA_VENTA_EMPLEADO_INACTIVO:
		case Evento.ALTA_VENTA_PRODUCTO_NO_EXISTE:
		case Evento.ALTA_VENTA_PRODUCTO_INACTIVO:
		case Evento.ALTA_VENTA_SIN_EXISTENCIAS:
		case Evento.VENTA_NO_EXISTE:
		case Evento.VENTA_LISTAR_SIN_VENTAS:
		case Evento.DEVOLVER_VENTA_PRODUCTO_NO_EN_LA_VENTA:
		case Evento.DEVOLVER_VENTA_CANTIDAD_EXCEDIDA:
		case Evento.DEVOLVER_VENTA_CANTIDAD_MENOR_QUE_1:
		case Evento.VENTA_LISTAR_POR_EMPLEADO_NO_EXISTE:
		case Evento.VENTA_LISTAR_POR_EMPLEADO_NO_ACTIVO:
		case Evento.VENTA_LISTAR_POR_EMPLEADO_SIN_VENTAS:
		case Evento.VENTA_LISTAR_POR_CLIENTE_NO_EXISTE:
		case Evento.VENTA_LISTAR_POR_CLIENTE_NO_ACTIVO:
		case Evento.VENTA_LISTAR_POR_CLIENTE_SIN_VENTAS:
		case Evento.DEVOLVER_VENTA_PRODUCTO_NO_EXISTE:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS_DEVOLVER:
		case Evento.LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE_DEVOLVER:
			return new GUIErroresVenta();

		// JPA

		// Ingrediente JPA
		case Evento.GUI_INGREDIENTE_JPA:
		case Evento.LISTAR_INGREDIENTES_JPA:
		case Evento.MOSTRAR_INGREDIENTE_JPA:
		case Evento.INGREDIENTE_JPA_MOSTRAR_NO_EXISTE:
		case Evento.LISTAR_INGREDIENTES_JPA_POR_PIZZA:
		case Evento.INGREDIENTE_JPA_LISTAR_PIZZA_NO_EXISTE:
			return new GUIIngredienteJPA();
			
		case Evento.GUI_ALTA_INGREDIENTE_JPA:
		case Evento.ALTA_INGREDIENTE_JPA:
			return new GUIAltaIngredienteJPA();
		case Evento.GUI_BAJA_INGREDIENTE_JPA:
		case Evento.BAJA_INGREDIENTE_JPA:
			return new GUIBajaIngredienteJPA();
			
		case Evento.GUI_MODIFICAR_INGREDIENTE_JPA:
		case Evento.MODIFICAR_INGREDIENTE_JPA:
		case Evento.MODIFICAR_OBTENER_INGREDIENTE_JPA:
			return new GUIModificarIngredienteJPA();
			
		case Evento.INGREDIENTE_JPA_NO_EXISTE:
		case Evento.INGREDIENTE_NOMBRE_VACIO:
		case Evento.INGREDIENTE_YA_DADO_DE_ALTA:
		case Evento.INGREDIENTE_YA_DADO_DE_BAJA:
		case Evento.INGREDIENTE_JPA_FORMATO_NOMBRE_ERRONEO:
		case Evento.INGREDIENTE_JPA_NO_ACTIVO:
		case Evento.INGREDIENTE_NOMBRE_DUPLICADO:
			return new GUIErroresIngredienteJPA();
			
		// Producto JPA
		case Evento.GUI_PRODUCTO_JPA:
		case Evento.MOSTRAR_PRODUCTO_JPA:
		case Evento.LISTAR_PRODUCTOS_JPA:
		case Evento.LISTAR_PRODUCTOS_POR_PEDIDO_JPA:
		case Evento.MOSTRAR_PRODUCTO_JPA_NO_EXISTE:
		case Evento.MOSTRAR_TIPO_PRODUCTO_JPA_DESCONOCIDO:
		case Evento.LISTAR_PIZZAS_POR_INGREDIENTE:
		case Evento.INGREDIENTE_JPA_NO_EXISTE_LISTAR_PIZZAS_POR_INGREDIENTE:
			return new GUIProductoJPA();
			
			
		case Evento.GUI_ALTA_PRODUCTO_JPA:
		case Evento.ALTA_PRODUCTO_JPA:
			return new GUIAltaProductoJPA();
			
			
		case Evento.GUI_BAJA_PRODUCTO_JPA:
		case Evento.BAJA_PRODUCTO_JPA:
		case Evento.PRODUCTO_BAJA_JPA_NO_EXISTE:
		case Evento.PRODUCTO_BAJA_JPA_YA_INACTIVO:
		case Evento.PRODUCTO_BAJA_JPA_CON_INGREDIENTES_ACTIVOS:
			return new GUIBajaProductoJPA();
			
		case Evento.MODIFICAR_OBTENER_PRODUCTO_JPA:
		case Evento.MODIFICAR_PRODUCTO_JPA:
		case Evento.GUI_MODIFICAR_PRODUCTO_JPA:
		case Evento.PRODUCTO_JPA_NO_EXISTE:
		case Evento.PRODUCTO_JPA_NOMBRE_DUPLICADO:
			return new GUIModificarProductoJPA();
			
			
		case Evento.PRODUCTO_JPA_STOCK_NEGATIVO:
		case Evento.PRODUCTO_JPA_PRECIO_NEGATIVO:
			return new GUIErroresProductoJPA();
		
		case Evento.GUI_PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ENCONTRADO:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ACTIVA:
		case Evento.PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_YA_ASIGNADO:
			return new GUIVincularPizzaIngrediente();
			
			
			
			
		case Evento.GUI_PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ENCONTRADO:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ACTIVA:
		case Evento.PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ASIGNADA:
			return new GUIDesvincularPizzaIngrediente();
			
		
		
		// Turno JPA
		case Evento.GUI_TURNO_JPA:
		case Evento.MOSTRAR_TURNO_JPA:
		case Evento.LISTAR_TURNO_JPA:
		case Evento.TURNO_JPA_MOSTRAR_NO_EXISTE:
			return new GUITurnoJPA();
		case Evento.GUI_ALTA_TURNO_JPA:
		case Evento.ALTA_TURNO_JPA:
		case Evento.TURNO_JPA_YA_EXISTE:
			return new GUIAltaTurnoJPA();
			//return new GUIAltaTurnoJPA();
		case Evento.GUI_BAJA_TURNO_JPA:
		case Evento.BAJA_TURNO_JPA:
			return new GUIBajaTurnoJPA();
		case Evento.GUI_MODIFICAR_TURNO_JPA:
		case Evento.MODIFICAR_OBTENER_TURNO_JPA:
		case Evento.MODIFICAR_TURNO_JPA:
			return new GUIModificarTurnoJPA();
			
		case Evento.TURNO_JPA_NO_EXISTE:
		case Evento.TURNO_JPA_CON_EMPLEADOS_ACTIVOS:
		case Evento.TURNO_JPA_YA_DADO_BAJA:
		case Evento.TURNO_JPA_NO_ACTIVO:
			return new GUIErroresTurnoJPA();
			
		// Empleado JPA
		case Evento.GUI_EMPLEADO_JPA:
		case Evento.MOSTRAR_EMPLEADO_JPA:
		case Evento.LISTAR_EMPLEADOS_JPA:
		case Evento.LISTAR_EMPLEADOS_JPA_POR_ID_TURNO:
			return new GUIEmpleadoJPA();
			
		case Evento.GUI_BAJA_EMPLEADO_JPA:
		case Evento.BAJA_EMPLEADO_JPA:
			return new GUIBajaEmpleadoJPA();
			
			
		case Evento.GUI_ALTA_EMPLEADO_JPA:
		case Evento.ALTA_EMPLEADO_JPA:
			return new GUIAltaEmpleadoJPA();
		case Evento.GUI_MODIFICAR_EMPLEADO_JPA:
		case Evento.MODIFICAR_EMPLEADO_JPA:
		case Evento.MODIFICAR_OBTENER_EMPLEADO_JPA:
			return new GUIModificarEmpleadoJPA();
			
		case Evento.GUI_CALCULAR_NOMINA_TURNO:
		case Evento.CALCULAR_NOMINA_TURNO:
		case Evento.CALCULAR_NOMINA_NO_POSITIVO:
			
			return new GUICalcularNominaPorTurno();
			
		/*case Evento.TURNO_JPA_NO_EXISTE:
	 
		case Evento.TURNO_JPA_NO_ACTIVO:*/
	
		case Evento.EMPLEADO_ALTA_DNI_REPETIDO_JPA:
			
		case Evento.EMPLEADO_BAJA_NO_EXISTE_JPA:
			
		case Evento.EMPLEADO_BAJA_NO_ACTIVO_JPA:
		
		case Evento.EMPLEADO_JPA_YA_EXISTE:
			
			
		case Evento.EMPLEADO_MODIFICAR_NO_EXISTE_JPA:
			
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_EXISTE:
			
		case Evento.EMPLEADO_JPA_NO_EXISTE:
			
			
		case Evento.CALCULAR_NOMINA_TURNO_JPA_NO_ACTIVO:
			
			
		case Evento.CALCULAR_NOMINA_TURNO_SIN_EMPLEADOS:
		
		case Evento.EMPLEADO_SALARIO_NEGATIVO_JPA:
			
		case Evento.EMPLEADO_DNI_FORMATO_ERRONEO_JPA:
		
		case Evento.EMPLEADO_NUMHORAS_NEGATIVO_JPA:
			
		case Evento.EMPLEADO_NUMHORASExtra_NEGATIVO_JPA:

			
			return new GUIErroresEmpleadoJPA();
			

			

			
		// Cliente JPA
		case Evento.GUI_CLIENTE_JPA:
		case Evento.LISTAR_CLIENTE_JPA:
		case Evento.MOSTRAR_CLIENTE_JPA:
			return new GUIClienteJPA();
		case Evento.GUI_MODIFICAR_CLIENTE_JPA:
		case Evento.MODIFICAR_CLIENTE_JPA:
		case Evento.MODIFICAR_OBTENER_CLIENTE_JPA:
			return new GUIModificarClienteJPA();
		case Evento.GUI_ALTA_CLIENTE_JPA:
		case Evento.ALTA_CLIENTE_JPA:
			return new GUIAltaClienteJPA();
		case Evento.GUI_BAJA_CLIENTE_JPA:
		case Evento.BAJA_CLIENTE_JPA:
			return new GUIBajaClienteJPA();
		case Evento.CLIENTESJPA_DNI_YA_EXISTE:
			
		case Evento.CLIENTE_JPA_NO_EXISTE:
			
		case Evento.CLIENTE_JPA_NO_ACTIVO:
			return new GUIErroresClienteJPA();
			
		// Pedido JPA
		case Evento.GUI_PEDIDO_JPA:
		case Evento.PEDIDO_LISTAR:
		case Evento.PEDIDO_MOSTRAR:
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO:
		case Evento.PEDIDO_LISTAR_POR_CLIENTE:
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO:
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_NO_ENCONTRADO:
		case Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_NO_ENCONTRADO:
		case Evento.PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_SIN_PEDIDOS:
		case Evento.PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_SIN_PEDIDOS:
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ACTIVO:
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO_EMPLEADO_SIN_PEDIDOS:
		case Evento.PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ENCONTRADO:
		case Evento.PEDIDO_MOSTRAR_NO_ENCONTRADO:
			return new GUIPedidoJPA();
			
		
		case Evento.GUI_DETALLES_PEDIDO:
		case Evento.DETALLES_PEDIDO:
			return new GUIDetallesPedido();
			
		case Evento.GUI_ABRIR_PEDIDO_JPA:
			return new GUIAbrirPedidoJPA();
			
		case Evento.GUI_MODIFICAR_PRODUCTOS_PEDIDO_JPA:
		case Evento.ALTA_PEDIDO_JPA:
		case Evento.PEDIDO_ABRIR_EMPLEADO_NO_ENCONTRADO: 
		case Evento.PEDIDO_ABRIR_EMPLEADO_NO_ACTIVO: 
		case Evento.PEDIDO_ABRIR_CLIENTE_NO_ENCONTRADO: 
		case Evento.PEDIDO_ABRIR_CLIENTE_NO_ACTIVO: 
		case Evento.PEDIDO_ABRIR_SIN_PRODUCTOS: 
		case Evento.PEDIDO_ABRIR_PRODUCTO_DUPLICADO: 
		case Evento.PEDIDO_PRODUCTO_NO_EXISTE: 
		case Evento.PEDIDO_PRODUCTO_NO_ACTIVO: 
		case Evento.PEDIDO_SIN_EXISTENCIAS:
			return new GUIModificarProductosPedidoJPA();
			
		case Evento.GUI_ESCOGER_PEDIDO:
			return new GUIEscogerPedido();
			
		case Evento.MODIFICAR_PEDIDO_ESCOGER_PRODUCTOS:
		case Evento.DEVOLVER_PEDIDO:
		case Evento.LISTAR_PRODUCTOS_POR_PEDIDO_NO_EXISTE_DEVOLVER:
		case Evento.LISTAR_PRODUCTOS_POR_PEDIDO_SIN_PRODUCTOS_DEVOLVER:
		case Evento.DEVOLVER_PEDIDO_CANTIDAD_EXCEDIDA:
		case Evento.DEVOLVER_PEDIDO_PRODUCTO_NO_EN_EL_PEDIDO:
		case Evento.DEVOLVER_PEDIDO_CANTIDAD_MENOR_QUE_1:
		case Evento.DEVOLVER_PEDIDO_PRODUCTO_NO_EXISTE:
		case Evento.DEVOLVER_PEDIDO_NO_ENCONTRADO:
			return new GUIDevolverPedido();
			
		case Evento.PEDIDO_NO_EXISTE:
			return new GUIErroresPedido();
			
		default:
			return null;
			
		}
	}

}
