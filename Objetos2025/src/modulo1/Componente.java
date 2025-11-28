package modulo1;

public abstract class Componente {
	private String nombre;
	private String simbolo;
	private double valor;
	private String unidad;

	public Componente() {		
	}
	public Componente(String pNom, String pSim, double pValor, String pUni) {
		nombre = pNom;
		simbolo= pSim;
		valor = pValor;
		unidad= pUni;
	}
	public abstract double calcularModulo(float pFcia);
	
	public void setNombre(String pNom) {
		nombre =pNom;
	}
	public String getNombre() {
		return nombre;
	}
	public String getSimbolo() {
		return simbolo;
	}
	public void setSimbolo(String simbolo) {
		this.simbolo = simbolo;
	}
	public double getValor() {
		return valor;
	}
	public void setValor(double valor) {
		this.valor = valor;
	}
	public String getUnidad() {
		return unidad;
	}
	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}
	public String toString() {
		StringBuffer sb =new StringBuffer("\n\nnombre=");
		sb.append(nombre);
		
		sb.append("\nsimbolo=");
		sb.append(this.simbolo);
		
		sb.append("\nvalor=");
		sb.append(this.valor);
		
		sb.append("\nunidad=");
		sb.append(this.unidad);
		
		
		return sb.toString();
	}
	@Override
	public int hashCode() {
		return this.nombre.hashCode() + (int)this.valor + this.unidad.hashCode();
	}
	@Override
	public boolean equals(Object obj) {
		boolean bln =false;
		if (obj instanceof Componente) {
			Componente comp = (Componente)obj;
			bln=this.nombre==comp.getNombre() &&
				this.valor ==comp.getValor()  &&
				this.unidad == comp.getUnidad();
					
		}
		return bln;
	}
	
	

}
