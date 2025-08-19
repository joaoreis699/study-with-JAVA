/*  Construtores possuem o mesmo nome da classe.
	Construtores também podem utilizar o conceito de Sobrecarga.
	Construtores não podem chamar métodos e nem outros construtores com exceção do uso da ferramenta this.
	
	Para o this funcionar corretamente, ele precisa ser utilizado na primeira linha do bloco do construtor.

	this também pode ser utilizado para referenciar o objeto ao invés do parâmetro do método ou do construtor.
*/

class LearningThis {

		String name;
		int age;
		double height;

		static int count = 1;

		public LearningThis(String name, int age, double height) {
			if(count == 1) {
				System.out.println("Sem o this");
				count++;
			} else {
				System.out.println("Com o this");
			}

			this.name = name; // usando this é acessado o atributo da classe ao invés do parâmetro do método.
			this.age = age;
			this.height = height;

		}

		public LearningThis (String name) { 
			this(name, 25, 1.8); // Acessa outro construtor de acordo com a assinatura
		}

		public void exibirInformacoes() {
			System.out.println("Nome " + name + " idade " + age + " Altura " + height + "\n");
		}
}
