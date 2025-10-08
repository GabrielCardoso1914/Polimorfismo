package Polimorfismo;

public class ConsultorPj extends funcionario {

	public ConsultorPj(int id, String nome, String telefone, int matricula, String endereco, double salarioBruto,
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
