package parcialPackage;


public class DetalleFactura {
	Producto producto;
	Integer cantidad;
	Double precioUnitario;
	Double total = 0.0;
	

	public DetalleFactura() {
		
	}
	
	public void agregarDetalle(Producto producto, Integer cantidad) {
		this.producto = producto;
		this.cantidad = cantidad;
		this.precioUnitario = producto.valorConIVA();
		this.total = producto.valorConIVA() * cantidad;
	}
	

	public Double getTotal() {
		return total;
	}
}
