/*  Métodos estáticos também não dependem de instância de classes para que possam ser 
	executados

	O método main é um exemplo de método estático, ele não depende da criação de uma 
	instância para executar a classe a qual ele pertence.

	É comum usar métodos estáticos para implementar bibliotecas de métodos.

	Essas bibliotecas não contém atributos, apenas métodos.

	Exemplo é System.out.print() - a classe System não precisa ser instanciada para 
	executar seus métodos estáticos.

	Não podemos chamar um método não estático sem a criação de uma instância, mesmo no 
	contexto de uma mesma classe.

	O método main pode ser chamado a partir de qualquer método independente da classe.

	Assim como os atributos estáticos, os métodos também não devem ser usados para 
	modificar atributos de instância, ou seja, a sua ação não pode depender do estado
	individual de um objeto específico.
*/

class Person {

	private static int totalPeople;

	private String name;

	public Person(String name) {
		this.name = name;

		totalPeople++;
		System.out.println("Cadastrando " + name + " no programa Bolsa Família.");
	}

	public static int getTotalPeople() {
		return totalPeople;
	}

	public String getName() {
		return name;
	}
}

class FamilyScholarship {
	public static void main(String[] args) {

		System.out.println("Iniciando o processo de cadastro.");

		Person pessoa1 = new Person("João");
		Person pessoa2 = new Person("Filipi");
		Person pessoa3 = new Person("Carolina");
		Person pessoa4 = new Person("Célia");

		System.out.println("Fim do processo de cadastro. Total de pessoas cadastradas foi " + Person.getTotalPeople());
	}
}

