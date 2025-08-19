/*  São métodos estáticos que servem para retornar novas instâncias de classes
	
	Úteis para a criação rápida e simples de instâncias características de uma classe
*/

class FactoryMethods {
	
	private String type;
	private double area;

	private FactoryMethods(String type, double area) { // construtor privado para obrigar a usar o método estático
		this.type = type;
		this.area = area;
	}

	public static FactoryMethods rectangle(double height, double width) {
		if(height <= 0 || width <= 0) {
			throw new IllegalArgumentException("Largura e altura devem ser maior que 0");
		}
		double area = height * width;
		return new FactoryMethods("Retângulo", area); // O retorno que vai chamar o construtor tem o mesmo formato de quando você instancia um objeto no main.
	}

	public static FactoryMethods circle(double ray) {
		if(ray <= 0) {
			throw new IllegalArgumentException("O raio deve ser maior que 0");
		}
		double area = Math.PI * ray * ray;
		return new FactoryMethods("Círculo", area);
	}

	public String getDescricao() {
		return String.format("Eu sou um %s e minha área é %.2f\n", type, area);
	}
}

class Executor {
	public static void main(String[] args) {
		
		FactoryMethods myCircle = FactoryMethods.circle(10); // instanciando um objeto, repare que chamamos o método estático a partir da classe, e esse método tem como retorno "new nome_da_classe()", que é exatamente o que usamos para instanciar um objeto.
		System.out.println(myCircle.getDescricao());



		FactoryMethods myRectangle = FactoryMethods.rectangle(4, 6);
		System.out.println(myRectangle.getDescricao());
	}
}
