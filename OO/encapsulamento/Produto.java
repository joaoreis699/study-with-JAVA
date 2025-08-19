class Produto {

	private String name;
	private double price;
	private int stock;

	public void exibirInformacoes() {
		System.out.printf("O nome do produto é %s e o seu valor é %.2f\n", name, price);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPrice() {
		return price;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		if(stock < 0) {
			System.out.println("A quantidade do produto precisa ser maior que 0");
			return;
		}
		this.stock = stock;
	}

	public void setPrice(double price) {
		if(price <= 0) {
			System.out.println("O preço do produto precisa ser maior que 0");
			return;	
		}
		this.price = price;
	}

	public boolean manageInventory(int amount) {

		if(amount > stock) {
			System.out.println("O estoque do produto é insuficiente");
			return false;
		}

		if(amount <= 0) {
			System.out.println("Quantidade do produto inserida é invalida");
			return false;
		}

		stock -= amount;
		return true;
	}
}





