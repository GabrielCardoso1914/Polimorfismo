package Polimorfismo;

public class Jornada extends funcionario {

	public Jornada(int id, String nome, String telefone, int matricula, String endereco, double salarioBruto,
			double desconto) {
		super(id, nome, telefone, matricula, endereco);
		this.salarioBruto = salarioBruto;
		this.desconto = desconto;
	}

	@Override
	public double calcularSalario() {
		return salarioBruto - desconto;
	}

}
