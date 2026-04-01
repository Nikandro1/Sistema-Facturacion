package parcialPackage;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testParcial {

	@Test
	void elInventarioSeCreaCon0Productos() {
		Inventario inv = new Inventario();
		Integer esperado = 0;
		Integer obtenido = inv.cantidadDeProductos();
		assertEquals(obtenido, esperado);
	}
	@Test
	void sePuedeAgregarUnProducto() {
		Double num=10.0;
		Integer num1 = 1;
		Inventario inv = new Inventario();
		Producto pro = new Producto(num, num1);
		inv.agregarProducto(pro, num1);
		Integer esperado = 1;
		Integer obtenido = inv.cantidadDeProductos();
		assertEquals(obtenido, esperado);
	}
	@Test
	void sePuedeDescontarUnProducto() throws ProductoNoEncontradoException {
		Double numD=10.0;
		Inventario inv = new Inventario();
		Integer num =1;
		Integer num2 =2;
		Producto pro = new Producto(numD, num);
		inv.agregarProducto(pro, num2);
		inv.descontarProducto(pro, num);
		Integer esperado = 1;
		Integer obtenido = inv.getProductos().get(pro);
		assertEquals(esperado, obtenido);
	}
	
	@Test
	void queSePuedeEliminarUnProducto() throws ProductoNoEncontradoException {
		Double numD=10.0;
		Inventario inv = new Inventario();
		Integer num =10;
		Producto pro = new Producto(numD, num);
		inv.agregarProducto(pro, num);
		inv.eliminarProducto(pro);
		Integer esperado = 0;
		Integer obtenido = inv.cantidadDeProductos();
		assertEquals(esperado, obtenido);
	}
	
	
	@Test
	void queSePuedePedirImpuestoSobreProducto() {
		Double numD=10.0;
		Integer num = 1;
		Producto pro = new Producto(numD, num);
		Double esperado = 2.1;
		Double obtenido = pro.elValorDeImpuesto();
		assertEquals(obtenido, esperado);
	}
	@Test
	void queSePuedePedirImpuestoSobreProductoDeLujo() {
		Double numD=10.0;
		Integer num = 1;
		ProductoLujo pro = new ProductoLujo(numD, num);
		Double esperado = 3.6;
		Double obtenido = pro.elValorDeImpuesto();
		assertEquals(obtenido, esperado);
	}
	@Test
	void queSePuedaActualizarLaCanƟdadDeUnProductoEnElInventario() {
		Double numD=10.0;
		Inventario inv = new Inventario();
		Integer num = 1;
		Producto pro = new Producto(numD, num);
		inv.agregarProducto(pro, num);
		Integer num2 = 4;
		inv.agregarProducto(pro, num2);
		Integer esperado = 5;
		Integer obtenido = inv.getProductos().get(pro);
		assertEquals(obtenido, esperado);
	}

	
	@Test
	void queSeLanceUnaExcepcionCuandoSeIntenteAccederAUnProductoInexistenteEnElInventario() throws ProductoNoEncontradoException {
		Double numD=10.0;
		Inventario inv = new Inventario();
		Integer num = 1;
		Producto pro = new Producto(numD, num);
		Producto pro1 = new Producto(numD, num);
		inv.agregarProducto(pro, num);
		inv.descontarProducto(pro1, num);
	}
	
	@Test
	void queSeCalcularElTotalPorDetalle() {
		Double numD=10.0;
		Integer num = 1;
		Producto pro = new Producto(numD, num);
		DetalleFactura detalle = new DetalleFactura();
		detalle.agregarDetalle(pro, num);
		Double obtenido = detalle.getTotal();
		Double esperado = 12.1;
		assertEquals(obtenido, esperado);
		
	}
	
	@Test
	void queSePuedeCalcularElTotalPorFactura() {
		Double numD=10.0;
		Integer num = 1;
		Producto pro = new Producto(numD, num);
		DetalleFactura detalle = new DetalleFactura();
		detalle.agregarDetalle(pro, num);
		Integer num1 = 1;
		Producto pro1 = new Producto(numD, num1);
		DetalleFactura detalle1 = new DetalleFactura();
		detalle1.agregarDetalle(pro1, num1);
		Factura factura = new Factura();
		factura.agregarDetalle(detalle1);
		factura.agregarDetalle(detalle);
		Double obtenido = factura.calcularTotalDeCompra();
		Double esperado = 24.2;
		assertEquals(esperado, obtenido);
	}
	
}
