package ar.edu.unlam.pb2;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Gestion {
	
private String nombre;
private Set<Producto> catalogo;
private List<Pedido> colaPedido;
private Double precioActual;

public Gestion(String nombre) {
	this.nombre = nombre;
	this.catalogo = new HashSet<>();
	this.colaPedido = new LinkedList<Pedido>();
	this.precioActual = 0.0;
}

public Boolean agregarProductoAlCatalogo(Producto producto) {
return	this.catalogo.add(producto);
	
}

public Producto buscarProductoPorCodigo(Integer i) {
	Producto productoEncontrado = null;
	for (Producto producto : catalogo) {
		if(producto.getCod().equals(i)) {
			productoEncontrado = producto;
		}
	}
	return productoEncontrado;
}

public void agregarPedidoACola(Pedido p) {
	this.colaPedido.add(p);
	
}

public Double calcularTotalPendiente() {
	Double totalPediente = 0.0;
	for (Pedido pedido : colaPedido) {
		totalPediente += pedido.getTotal(); 
	}
	return totalPediente;
}

public void procesarProximoPedido() {
	Pedido pedidoActual = this.colaPedido.remove(0);
	this.precioActual = pedidoActual.getTotal();
}

public int getCantidadPedidosPendientes() {
	return colaPedido.size();
}

public Double getTotalFacturado() {
	// TODO Auto-generated method stub
	return this.precioActual;
}

}
