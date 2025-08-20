package POO2;

public class animal {
	String cor;
	String raça;
	int idade;
	String peso;

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public String getRaça() {
		return raça;
	}

	public void setRaça(String raça) {
		this.raça = raça;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getPeso() {
		return peso;
	}

	public void setPeso(String peso) {
		this.peso = peso;
	}

	public String Movimento() {
		return "O animal se movimenta";
	}

	public String Alimentos() {
		return "O animal se alimenta";
	}

	public String Interação() {
		return "O animal interage";
	}

}
