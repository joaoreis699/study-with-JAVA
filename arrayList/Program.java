import java.util.ArrayList; //Nome completo da classe ArrayList.

//Só trabalha com objetos, não serve para tipos primitivos

class Program {
	public static void main(String[] args) {

		ArrayList<Person> PeopleList = new ArrayList<Person>();

		var peaple1 = new Person("João");
		var peaple2 = new Person("Carolina");
		var peaple3 = new Person("Filipi");

		PeopleList.add(peaple1); // .add - adiciona elementos no arrayList
		PeopleList.add(peaple2);	
		PeopleList.add(peaple3);

		System.out.println("Quantidade de elementos no arrayList " + PeopleList.size());

		for(Person printTest : PeopleList) {
			System.out.println(printTest.getName());
		}

		PeopleList.remove(peaple2); // .remove - remove elementos da lista

		int arrayListSize = PeopleList.size(); //.size - retorna tamanho da lista
		System.out.println("Quantidade de elementos no arrayList " + arrayListSize);

		for(Person printTest : PeopleList) {
			System.out.println(printTest.getName());
		}

		int index = PeopleList.indexOf(peaple3); // .indexOf - retorna index da lista

		System.out.println("O index de " + peaple3.getName() + " é " + index);

		PeopleList.remove(peaple1);
		PeopleList.remove(peaple3);

		boolean isListEmpty = PeopleList.isEmpty(); // isEmpty - verifica se a lista está vazia, retorna true ou false.
		
		for(Person printTest : PeopleList) {
			System.out.println(printTest.getName());
		}

		if(isListEmpty) {
			System.out.println("A lista está vazia");
		} else {
			System.out.println("Ainda tem elementos na lista");
		}
	}
}
