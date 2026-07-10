package ar.edu.unlam.pb2;

public class PedidoLocal extends Pedido {

	public PedidoLocal(Integer id, String cliente) {
		super(id, cliente);
	}

	@Override
	protected Double getTotal() {
		Double total = 0.0;
		for (Producto producto : listaDeProducto) {
			total += producto.getPrecio();
		}
		return total;
	}

}
