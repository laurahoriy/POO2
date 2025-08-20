package POO2;

public class AnimalObjeto {

	public static void main(String[] args) {
		animal animal1 = new animal();
		animal animal2 = new animal();
		animal animal3 = new animal();
		animal animal4 = new animal();
		animal animal5 = new animal();

		// obj 1
		animal1.setRaça("Vaca");
		animal1.setCor("Preto e branco");
		animal1.setIdade(15);
		animal1.setPeso("600KG");

		// obj 2
		animal2.setRaça("Bezerro");
		animal2.setCor("Preto e branco");
		animal2.setIdade(15);
		animal2.setPeso("600KG");

		// obj 3
		animal3.setRaça("Cachorro");
		animal3.setCor("Marrom");
		animal3.setIdade(5);
		animal3.setPeso("12");

		// obj 4
		animal4.setRaça("Coelho");
		animal4.setCor("Bege");
		animal4.setIdade(8);
		animal4.setPeso("3KG");

		// obj 5
		animal5.setRaça("Galinha");
		animal5.setCor("Branca");
		animal5.setIdade(6);
		animal5.setPeso("2KG");
		
		
		System.out.println("-----VACA-----");
		System.out.println(animal1.getCor());
		System.out.println(animal1.getRaça());
		System.out.println(animal1.getPeso());
		System.out.println(animal1.getIdade());
		System.out.println("-----MÉTODOS-----");
		System.out.println(animal1.Interação());
		System.out.println(animal1.Movimento());
		System.out.println(animal1.Alimentos());
		
		System.out.println("-----BEZERRO-----");
		System.out.println(animal2.getCor());
		System.out.println(animal2.getRaça());
		System.out.println(animal2.getPeso());
		System.out.println(animal2.getIdade());
		System.out.println("-----MÉTODOS-----");
		System.out.println(animal2.Interação());
		System.out.println(animal2.Movimento());
		System.out.println(animal2.Alimentos());
		
		System.out.println("-----CACHORRO-----");
		System.out.println(animal3.getCor());
		System.out.println(animal3.getRaça());
		System.out.println(animal3.getPeso());
		System.out.println(animal3.getIdade());
		System.out.println("-----MÉTODOS-----");
		System.out.println(animal3.Interação());
		System.out.println(animal3.Movimento());
		System.out.println(animal3.Alimentos());
		
		System.out.println("-----COELHO-----");
		System.out.println(animal4.getCor());
		System.out.println(animal4.getRaça());
		System.out.println(animal4.getPeso());
		System.out.println(animal4.getIdade());
		System.out.println("-----MÉTODOS-----");
		System.out.println(animal4.Interação());
		System.out.println(animal4.Movimento());
		System.out.println(animal4.Alimentos());
		
		System.out.println("-----GALINHA-----");
		System.out.println(animal5.getCor());
		System.out.println(animal5.getRaça());
		System.out.println(animal5.getPeso());
		System.out.println(animal5.getIdade());
		System.out.println("-----MÉTODOS-----");
		System.out.println(animal5.Interação());
		System.out.println(animal5.Movimento());
		System.out.println(animal5.Alimentos());
	}
}
