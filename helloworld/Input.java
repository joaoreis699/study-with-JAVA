import java.util.Scanner;

public class Input {
	public static void main(String[] args) {
		Scanner leitor = new Scanner(System.in);

		System.out.print("Digite seu nome completo: ");
		String nome = leitor.nextLine();

		System.out.print("Digite sua idade: ");
		int idade = leitor.nextInt();

		System.out.print("Digite seu salário pretendido: ");
		double salario = leitor.nextDouble();

		System.out.println("Resumo do cadastro");
		System.out.print("Nome: " + nome + "\n");
		System.out.println("Idade: "+ idade + " anos");
		System.out.printf("Salário R$: %.2f\n", salario);

		leitor.close();
	}
}
