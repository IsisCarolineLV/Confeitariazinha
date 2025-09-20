package application;
import java.util.ArrayList;

public class Bolo {
	private String cobertura;
	private String cor;
	private ArrayList <String> confeitos = new ArrayList<>();
	private int estrelas;
	
	public Bolo() {
		estrelas=3;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getCobertura() {
		return cobertura;
	}
	public void setCobertura(String cobertura) {
		this.cobertura = cobertura;
	}
	public void addConfeito(String novo) {
		confeitos.add(novo);
	}
	public ArrayList<String> getConfeitos(){
		return confeitos;
	}
	public boolean pesquisa(ArrayList<String> lista, String objeto) {
		for(String s: lista) {
			if(s.equals(objeto)) {
				lista.remove(s);
				return true;
			}
		}
		return false;
	}
	
	public int darNota(Bolo boloDesejado) {
		if (!this.cobertura.equals(boloDesejado.getCobertura())) {
			estrelas-=1;
		}
		if (!this.cor.equals(boloDesejado.getCor())) {
			estrelas-=1;
		}
		if(confeitos.size()>boloDesejado.getConfeitos().size()) {
			for(int i=0; i<this.confeitos.size(); i++) {
				if(!pesquisa(boloDesejado.getConfeitos(), this.confeitos.get(i))) {
					estrelas-=1;
					break;
				}
			}
		}else {
			for(int i=0; i<boloDesejado.getConfeitos().size(); i++) {
				if(!pesquisa(confeitos, boloDesejado.getConfeitos().get(i))) {
					estrelas-=1;
					break;
				}
			}
		}
		
		if(boloDesejado.getConfeitos().size()==confeitos.size()) {
			estrelas-=1;
		}
		/*for(int i=0; i<boloFeito.getConfeitos().size(); i++) {
			if(!pesquisa(this.confeitos, boloFeito.getConfeitos().get(i))) {
				estrelas-=1;
				break;
			}
		}*/
		
		if(estrelas<0) estrelas=0;
		return estrelas;
	}
	
	public String imprimir() {
		String a="Cobertura:"+cobertura+"\nCor:"+cor+"\n";
		for(String c: confeitos) {
			a+=c+"\n";
		}
		return a;
	}
}
