package parcialPackage;

import java.util.HashMap;
import java.util.Map;

public class Factura implements Reportador {
	private Integer linea =1;
	Map<Integer, DetalleFactura> compra = new HashMap<>();
	private Double total = 0.0;
	public Factura() {
		
	}
	
	public void agregarDetalle(DetalleFactura d) {
		compra.put(linea, d);
		linea +=1;
	}
	
	public Double calcularTotalDeCompra() {
		Double total = 0.0;
		for(DetalleFactura producto:compra.values()) {
			total += producto.getTotal();
		}
		return total;
	}

	@Override
	public String toString() {
		return "Factura [linea=" + linea + ", compra=" + compra + ", total=" + total + "]";
	}

	@Override
	public String reportar(Factura factura) {
		return factura.toString();
	}
	
	public String imprimir() {
		return this.reportar(this);
	}
}
