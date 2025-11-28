package modulo1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ComponenteTest {

	public static void main(String[] args) {
		Componente r = new Resistor("R1","R",100,"ohms");
		Componente r2= new Resistor("R2","R",50,"ohms");
		Componente r3 = new Resistor("R1","R",100,"ohms");
		
		Componente l = new Inductor("L1","L",0.047,"Hy");
		Componente c = new Capacitor("C1","C",0.000001,"F");
		
		List listComponentes = new ArrayList<Componente>();
		listComponentes.add(r);
		listComponentes.add(r2);
		listComponentes.add(r3);
		
		listComponentes.add(l);
		listComponentes.add(c);
		
		Set setComp = new HashSet<Componente>();
		setComp.add(r);
		setComp.add(r2);
		setComp.add(r3);
		setComp.add(l);
		setComp.add(c);
		
		
		//quiero imprimir toda la lista
		System.out.println("lista de componetes" + listComponentes);
		System.out.println("seet de componetes" + setComp);

		//c3.setNombre("inductor");
		
		//vamos a mostrar los objetos
	/*	
		System.out.println("el valor de c1 es" + r);
		System.out.println("el modulo de su impedancia es="+r.calcularModulo(100));		
	
		System.out.println("el valor de c2 es" + l);
		System.out.println("el modulo de su impedancia es="+l.calcularModulo(100));	
		
		System.out.println("el valor de c3 es" + c);
		System.out.println("el modulo de su impedancia es="+c.calcularModulo(100));	
*/
	}

}
