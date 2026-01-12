package es.fplumara.dam1.restaurante;

import java.util.List;

public abstract class Hamburguesa extends ProductoMenu implements Personalizable {
  
	private String tipoCarne;
    private List<String>nombresExtra;
    private List<Double>costesExtra;
	public String getTipoCarne() {
		return tipoCarne;
	}
	public List<String> getNombresExtra() {
		return nombresExtra;
	}
	public void setNombresExtra(List<String> nombresExtra) {
		this.nombresExtra = nombresExtra;
	}
	public List<Double> getCostesExtra() {
		return costesExtra;
	}
	public void setCostesExtra(List<Double> costesExtra) {
		this.costesExtra = costesExtra;
	}
}

