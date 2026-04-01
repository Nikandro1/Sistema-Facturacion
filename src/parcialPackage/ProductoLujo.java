package parcialPackage;

public class ProductoLujo extends Producto {

	public ProductoLujo(Double valor, Integer id) {
		super(valor, id);
		
	}
	@Override
	public Double elValorDeImpuesto() {
		return (valor*36)/100;
	}

}
