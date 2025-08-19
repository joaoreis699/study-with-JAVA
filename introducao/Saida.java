public class Saida{
	public static void main (String[] args) {
	
		byte idade = 10;	
		int idade = 24;
		double dinheiro = 2200;
		char letra = 'c';
		boolean verdade = true;
		String nome = "João";
		
		System.out.print("Oi\n");
		System.out.println(nome + " minha idade é " + idade + " meu salário é " + dinheiro + " a letra é " + letra);
		System.out.printf("%s e minha idade é %d, meu salário é %.2f\n", nome, idade, dinheiro);
	}
}
