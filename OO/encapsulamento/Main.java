class Main {
	public static void main(String[] args) {
		
		var cliente = new Pessoa("João", 80);
		var produto = new Produto();

		produto.setName("Camisa");
		produto.setPrice(40);
		produto.setStock(2);
		

		cliente.exibirInformacoes();
		produto.exibirInformacoes();

		cliente.Buy(produto, 2);
	}
}
