package presentacion.controller;

public class Evento {
	public static final int GUI_PRINCIPAL = 0;
	public static final int GUI_PRINCIPAL_DAO = 1;
	public static final int GUI_PRINCIPAL_JPA = 2;
	
	// [1000-1999] Eventos Marca (DAO)
	public static final int MARCA_NO_EXISTE = -1001;
	public static final int MARCA_INACTIVA = -1002;
	public static final int MARCA_YA_DADA_ALTA = -1003;
	public static final int MARCA_FORMATO_NOMBRE_ERRONEO = -1004;
	public static final int MARCA_YA_INACTIVA = -1005;
	public static final int MARCA_CON_PRODUCTOS_ACTIVOS = -1006;
	public static final int MARCA_CON_MISMO_NOMBRE = -1007;
	public static final int MARCA_MODIFICAR_NO_ACTIVO = -1008;
	
	// Eventos GUIMarca
	public static final int GUI_MARCA = 1500;
	public static final int GUI_ALTA_MARCA = 1501;
	public static final int GUI_MODIFICAR_MARCA = 1502;
	public static final int GUI_BAJA_MARCA = 1503;
	
	public static final int ALTA_MARCA = 1601;
	public static final int MODIFICAR_MARCA = 1602;
	public static final int LISTAR_MARCAS = 1603;
	public static final int MOSTRAR_MARCA = 1604;
	public static final int MODIFICAR_OBTENER_MARCA = 1605;
	public static final int BAJA_MARCA = 1606;
	
	public static final int BAJA_MARCA_NO_EXISTE = 1700;
	public static final int BAJA_MARCA_NO_ACTIVA = 1701;
	public static final int MOSTRAR_MARCA_NO_EXISTE = 1702;
	
	// [2000-2999] Eventos Proveedor
	public static final int ALTA_PROVEEDOR = 2000;
	public static final int BAJA_PROVEEDOR = 2001;
	public static final int MODIFICAR_PROVEEDOR = 2002;
	public static final int MODIFICAR_OBTENER_PROVEEDOR = 2003;
	public static final int MOSTRAR_PROVEEDOR = 2045;
	public static final int LISTAR_PROVEEDOR = 2005;
	public static final int LISTAR_PROVEEDORES_POR_PRODUCTO = 2006;

	// Eventos GUIProovedor
	public static final int GUI_PROVEEDOR = 2500;
	public static final int GUI_MODIFICAR_PROVEEDOR = 2501;
	public static final int GUI_BAJA_PROVEEDOR = 2502;
	public static final int GUI_ALTA_PROVEEDOR = 2503;
	
	
	public static final int PROVEEDOR_ALTA_FORMATO_NIF_ERRONEO = 2700;
	public static final int PROVEEDOR_ALTA_NIF_REPETIDO = 2701;
	public static final int PROVEEDOR_FORMATO_NOMBRE_ERRONEO = 2702;
	public static final int PROVEEDOR_FORMATO_CONTACTO_ERRONEO = 2703;
	public static final int PROVEEDOR_BAJA_NO_EXISTE = 2704;
	public static final int PROVEEDOR_BAJA_NO_ACTIVO = 2705;
	public static final int PROVEEDOR_BAJA_CON_PRODUCTOS = 2706;
	public static final int PROVEEDOR_MODIFICAR_FORMATO_ERRONEO = 2707;
	public static final int PROVEEDOR_MODIFICAR_NO_EXISTE = 2708;
	public static final int PROVEEDOR_MODIFICAR_NO_ACTIVO = 2709;
	public static final int PROVEEDOR_MOSTRAR_NO_EXISTE = 2710;
	public static final int PROVEEDOR_VINCULACION_PRODUCTO_ACTIVA = 2711;
	public static final int ProveedorNoExiste = 2800;
	public static final int LISTAR_PROVEEDORES_POR_PRODUCTO_PRODUCTO_NO_EXISTE = 2801;
	
	
	// [3000-3999] Eventos Producto (DAO)
	public static final int PRODUCTO_NO_EXISTE = -3001;
	public static final int ProductoYaActivo = -3002;
	public static final int PRODUCTO_INACTIVO = -3003;
	public static final int PRODUCTO_YA_INACTIVO = -3004;
	public static final int PRODUCTO_STOCK_NEGATIVO = -3600;
	public static final int PRODUCTO_PRECIO_NEGATIVO = -3601;	
	public static final int MarcaNoExisteParaProducto = 3100;
	public static final int MarcaDadaBajaParaProducto = 3101;
	public static final int FacturaNoExisteParaProducto = 3102;
	public static final int FacturaDadaBajaParaProducto = 3103;
	public static final int ProveedorNoExisteParaProducto = 3104;
	public static final int ProveedorDadoBajaParaProducto = 3105;
	public static final int MOSTRAR_PRODUCTO_NO_EXISTE = 3106;
	public static final int LISTAR_PRODUCTOS_POR_MARCA_NO_EXISTE = 3107;
	public static final int LISTAR_PRODUCTOS_POR_MARCA_INACTIVA = 3108;
	public static final int LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE = 3571;
	public static final int LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS = 3572;
	public static final int LISTAR_PRODUCTOS_POR_VENTA_INACTIVA = 3573;
	public static final int LISTAR_PRODUCTOS_POR_PROVEEDOR_NO_EXISTE = 3574;
	public static final int LISTAR_PRODUCTOS_POR_PROVEEDOR_INACTIVO = 3575;
	public static final int PRODUCTO_MODIFICAR_NO_ACTIVO = 3576;
	public static final int PRODUCTO_NOMBRE_VACIO = 3577;
	
	
	public static final int PRODUCTO_VINCULACION_PROVEEDOR_ACTIVA = -3578;
	
	// Eventos GUIProducto
	public static final int GUI_PRODUCTO = 3500;
	public static final int GUI_ALTA_PRODUCTO = 3501;
	public static final int GUI_MODIFICAR_PRODUCTO = 3504;
	public static final int GUI_BAJA_PRODUCTO = 3505;

	public static final int MOSTRAR_PRODUCTO = 3530;
	public static final int BAJA_PRODUCTO = 3540;
	public static final int ALTA_PRODUCTO = 3550;
	public static final int MODIFICAR_PRODUCTO = 3560;
	public static final int MODIFICAR_OBTENER_PRODUCTO = 3561;
	public static final int LISTAR_PRODUCTOS = 3570;
	public static final int LISTAR_PRODUCTOS_POR_VENTA = 3580;
	public static final int LISTAR_PRODUCTOS_POR_MARCA = 3590;
	public static final int LISTAR_PRODUCTOS_POR_PROVEEDOR = 3591;
	public static final int PRODUCTO_MAS_VENDIDO = 3592;
	
	

	
	public static final int DESVINCULAR_PRODUCTOS = 3580;
	public static final int DESVINCULAR_PRODUCTOS_VENTA_VENTA_INEXISTENTE = 3581;
	public static final int DESVINCULAR_PRODUCTOS_VENTA_VENTA_INACTIVA = 3582;
	public static final int DESVINCULAR_PRODUCTOS_VENTA_PRODUCTO_INEXISTENTE = 3583;
	public static final int DESVINCULAR_PRODUCTOS_VENTA_PRODUCTO_INACTIVA = 3584;
	public static final int DESVINCULAR_PRODUCTOS_VENTA_NO_VINCULADO = 3585;
	public static final int PRODUCTO_FORMATO_ERRONEO = 3586;
	
	// [4000-4999] Eventos Empleado (DAO)
	
	public static final int EMPLEADO_ALTA_DNI_REPETIDO = 4101;
	
	public static final int EMPLEADO_ALTA_FORMATO_ERRONEO = 4102;
	
	public static final int EMPLEADO_BAJA_NO_EXISTE = 4201;
	
	public static final int EMPLEADO_BAJA_NO_ACTIVO = 4202;

	public static final int EMPLEADO_BAJA_CON_VENTAS = 4203;
	
	public static final int EMPLEADO_MOSTRAR_NO_EXISTE = 4301;
	
	public static final int EMPLEADO_MODIFICAR_FORMATO_ERRONEO = 4401;
	
	public static final int EMPLEADO_MODIFICAR_NO_ACTIVO = 4402;
	
	public static final int EMPLEADO_MODIFICAR_NO_EXISTENTE = 4403;	

	public static final int EMPLEADO_MODIFICAR_DNI_INVALIDO = 4404;	
	
	public static final int ALTA_EMPLEADO = 4450;
	
	public static final int BAJA_EMPLEADO = 4451;
	
	public static final int LISTAR_EMPLEADOS = 4452;
	
	public static final int MOSTRAR_EMPLEADO = 4453;
	
	public static final int MODIFICAR_EMPLEADO = 4454;
	
	public static final int MODIFICAR_OBTENER_EMPLEADO = 4455;
	
	public static final int EMPLEADO_CON_MAS_VENTAS = 4456;
	
	
	public static final int EMPLEADO_DNI_FORMATO_ERRONEO = -4456;
	public static final int EMPLEADO_SALARIO_NEGATIVO = -4557;
	public static final int EMPLEADO_NUM_HORAS_NEGATIVO = -4558;
	public static final int EMPLEADO_HORAS_EXTRA_NEGATIVO = -4559;
	
	//AQUI eventos gui empleados 4600-4699
	public static final int GUI_EMPLEADO = 4500;
	
	public static final int GUI_ALTA_EMPLEADO = 4501;	
	
	public static final int GUI_BAJA_EMPLEADO = 4502;
	
	public static final int GUI_MODIFICAR_EMPLEADO = 4601;
	
	// [5000-5999] Eventos Cliente (DAO)
	public static final int EmailExistente = 5000;
	public static final int DatosErroneos = 5001;
	public static final int CLIENTE_BAJA_NO_EXISTE = 5002;
	public static final int CLIENTE_BAJA_NO_ACTIVO = 5003;
	public static final int CLIENTE_BAJA_CON_VENTAS = 5004;
	public static final int CLIENTE_MODIFICAR_NO_EXISTE = 5005;
	public static final int CLIENTE_MODIFICAR_NO_ACTIVO = 5006;
	public static final int CLIENTE_MODIFICAR_DATOS_ERRONEOS = 5100;
	public static final int CLIENTE_MODIFICAR_MAIL_REPETIDO = 5007;
	public static final int CLIENTE_MOSTRAR_NO_EXISTE = 5008;
	public static final int CLIENTE_MODIFICAR_MAIL_NO_EXISTENTE = 5101;

	
	public static final int ALTA_CLIENTE = 5010;
	public static final int BAJA_CLIENTE = 5011;
	public static final int ACTIVAR_CLIENTE = 5012;
	public static final int MODIFICAR_CLIENTE = 5013;
	public static final int MODIFICAR_OBTENER_CLIENTE = 5014;
	public static final int MOSTRAR_CLIENTE = 5015;
	public static final int LISTAR_CLIENTES = 5016;
	
	// Eventos GUICliente
	public static final int GUI_CLIENTE = 5500;
	public static final int GUI_ALTA_CLIENTE = 5501;
	public static final int GUI_BAJA_CLIENTE = 5502;
	public static final int GUI_ACTIVAR_CLIENTE = 5503;
	public static final int GUI_MODIFICAR_CLIENTE = 5504;
	
	// [6000-6999] Eventos Venta (DAO)

	public static final int ALTA_VENTA = 6010;
	
	public static final int ALTA_VENTA_CLIENTE_NO_EXISTE = 6011;
	
	public static final int ALTA_VENTA_CLIENTE_INACTIVO = 6012;
	
	public static final int ALTA_VENTA_EMPLEADO_NO_EXISTE = 6013;
	
	public static final int ALTA_VENTA_EMPLEADO_INACTIVO = 6014;
	
	public static final int ALTA_VENTA_PRODUCTO_NO_EXISTE = 6015;
	
	public static final int ALTA_VENTA_PRODUCTO_INACTIVO = 6016;
	
	public static final int ALTA_VENTA_SIN_EXISTENCIAS = 6017;

	public static final int ABRIR_VENTA = 6020;
	
	//MODIFICAR VENTA
	
	public static final int DEVOLVER_VENTA = 6030;
	
	public static final int DEVOLVER_VENTA_PRODUCTO_NO_EXISTE = 6031;

	public static final int DEVOLVER_VENTA_PRODUCTO_INACTIVO = 6032;

	public static final int DEVOLVER_VENTA_SIN_EXISTENCIAS = 6033;
	
	public static final int DEVOLVER_VENTA_CLIENTE_NO_EXISTE = 6034;

	public static final int DEVOLVER_VENTA_CLIENTE_INACTIVO = 6035;

	public static final int DEVOLVER_VENTA_EMPLEADO_NO_EXISTE = 6036;

	public static final int DEVOLVER_VENTA_EMPLEADO_INACTIVO = 6037;
	
	public static final int DEVOLVER_VENTA_PRODUCTO_NO_EN_LA_VENTA = 6038;

	public static final int DEVOLVER_VENTA_CANTIDAD_EXCEDIDA = 6039;
	
	public static final int DEVOLVER_VENTA_CANTIDAD_MENOR_QUE_1 = -6031;

	

	// AÑADIR PRODUCTOS A LA VENTA

	public static final int AÑADIR_PRODUCTOS_VENTA = 6040;
	
	// LISTAR VENTAS POR EMPLEADO
	
	public static final int LISTAR_VENTAS_POR_EMPLEADO = 6050;
	
	public static final int VENTA_LISTAR_POR_EMPLEADO_NO_EXISTE = 6051;
	
	public static final int VENTA_LISTAR_POR_EMPLEADO_NO_ACTIVO = 6052;
	
	public static final int VENTA_LISTAR_POR_EMPLEADO_SIN_VENTAS = 6053;
	
	// LISTAR VENTAS POR CLIENTE
	
	public static final int LISTAR_VENTAS_POR_CLIENTE = 6060;
	
	public static final int VENTA_LISTAR_POR_CLIENTE_NO_EXISTE = 6061;
	
	public static final int VENTA_LISTAR_POR_CLIENTE_NO_ACTIVO = 6062;
	
	public static final int VENTA_LISTAR_POR_CLIENTE_SIN_VENTAS = 6063;


	
	public static final int CERRAR_VENTA = 6070;

	public static final int MODIFICAR_VENTA_ESCOGER_PRODUCTOS = 6080;
	
	public static final int MOSTRAR_VENTA = 6090;
	
	public static final int ELIMINAR_PRODUCTOS_VENTA = 6100;
	
	public static final int DETALLES_VENTA = 6101;
	
	public static final int VENTA_LISTAR_SIN_VENTAS = 6117;
	
	public static final int VENTA_NO_EXISTE = 6118;
	
	public static final int LISTAR_PRODUCTOS_POR_VENTA_SIN_PRODUCTOS_DEVOLVER = 6121;

	public static final int LISTAR_PRODUCTOS_POR_VENTA_NO_EXISTE_DEVOLVER = 6122;
	

	
	

	// Eventos GUI_VENTA
	public static final int GUI_VENTA = 6500;
	
	public static final int GUI_ABRIR_VENTA = 6510;
	
	public static final int GUI_MODIFICAR_PRODUCTOS_VENTA = 6520;

	public static final int GUI_AÑADIR_PRODUCTO_VENTA = 6530;
	
	public static final int GUI_ELIMINAR_PRODUCTO_VENTA = 6540;

	public static final int GUI_MODIFICAR_VENTA = 6550;
	
	public static final int GUI_ESCOGER_VENTA = 6551;

	public static final int GUI_DETALLES_VENTA = 6552;
	
	public static final int LISTAR_VENTAS = 6560;

	
	// Eventos LineaProveedorProducto
	public static final int VINCULAR_PROVEEDOR_PRODUCTO = 7000;
	public static final int DESVINCULAR_PROVEEDOR_PRODUCTO = 7001;
	
	// Eventos GUILineaProveedorProducto
	public static final int GUI_VINCULAR_PROVEEDOR_PRODUCTO = 7500;
	public static final int GUI_DESVINCULAR_PROVEEDOR_PRODUCTO = 7501;

	public static final int VINCULAR_PROVEEDOR_PRODUCTO_YA_EXISTE = 7600;
	public static final int DESVINCULAR_PROVEEDOR_PRODUCTO_NO_EXISTE = 7601;
	public static final int DESVINCULAR_PROVEEDOR_PRODUCTO_YA_INACTIVO = 7602;
	public static final int VINCULAR_PROV_PROD_PRODUCTO_NO_EXISTE = 7603;
	public static final int VINCULAR_PROV_PROD_PRODUCTO_NO_ACTIVO = 7604;
	public static final int VINCULAR_PROV_PROD_PROVEEDOR_NO_EXISTE = 7605;
	public static final int VINCULAR_PROV_PROD_PROVEEDOR_NO_ACTIVO = 7606;
	
	// [8000-8999] Eventos Ingrediente (DAO)
	public static final int INGREDIENTE_NO_EXISTE = -8001;
	public static final int INGREDIENTE_YA_DADO_DE_ALTA = -8003;
	public static final int INGREDIENTE_YA_DADO_DE_BAJA = -8004;	
	public static final int INGREDIENTE_MODIFICAR_NO_ACTIVO = 8576;
	public static final int INGREDIENTE_NOMBRE_VACIO = 8577;
	public static final int INGREDIENTE_NOMBRE_DUPLICADO = 8578;

	
	// [9000-9999] Eventos Pizza (DAO)
	public static final int PIZZA_NO_EXISTE = -9001;
		
	
	// EVENTOS INGREDIENTE JPA [10000-10999]
	public static final int GUI_INGREDIENTE_JPA = 10000;
	public static final int GUI_ALTA_INGREDIENTE_JPA = 10001;
	public static final int GUI_BAJA_INGREDIENTE_JPA = 10002;
	public static final int GUI_MODIFICAR_INGREDIENTE_JPA = 10003;
	
	public static final int ALTA_INGREDIENTE_JPA = 10300;
	public static final int BAJA_INGREDIENTE_JPA = 10301;
	public static final int LISTAR_INGREDIENTES_JPA = 10302;
	public static final int MOSTRAR_INGREDIENTE_JPA = 10303;
	public static final int LISTAR_INGREDIENTES_JPA_POR_PIZZA = 10304;
	public static final int MODIFICAR_OBTENER_INGREDIENTE_JPA = 10305;
	public static final int MODIFICAR_INGREDIENTE_JPA = 10306;
	
	public static final int INGREDIENTE_JPA_NO_EXISTE = 10600;
	public static final int INGREDIENTE_JPA_MOSTRAR_NO_EXISTE = 106001;
	public static final int INGREDIENTE_JPA_LISTAR_PIZZA_NO_EXISTE = 106002;
	public static final int INGREDIENTE_JPA_NO_ACTIVO = 106003;
	public static final int INGREDIENTE_JPA_FORMATO_NOMBRE_ERRONEO = 106004;
	
	

	
	// EVENTOS PRODUCTO JPA [11000-11999]
	public static final int GUI_PRODUCTO_JPA = 11000;
	public static final int GUI_ALTA_PRODUCTO_JPA = 11001;
	public static final int GUI_BAJA_PRODUCTO_JPA = 11002;
	public static final int GUI_MODIFICAR_PRODUCTO_JPA = 11037;
	public static final int GUI_PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE = 110017;
	public static final int GUI_PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE = 110018;
	
	public static final int ALTA_PRODUCTO_JPA = 11011;
	public static final int BAJA_PRODUCTO_JPA = 11012;
	public static final int MODIFICAR_PRODUCTO_JPA = 11038;
	public static final int MODIFICAR_OBTENER_PRODUCTO_JPA = 11039;
	public static final int LISTAR_PRODUCTOS_JPA = 11013;
	public static final int MOSTRAR_PRODUCTO_JPA = 11014;
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE = 11015;
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE = 11016;
	public static final int LISTAR_PIZZAS_POR_INGREDIENTE = 11017;
	public static final int INGREDIENTE_JPA_NO_EXISTE_LISTAR_PIZZAS_POR_INGREDIENTE = 11018;
	
	public static final int PRODUCTO_JPA_PRECIO_NEGATIVO = 11019;
	public static final int PRODUCTO_JPA_STOCK_NEGATIVO = 11020;

	
	//Listar Producto por Pedido
	public static final int LISTAR_PRODUCTOS_POR_PEDIDO_JPA = 110019;

	
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO = 11201; 
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO = 11202; 
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ENCONTRADO = 11203; 
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_PIZZA_NO_ACTIVA = 11204;
	public static final int PRODUCTO_JPA_VINCULAR_PIZZA_INGREDIENTE_YA_ASIGNADO = 11205;
	
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ENCONTRADO = 11301;
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_INGREDIENTE_NO_ACTIVO = 11302;
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ENCONTRADO = 11303;
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ACTIVA = 11304;
	public static final int PRODUCTO_JPA_DESVINCULAR_PIZZA_PIZZA_NO_ASIGNADA = 11305;
	
	
	public static final int PRODUCTO_JPA_YA_EXISTE = 11003;
	public static final int TIPO_PRODUCTO_JPA_DESCONOCIDO = 11004;
	public static final int PRODUCTO_BAJA_JPA_NO_EXISTE = 11005;
	public static final int PRODUCTO_BAJA_JPA_YA_INACTIVO = 11006;
	public static final int PRODUCTO_BAJA_JPA_CON_INGREDIENTES_ACTIVOS = 11007;
	public static final int PRODUCTO_JPA_NO_EXISTE = 11008;
	public static final int PRODUCTO_JPA_YA_INACTIVO = 11009;
	public static final int PRODUCTO_JPA_CON_PEDIDOS_ACTIVOS = 11010;
	

	
	
	public static final int MOSTRAR_PRODUCTO_JPA_NO_EXISTE = 11515;
	public static final int MOSTRAR_TIPO_PRODUCTO_JPA_DESCONOCIDO = 11516;
	
	
	public static final int PRODUCTO_JPA_NOMBRE_DUPLICADO = 11600;

	
	// EVENTOS TURNO JPA [12000-12999]
	public static final int GUI_TURNO_JPA = 12000;
	public static final int GUI_ALTA_TURNO_JPA = 12001;
	public static final int GUI_BAJA_TURNO_JPA = 12002;
	public static final int GUI_MODIFICAR_TURNO_JPA = 12003;
	
	public static final int ALTA_TURNO_JPA = 12100;
	public static final int BAJA_TURNO_JPA = 12101;
	public static final int MOSTRAR_TURNO_JPA = 12102;
	public static final int LISTAR_TURNO_JPA = 12103;
	public static final int MODIFICAR_TURNO_JPA = 12104;
	public static final int MODIFICAR_OBTENER_TURNO_JPA = 12105;
	
	public static final int TURNO_JPA_YA_EXISTE = 12300;
	public static final int TURNO_JPA_CON_EMPLEADOS_ACTIVOS = 12301;
	public static final int TURNO_JPA_NO_EXISTE = 12302;
	public static final int TURNO_JPA_NO_ACTIVO = 12303;
	public static final int TURNO_JPA_YA_DADO_BAJA = 12304;
	public static final int TURNO_JPA_MOSTRAR_NO_EXISTE = 12305;
	
	


	
	// EVENTOS EMPLEADO JPA [13000-13999]
	public static final int GUI_EMPLEADO_JPA = 13000;
	public static final int EMPLEADO_JPA_NO_EXISTE_NO_ACTIVO = 13001;
	public static final int EMPLEADO_JPA_YA_EXISTE = 13002;
	public static final int TIPO_EMPLEADO_JPA_DESCONOCIDO = 13003;
	public static final int GUI_BAJA_EMPLEADO_JPA = 13004;
	public static final int GUI_ALTA_EMPLEADO_JPA = 13005;
	public static final int EMPLEADO_JPA_CON_PEDIDOS_ACTIVOS = 13006;
	public static final int GUI_MODIFICAR_EMPLEADO_JPA = 13007;
	public static final int EMPLEADO_JPA_NO_EXISTE = 13008;

	
	public static final int EMPLEADO_BAJA_NO_EXISTE_JPA = 13100;
	public static final int EMPLEADO_BAJA_NO_ACTIVO_JPA = 13101;
	public static final int EMPLEADO_BAJA_CON_VENTAS_JPA = 13102;
	public static final int EMPLEADO_ALTA_TURNO_DADO_DE_BAJA = 13103;
	public static final int EMPLEADO_ALTA_DNI_REPETIDO_JPA = 13104;
	public static final int EMPLEADO_MODIFICAR_NO_EXISTE_JPA = 13105;
	public static final int EMPLEADO_DNI_FORMATO_ERRONEO_JPA = 13106;
	public static final int EMPLEADO_SALARIO_NEGATIVO_JPA = 13107;
	public static final int EMPLEADO_NUMHORAS_NEGATIVO_JPA = 13108;
	public static final int EMPLEADO_NUMHORASExtra_NEGATIVO_JPA = 13109;

	
	public static final int BAJA_EMPLEADO_JPA = 13200;
	public static final int ALTA_EMPLEADO_JPA = 13201;
	public static final int MODIFICAR_EMPLEADO_JPA = 13202;
	public static final int MODIFICAR_OBTENER_EMPLEADO_JPA = 13203;
	public static final int MOSTRAR_EMPLEADO_JPA = 13204;
	public static final int LISTAR_EMPLEADOS_JPA = 13205;
	public static final int LISTAR_EMPLEADOS_JPA_POR_ID_TURNO= 13206;
	
	
	public static final int GUI_CALCULAR_NOMINA_TURNO = 13300;
	public static final int CALCULAR_NOMINA_TURNO = 13301;
	public static final int CALCULAR_NOMINA_TURNO_SIN_EMPLEADOS = 13302;
	public static final int CALCULAR_NOMINA_TURNO_JPA_NO_ACTIVO = 13303;
	public static final int CALCULAR_NOMINA_TURNO_JPA_NO_EXISTE = 13304;
	public static final int CALCULAR_NOMINA_NO_POSITIVO = 13305;


	
	// EVENTOS CLIENTE JPA [14000-14999]
	public static final int GUI_CLIENTE_JPA = 14000;
	public static final int GUI_ALTA_CLIENTE_JPA = 14001;
	public static final int GUI_MODIFICAR_CLIENTE_JPA = 14002;
	public static final int GUI_BAJA_CLIENTE_JPA = 14003;
	
	public static final int CLIENTE_JPA_NO_EXISTE = 14100;
	public static final int CLIENTESJPA_CON_PEDIDOS_ACTIVOS = 14101;
	public static final int CLIENTESJPA_NO_EXISTE = 14102;
	public static final int CLIENTESJPA_DNI_YA_EXISTE = 14103;
	public static final int CLIENTE_JPA_FORMATO_NOMBRE_ERRONEO = 14104;
	public static final int CLIENTE_JPA_NO_ACTIVO = 14105;
	
	
	
	public static final int ALTA_CLIENTE_JPA = 14200;
	public static final int MODIFICAR_CLIENTE_JPA = 14201;
	public static final int MODIFICAR_OBTENER_CLIENTE_JPA = 14202;
	public static final int BAJA_CLIENTE_JPA = 14203;
	public static final int MOSTRAR_CLIENTE_JPA = 14204;
	public static final int LISTAR_CLIENTE_JPA = 14205;
	
	// EVENTOS PEDIDO JPA [15000-15999]
	public static final int GUI_PEDIDO_JPA = 15000;
	public static final int GUI_ABRIR_PEDIDO_JPA = 15001;
	public static final int GUI_MODIFICAR_PRODUCTOS_PEDIDO_JPA = 15002;
	public static final int PEDIDO_NO_EXISTE = 15003;
	public static final int DETALLES_PEDIDO_NO_ENCONTRADO = 15004; 
	public static final int PEDIDO_SIN_LINEA_DE_PEDIDOS = 15005; 
	public static final int GUI_ESCOGER_PEDIDO = 150006;
	public static final int GUI_DETALLES_PEDIDO = 150007;

	
	
	//Abrir Pedido
	public static final int PEDIDO_ABRIR_EMPLEADO_NO_ENCONTRADO = 151001;
	public static final int PEDIDO_ABRIR_EMPLEADO_NO_ACTIVO = 151002;
	public static final int PEDIDO_ABRIR_CLIENTE_NO_ENCONTRADO = 151003;
	public static final int PEDIDO_ABRIR_CLIENTE_NO_ACTIVO = 151004;
	public static final int PEDIDO_ABRIR_SIN_PRODUCTOS = 151005;
	public static final int PEDIDO_ABRIR_PRODUCTO_DUPLICADO = 151006;
	public static final int PEDIDO_PRODUCTO_NO_EXISTE = 151007;
	public static final int PEDIDO_PRODUCTO_NO_ACTIVO = 151008;
	public static final int PEDIDO_SIN_EXISTENCIAS = 151009;
	
	//Mostar pedido
	public static final int PEDIDO_MOSTRAR = 152000;
	public static final int PEDIDO_MOSTRAR_NO_ENCONTRADO = 152001;
	
	
	//Listar Pedido
	public static final int PEDIDO_LISTAR = 153000;
	
	
	//Listar Pedido por Cliente
	public static final int PEDIDO_LISTAR_POR_CLIENTE = 154000;
	public static final int PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_NO_ENCONTRADO = 154001;
	public static final int PEDIDO_LISTAR_POR_CLIENTE_CLIENTE_SIN_PEDIDOS = 154002;
	public static final int DETALLES_PEDIDO	 = 154003;
	//Listar Pedido por Empleado

	public static final int PEDIDO_LISTAR_POR_EMPLEADO = 155000;
	public static final int PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_NO_ENCONTRADO = 155001;
	public static final int PEDIDO_LISTAR_POR_EMPLEADO_EMPLEADO_SIN_PEDIDOS = 155002;

	//Listar Pedido por Producto
	public static final int PEDIDO_LISTAR_POR_PRODUCTO = 156002;
	public static final int PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ENCONTRADO = 156003;
	public static final int PEDIDO_LISTAR_POR_PRODUCTO_PRODUCTO_NO_ACTIVO = 156004;
	public static final int PEDIDO_LISTAR_POR_PRODUCTO_EMPLEADO_SIN_PEDIDOS = 156005;
		
	public static final int DEVOLVER_PEDIDO = 158006;
	public static final int DEVOLVER_PEDIDO_NO_ENCONTRADO = 158001;
	public static final int DEVOLVER_PEDIDO_PRODUCTO_NO_EXISTE = 158002;
	public static final int DEVOLVER_PEDIDO_CANTIDAD_MENOR_QUE_1 = 158003;
	public static final int DEVOLVER_PEDIDO_PRODUCTO_NO_EN_EL_PEDIDO = 158004;
	public static final int DEVOLVER_PEDIDO_CANTIDAD_EXCEDIDA = 158005;
	
	public static final int MODIFICAR_PEDIDO_ESCOGER_PRODUCTOS = 159001;
	public static final int LISTAR_PRODUCTOS_POR_PEDIDO_NO_EXISTE_DEVOLVER = 159002;
	public static final int LISTAR_PRODUCTOS_POR_PEDIDO_SIN_PRODUCTOS_DEVOLVER = 159003;

	

	

	// Cerrar Pedido
	public static final int CERRAR_PEDIDO = 156000;
	
	public static final int ALTA_PEDIDO_JPA = 157000;

	

	// Eventos errores generales
	public static final int FORMATO_NIF_ERRONEO = -1;
	public static final int WRONG_DATA_INPUT = -1000;
	

	
	
	
	


}