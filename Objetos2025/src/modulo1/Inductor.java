package modulo1;

public class Inductor extends Componente {

	public Inductor() {
		super();
	}

	public Inductor(String pNom, String pSim, double pValor, String pUni) {
		super(pNom, pSim, pValor, pUni);
	}

	@Override
	public double calcularModulo(float pFcia) {
		
		return 2*Math.PI*pFcia;
	}

}
