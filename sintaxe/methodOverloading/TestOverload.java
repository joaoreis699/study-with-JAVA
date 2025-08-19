class TestOverload {
	public static void main(String[] args) {

		Overload test = new Overload();

		test.informations(25);
		test.informations("João");
		test.informations(1.8);
		test.informations("João", 25, 1.8);
	}
}
