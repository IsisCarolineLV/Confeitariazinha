package application;
import java.util.Random;
import java.util.ArrayList;

public class geradorDePedidos {
	private Random random = new Random();
	private int confeitos = random.nextInt(1,6);
	private ArrayList <String> tipos = new ArrayList<>();
	private ArrayList <String> coberturas = new ArrayList<>();
	private ArrayList <String> cores = new ArrayList<>();
	private Bolo bolo = new Bolo();
	
	public geradorDePedidos() {
		tipos.add("cereja");
		tipos.add("granulado");
		tipos.add("coco ralado");
		tipos.add("flores");
		tipos.add("morango");
		coberturas.add("chantilly");
		coberturas.add("calda");
		cores.add("branco");
		cores.add("vermelho");
		cores.add("azul");
		cores.add("amarelo");
		gerarPedido();
	}
	public String sorteia(ArrayList<String> lista) {
		String sorteado = lista.get(random.nextInt(lista.size()));
		lista.remove(sorteado);
		return sorteado;
	}
	public void gerarPedido() {
		bolo.setCor(sorteia(cores));
		bolo.setCobertura(sorteia(coberturas));
		for(int i=0; i<confeitos; i++) {
			bolo.addConfeito(sorteia(tipos));
		}
	}
	public Bolo getBoloPedido() {
		return bolo;
	}
	public String imprimir() {
		return "Cobertura:"+ bolo.getCobertura()+
				"\nCor:"+bolo.getCor()+"\n";
	}
	public ArrayList<String> getConfeitos(){
		return bolo.getConfeitos();
	}
}
