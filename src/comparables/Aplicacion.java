package comparables;

public class Aplicacion {
	
	public Aplicacion() {
		
		Persona pepe=new Persona("Pepe",20);
		Persona maria=new Persona("María",20);
		
		if(pepe.compareTo(maria)>0)
			System.out.println("Pepe es mayor que maría");
		else if (pepe.compareTo(maria)<0)
			System.out.println("María es mayor que pepe");
		else
			System.out.println("María y Pepe tienen la misma edad");
		
	}
	
	public static void main(String[] args) {
		new Aplicacion();
	}
}