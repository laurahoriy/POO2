package POO2;

public class aviao {
	String nome;
	String cor;
	int ano;
	String marca;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getCor() {
		return cor;
	}
	
	public void setCor (String cor) {
		this.cor = cor;
	}
	
	public int getAno() {
		return ano;
	}
	
	public void setAno (int ano) {
		this.ano = ano;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public void setMarca (String marca) {
		this.marca = marca;
	}
	
	public String Voar() {
		return "O avião voa";
	}
	
	public String Rodas() {
		return "O avião possui rodas";
	}
	
	public String PainelDeControle() {
		return "O avião possui painel de controle";
	}
	
	public String Decolar() {
		return "O avião decola";
	}
	

}
