	// Oberload(sobrecarga) - java permite que uma mesma classe possua métodos com o mesmo nome e assinaturas diferentes, como seria isso? A diferença seriam os parâmetros, tipos diferentes e quantidades diferentes.

	// Isso também funciona com construtores, construtores são parecidos com os métodos, mas eles são inicializados na hora da instanciação do objeto. 

class Overload {

	public int informations(int age) {
		System.out.println("Estamos no método (int age)");	
		return age;
	}

	public String informations(String name) {
		System.out.println("Estamos no método (String name)");	
		return name;
	}

	public double informations(double height) {
		System.out.println("Estamos no método (double heigth)");	
		return height;
	}

	public void informations(String name, int age, double heigth) {
		System.out.println("Estamos no método com os 3 parâmetros"); 
	}
}

		


