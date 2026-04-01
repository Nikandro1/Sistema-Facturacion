package parcialPackage;


import java.util.HashMap;
import java.util.Map;

public class Inventario {
	
	private Map<Producto, Integer> productos = new HashMap<Producto, Integer>();
	
	public Inventario() {
		
	}
	
	public Integer cantidadDeProductos() {
		return productos.size();
	}
	
	public void agregarProducto(Producto producto, Integer cantidad) {
		if(! productos.containsKey(producto)) {
			productos.put(producto, cantidad);
		}
		else {
			Integer valorActual = productos.get(producto);
			productos.put(producto, valorActual + cantidad);
		}
	}
	
	public void descontarProducto(Producto producto, Integer cantidad) throws ProductoNoEncontradoException{
		if(productos.containsKey(producto)){
			Integer valorActual = productos.get(producto);
			if(valorActual > cantidad) {
				productos.put(producto, valorActual - cantidad);
			}
			else if(valorActual == cantidad) {
				productos.remove(producto);
			}
			else {
				throw new ProductoNoEncontradoException("Cantidad insuficiente para eliminar");
			}
		}	
		else {
			throw new ProductoNoEncontradoException("Producto no encontrado");
		}
	}
	
	public void eliminarProducto(Producto producto) throws ProductoNoEncontradoException {
		if (productos.containsKey(producto)){
			productos.remove(producto);
		}
		else {
			throw new ProductoNoEncontradoException("Producto no encontrado");
		}
	}
	public Map<Producto, Integer> getProductos() {
		return productos;
	}
	
	public void realizarCompra(Producto producto, Integer cantidad) {
		DetalleFactura detalle = new DetalleFactura();
		detalle.agregarDetalle(producto, cantidad);
		Factura fac = new Factura();
		fac.agregarDetalle(detalle);
		fac.imprimir();
	}

	
}
