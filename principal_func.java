package Polimorfismo;

public class principal_func {

	public static void main(String[] args) {
		Horista horista = new Horista(01, "Joao", "15 99999-9999", 0001, "Rua Norte", 5000, 1500);
		System.out.println("Salario mensal do horista é " + horista.calcularSalario());
		Jornada jornada = new Jornada(02, "Pedro", "15 99999-9998", 0002, "Rua Sul", 3000, 900);
		System.out.println("Salario mensal da jornada é " + jornada.calcularSalario());
		ConsultorPj consultorpj = new ConsultorPj(03, "Alisson", "15 99999-9997", 0003, "Rua Leste", 4000, 1200);
		System.out.println("Salario mensal do consultorpj é " + consultorpj.calcularSalario());
	}
}
