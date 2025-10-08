package Polimorfismo;

public class funcionario {
	private int id;
	private String nome;
	private String telefone;
	private int matricula;
	private String endereco;
	public double salarioBruto = 15000;
	public double inss = 1500;
	public double imposto = 2500;
	public double desconto = imposto + inss;

	public funcionario(int id, String nome, String telefone, int matricula, String endereco) {
		this.id = id;
		this.nome = nome;
		this.telefone = telefone;
		this.matricula = matricula;
		this.endereco = endereco;
	}

	public double calcularSalario() {
		return salarioBruto - desconto;
	}
}
