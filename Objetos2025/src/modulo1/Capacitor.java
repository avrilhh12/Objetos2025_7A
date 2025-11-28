package modulo1;

public class Capacitor extends Componente {

	public Capacitor() {
		super();		
	}

	public Capacitor(String pNom, String pSim, double pValor, String pUni) {
		super(pNom, pSim, pValor, pUni);		
	}

	@Override
	public double calcularModulo(float pFcia) {
		
		return 1/(2*Math.PI*pFcia);
	}

}
