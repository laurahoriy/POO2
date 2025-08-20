package POO2;

public class AviaoObjeto {

	public static void main(String[] args) {
		aviao aviao1 = new aviao();
		aviao aviao2 = new aviao();
		aviao aviao3 = new aviao();
		aviao aviao4 = new aviao();

		// obj 1
		aviao1.setNome("A320neo");
		aviao1.setCor("Branco");
		aviao1.setAno(2016);
		aviao1.setMarca("Azul");

		// obj 2
		aviao2.setNome("Airbus A350-900");
		aviao2.setCor("Branco");
		aviao2.setAno(2025);
		aviao2.setMarca("Delta");

		// obj 3
		aviao3.setNome("Boeing 767");
		aviao3.setCor("Azul");
		aviao3.setAno(2020);
		aviao3.setMarca("Latam");

		// obj 4
		aviao4.setNome("Boeing 777-300ER");
		aviao4.setCor("Amarelo");
		aviao4.setAno(2006);
		aviao4.setMarca("Qatar");
		
		System.out.println("-----AZUL-----");
		System.out.println(aviao1.getCor());
		System.out.println(aviao1.getMarca());
		System.out.println(aviao1.getAno());
		System.out.println(aviao1.getNome());
		System.out.println("-----MÉTODOS-----");
		System.out.println(aviao1.Voar());
		System.out.println(aviao1.Decolar());
		System.out.println(aviao1.PainelDeControle());
		System.out.println(aviao1.Rodas());
		
		System.out.println("-----DELTA-----");
		System.out.println(aviao2.getCor());
		System.out.println(aviao2.getMarca());
		System.out.println(aviao2.getAno());
		System.out.println(aviao2.getNome());
		System.out.println("-----MÉTODOS-----");
		System.out.println(aviao2.Voar());
		System.out.println(aviao2.Decolar());
		System.out.println(aviao2.PainelDeControle());
		System.out.println(aviao2.Rodas());
		
		System.out.println("-----LATAM-----");
		System.out.println(aviao3.getCor());
		System.out.println(aviao3.getMarca());
		System.out.println(aviao3.getAno());
		System.out.println(aviao3.getNome());
		System.out.println("-----MÉTODOS-----");
		System.out.println(aviao3.Voar());
		System.out.println(aviao3.Decolar());
		System.out.println(aviao3.PainelDeControle());
		System.out.println(aviao3.Rodas());
		
		System.out.println("-----QATAR-----");
		System.out.println(aviao4.getCor());
		System.out.println(aviao4.getMarca());
		System.out.println(aviao4.getAno());
		System.out.println(aviao4.getNome());
		System.out.println("-----MÉTODOS-----");
		System.out.println(aviao4.Voar());
		System.out.println(aviao4.Decolar());
		System.out.println(aviao4.PainelDeControle());
		System.out.println(aviao4.Rodas());

	}

}
