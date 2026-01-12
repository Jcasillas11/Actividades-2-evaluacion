package es.fplumara.dam1.restaurante;

public abstract class ProductoMenu {

	
	private String id;
	private String nombre;
	private Double precioBase;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Double getPrecioBase() {
		return precioBase;
	}
	public void setPrecioBase(Double precioBase) {
		this.precioBase = precioBase;
	}
	
	 abstract Double precioFinal();
	 abstract String ticketLine();
	 abstract Double precioBase();
}
    
    