package modulo1;

public class Resistor extends Componente {
	public Resistor() {
		super();
	}

	public Resistor(String pNom, String pSim, double pValor, String pUni) {
		super(pNom, pSim, pValor, pUni);
	}

	@Override
	public double calcularModulo(float pFcia) {
		
		
		return this.getValor();
	}


}
