package ar.edu.unlam.pb2;

public class PedidoDelivery extends Pedido {
	
	private Double precioDelivery;

	public PedidoDelivery(Integer id, String cliente, Double precioDelivery) {
		super(id, cliente);
		this.precioDelivery = precioDelivery;
	}

	@Override
	protected Double getTotal() {
		Double total = 0.0;
		for (Producto producto : listaDeProducto) {
			total += producto.getPrecio();
		}
		return total + this.precioDelivery;
	}

}
