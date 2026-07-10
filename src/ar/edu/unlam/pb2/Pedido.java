package ar.edu.unlam.pb2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public abstract class Pedido {
	
	private Integer id;
	private String cliente;
	ArrayList<Producto> listaDeProducto;
	
	public Pedido(Integer id, String cliente) {
		this.id = id;
		this.cliente = cliente;
		this.listaDeProducto = new ArrayList<Producto>();
		
		
	}
	
	protected void agregarProducto(Producto p) {
		this.listaDeProducto.add(p);
	}

	protected abstract Double getTotal();

	public List<Producto> getItems() {
	 return	this.listaDeProducto;
	}
	
	
	
	

}
