package application;

public class Mecanica {
	private geradorDePedidos pedidoNovo;
	private Bolo boloFeito;
	
	public void novoBolo() {
		geradorDePedidos pedidoNovo = new geradorDePedidos();
		Bolo boloFeito = new Bolo();
	}
	public int entregarBolo() {
		return pedidoNovo.getBoloPedido().darNota(boloFeito);
	}
}
