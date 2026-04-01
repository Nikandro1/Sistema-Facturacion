package parcialPackage;

import java.util.Objects;

public class Producto {
	protected Double valor ;
	private Integer id;
	
	public Producto(Double valor, Integer id) {
		this.valor = valor;
		this.id = id;
	}
	
	
	
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(id, other.id);
	}
	public Double getValor() {
		return valor;
	}
	
	public Double elValorDeImpuesto() {
		return (valor*21)/100;
	}
	public double valorConIVA() {

		return valor + this.elValorDeImpuesto();
	}
	public Integer getId() {
		return id;
	}
	
}
