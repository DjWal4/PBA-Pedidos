package ar.edu.unlam.pb2;

import java.util.Objects;

public class Producto {
	
	private Integer cod;
	private String nombre;
	private Double precio;
	
	public Producto(Integer cod, String nombre, Double precio) {
		super();
		this.cod = cod;
		this.nombre = nombre;
		this.precio = precio;
	}
	public Integer getCod() {
		return cod;
	}
	public String getNombre() {
		return nombre;
	}
	public Double getPrecio() {
		return precio;
	}
	@Override
	public int hashCode() {
		return Objects.hash(cod);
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
		return ((Producto)obj).hashCode() == this.hashCode();
	}
	
	

}
