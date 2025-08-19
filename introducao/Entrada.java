import java.util.Scanner;

public class Entrada {
	public static void main (String[] args) {

		Scanner scanner = new Scanner(System.in);

		/*int idade = scanner.nextInt();
		double salario = scanner.nextDouble();
		scanner.nextLine();
		String nome = scanner.nextLine();
		char letra = scanner.next().charAt(0);

		System.out.printf("idade %d, salario %f, letra %c, nome %s\n", idade, salario, letra, nome);*/

		String entrada = scanner.nextLine();

		for(int i = 0; i < entrada.length(); i++) {

			char caracteres = entrada.charAt(i);
			System.out.print(caracteres + " ");
		}
	}
}
