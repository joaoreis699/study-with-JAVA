class Pessoa {

	private String name;
	private double balance;

	public Pessoa(String name, double openningBalance) {

		this.name = name;
		setBalance(openningBalance);
	}

	public void exibirInformacoes() {
		System.out.printf("O nome do cliente é %s e seu saldo é de %.2f\n", name, balance);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		if(balance <= 0) {
			System.out.println("O depósito precisa ser maior que 0");
		}
		this.balance += balance;
		System.out.printf("Depósito bem sucedido, seu novo saldo é de: %.2f\n", this.balance);
	}

	public void Buy(Produto item, int amount) {
		
		double totalCost = item.getPrice() * amount;

		if(balance >= totalCost) {
			
			boolean hasStock = item.manageInventory(amount);

			if(hasStock) {
				System.out.println("A compra foi efetuada com sucesso!");
				balance -= totalCost;

				System.out.printf("Seu novo saldo é de %.2f\n", balance);
				System.out.printf("Seu estoque do produto %s agora é de %d\n", item.getName(), item.getStock());
			}

		} else {
			System.out.println("Saldo insuficiente");
		}
	}
}
