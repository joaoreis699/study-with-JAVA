/*  Campos estáticos são atributos diretamente da classe e não do objeto, ou seja, podem ser chamados diretamente pela classe.
	Diferente do atributos estáticos que pertecem ao objeto, então dependem interamente do objeto que foi instaciado através da classe,
	os atributos da classe não precisam ser instaciados.

	Para ficar mais didático, quando instanciamos uma classe, e nessa classe temos por exemplo, uma string nome, quando instaciamos o 
	objeto é armazenado um espaço na memória para todas as variáveis de instância. Cada objeto tem suas variáveis de instância, exemplo
	uma classe com uma String name é instanciada duas vezes, p1 e p2, cada um tem sua string name, são espaços de memória distintos.

	Agora, quando temos um static attribute(atributo estático), mesmo antes do objeto ser instanciado, na primeira referência da classe,
	o atributo estático já tem um espaço definido na memória. Por ser um atributo da classe, ele pode ser acessado por todos objetos, é
	como se tivesse um ponteiro apontando para seu endereço e todos os objetos tivessem acesso através da Classe.atributoEstático.

	A maneira mais adequada de chamar um atributo estático é através da classe, mas ele também pode ser chamado pelo objeto.

	VAMOS VER UM EXEMPLO ABAIXO.
*/

class StaticFiels {

	private String name;
	
	public static final byte MAXPRODUCTS = 10; // Atributo da classe constante(final define que é constante)

	private static int totalProducts = 0; // atributo estático que armazenará o total de produtos(objetos) que vão ser instanciados.

	public StaticFiels(String name) {
		this.name = name;
		
		totalProducts++; // o atributo é incrementado toda vez que um objeto é instanciado, isso é garantido por estar num construtor.
	}

	public static void displayTotalProducts() {
		System.out.println("O total de produtos é: " + totalProducts);
	}
}

class Main {
	public static void main(String[] args) {

		var p1 = new StaticFiels("blusa");
		var p2 = new StaticFiels("calça");
		var p3 = new StaticFiels("tênis");
		var p4 = new StaticFiels("meia");
		var p5 = new StaticFiels("touca");

		// Eu posso acessar o métodos displayTotalProducts de qualquer um dos objetos e ele me retornará o mesmo valor.

		p1.displayTotalProducts(); // não é recomendado chamar um método e nem um atributo estático através de objetos
		p2.displayTotalProducts(); // Só fizemos isso por questões didáticas.
		p5.displayTotalProducts();

		StaticFiels.displayTotalProducts();
	}
}

