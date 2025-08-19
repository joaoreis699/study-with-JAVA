/*  Delegação é uma ferramenta para reutilização de código. 
	
	É mais flexivél e menos acoplado, pode ser mudado em tempo de de execução.

	É uma reutilização explicita, temos que fazer manualmente através da referência a outro objeto.

	É literalmente uma delegação de trabalho, a classe delegador repassa tarefas se utilizando dos métodos da classe delegada.

	A relação é "tem um".
*/

import java.util.Scanner;

class Calculator {

	public double calculation(int a, int b, int action) {

		switch(action) {
			case 1:
				return a + b;
			case 2:
				return a - b;
			case 3:
				return a * b;
			case 4:
				return a / b;
			default:
				return 0;
		}
	}
}

class Content {

	Scanner scanner = new Scanner(System.in);
	int a, b, type;
	private Calculator calculator;
		
	public Content() {

		System.out.println("Programa para calcular 2 números inteiros\n");
		
		System.out.println("Digite o primeiro número");
		a = scanner.nextInt();

		System.out.println("Digite o segundo número");
		b = scanner.nextInt();
		
		System.out.println("1 - soma\n2 - subtração\n3 - multiplicação\n4 - divisão");
		type = scanner.nextInt();

		this.calculator = new Calculator();

		scanner.close();
	}

	public double calculation() {
		double result = calculator.calculation(a, b, type);

		if(result == 0) {
			System.out.println("Opção inválida");
		}
		return result;
	}
}

class MainDelegation {
	public static void main(String[] args) {

		Content calculate = new Content();
		double result = calculate.calculation();
	
		System.out.println(result);
	}
}

