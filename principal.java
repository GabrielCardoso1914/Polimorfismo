package Polimorfismo;

public class principal {
	public static void main(String[] args) {
		lobo lobo = new lobo("Thor", "M", "Qualquer");
		lobo.emitirSom();
		leao leao = new leao("Max", "M", "Qualquer");
		leao.emitirSom();
		tigre tigre = new tigre("Sky", "M", "Qualquer");
		tigre.emitirSom();
		cachorro cachorro = new cachorro("Bili", "M", "Qualquer");
		cachorro.emitirSom();
		gato gato = new gato("Nina", "F", "Qualquer");
		gato.emitirSom();
	}
}
