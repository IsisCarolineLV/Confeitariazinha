package application;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import java.util.Random;
import java.util.ArrayList;

public class Controller {
	
	@FXML
    private Button botaoIniciarJogo;
	
	@FXML
    private Button botaoCereja2;
	
	@FXML
    private Button botaoMorango2;
	
	@FXML
    private AnchorPane panePrincipal;
	
	@FXML
    private AnchorPane panePedido;
	
	@FXML
    private Button botaoIniciar;
	
	@FXML
    private Label textoCobertura;

    @FXML
    private Label textoCor;
	
	@FXML
    private Button botaoCereja;

    @FXML
    private Button botaoCoco;

    @FXML
    private Button botaoFlores;

    @FXML
    private Button botaoGranulado;

    @FXML
    private Button botaoMorango;
	
	@FXML
    private Button botaoNovoBolo;
	
	@FXML
    private Button botaoProximo2;

    @FXML
    private ImageView bolo;

    @FXML
    private ImageView estrelas;
    
    @FXML
    private Button botaoProximo;

    @FXML
    private Button cobertura2Amarelo;

    @FXML
    private Button cobertura2Amarelo1;

    @FXML
    private Button cobertura2Azul;

    @FXML
    private Button cobertura2Azul1;

    @FXML
    private Button cobertura2Branco;

    @FXML
    private Button cobertura2Branco1;

    @FXML
    private Button cobertura2Vermelho;

    @FXML
    private Button cobertura2Vermelho1;
    
    @FXML
    private ImageView cocoRaladoNoBolo;
    
    @FXML
    private ImageView granuladoNoBolo;
    
    @FXML
    private AnchorPane paneCobertura1;

    @FXML
    private AnchorPane paneCobertura2;

    @FXML
    private AnchorPane paneConfeitos1;

    @FXML
    private AnchorPane paneConfeitos2;
    
    @FXML
    private AnchorPane paneInicial;
    
    private boolean seguirMouse = true;
    
    private String coberturaUsada = "";
    private String corUsada="";
    private int numEstrelas;
    private Bolo boloFeito;
    private geradorDePedidos gerador;
    private ArrayList<ImageView> imagensConfeitosUsados = new ArrayList<>();
    private ArrayList<Label> textosConfeitos = new ArrayList<>();
    private ArrayList<String> confeitosUsados = new ArrayList<>();
    
    public void limpaConfeitos() {
    	for(ImageView i: imagensConfeitosUsados) {
    		panePrincipal.getChildren().remove(i);
    	}
    	for(Label l: textosConfeitos) {
    		panePedido.getChildren().remove(l);
    	}
    	textosConfeitos.clear();
    	imagensConfeitosUsados.clear();
    }
    
    public void gerarConfeitoAplicavel(String endereco, int cordX, int cordY) {
    	seguirMouse =true;
    	Image imagem = new Image(getClass().getResource(endereco).toExternalForm());
        ImageView novaImagem = new ImageView(imagem);
        novaImagem.setX(cordX); // Coordenada X
        novaImagem.setY(cordY); // Coordenada Y
        novaImagem.setFitWidth(40); // Define a largura
        novaImagem.setFitHeight(40);
        panePrincipal.getChildren().add(novaImagem);
        panePrincipal.setOnMouseMoved(evento -> {
            if (seguirMouse) {
            	novaImagem.setX(evento.getX() - novaImagem.getFitWidth() / 2); // Centraliza horizontalmente
            	novaImagem.setY(evento.getY() - novaImagem.getFitHeight() / 2); // Centraliza verticalmente
            }
        });
        this.imagensConfeitosUsados.add(novaImagem);
        // Evento de clique do mouse
        panePrincipal.setOnMouseClicked(evento -> {
            seguirMouse = false; // Para o movimento ao clicar
            if(evento.getX()>245 && evento.getX()<505 && evento.getY()>240 && evento.getY()<410) {
            	novaImagem.setX(evento.getX() - novaImagem.getFitWidth() / 2); // Garante que a imagem fique na posição clicada
                novaImagem.setY(evento.getY() - novaImagem.getFitHeight() / 2);
                
            }else {
            	this.imagensConfeitosUsados.remove(novaImagem);
            	panePrincipal.getChildren().remove(novaImagem);
            }
        });       
        
    }
    
    @FXML
    void initialize() {
    	limpaConfeitos();
    	gerador = new geradorDePedidos();
    	boloFeito = new Bolo();
    	Image novaImagem = new Image(getClass().getResource("/application/imagens/boloPelado.png").toExternalForm());
    	bolo.setImage(novaImagem);
    	botaoProximo.setDisable(true);
    	mostrarPedido();
    }
    
    public void escolheCobertura(String cobertura, String cor) {
    	this.coberturaUsada = cobertura;
    	this.corUsada = cor;
    	String nome="/application/imagens/";
    	if(cobertura.equals("calda")) {
    		nome+="cobertura1";
    	}else {
    		nome+="cobertura2";
    	}
    	
    	if(!cor.equals("branco")) {
    		nome+=cor;
    	}
    	nome+=".png";
    	Image novaImagem = new Image(getClass().getResource(nome).toExternalForm());
    	bolo.setImage(novaImagem);
    	botaoProximo.setDisable(false);
    }

    @FXML
    void clicouCaldaAmarela(ActionEvent event) {
    	escolheCobertura("calda", "amarelo");
    }

    @FXML
    void clicouCaldaAzul(ActionEvent event) {
    	escolheCobertura("calda", "azul");
    }

    @FXML
    void clicouCaldaBranca(ActionEvent event) {
    	escolheCobertura("calda", "branco");
    }

    @FXML
    void clicouCaldaVermelha(ActionEvent event) {
    	escolheCobertura("calda", "vermelho");
    }

    @FXML
    void clicouChantillyAmarelo(ActionEvent event) {
    	escolheCobertura("chantilly", "amarelo");
    }

    @FXML
    void clicouChantillyAzul(ActionEvent event) {
    	escolheCobertura("chantilly", "azul");
    }

    @FXML
    void clicouChantillyBranco(ActionEvent event) {
    	escolheCobertura("chantilly", "branco");
    }

    @FXML
    void clicouChantillyVermelho(ActionEvent event) {
    	escolheCobertura("chantilly", "vermelho");
    }
    public boolean jaExiste(String confeito, ArrayList<String> lista) {
		for(String c: lista) {
			if(c.equals(confeito))
				return true;
		}
		return false;
	}
    
    @FXML
    void clicouFlores(ActionEvent event) {
    	Random random = new Random();
    	String qualFlor = "/application/imagens/flor";
    	qualFlor+=random.nextInt(1,5)+".png";
    	this.gerarConfeitoAplicavel(qualFlor,70,400);
    	if(!jaExiste("flores", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("flores");
    }

    @FXML
    void clicouGranulado(ActionEvent event) {
    	botaoProximo2.setDisable(false);
    	granuladoNoBolo.setVisible(true);
    	if(!jaExiste("granulado", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("granulado");
    }

    @FXML
    void clicouMorango(ActionEvent event) {
    	this.gerarConfeitoAplicavel("/application/imagens/morango.png", 600 , 350);
    	if(!jaExiste("morango", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("morango");
    }
    
    @FXML
    void clicouMorango2(ActionEvent event) {
    	this.gerarConfeitoAplicavel("/application/imagens/morango2.png", 600 , 350);
    	if(!jaExiste("morango", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("morango");
    }
    
    @FXML
    void clicouCocoRalado(ActionEvent event) {
    	botaoProximo2.setDisable(false);
    	cocoRaladoNoBolo.setVisible(true);
    	if(!jaExiste("coco ralado", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("coco ralado");
    }
    
    @FXML
    void clicouCereja(ActionEvent event) {
    	this.gerarConfeitoAplicavel("/application/imagens/cereja.png", 600 , 150);
    	if(!jaExiste("cereja", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("cereja");
    }
    
    @FXML
    void clicouCereja2(ActionEvent event) {
    	this.gerarConfeitoAplicavel("/application/imagens/cereja2.png", 600 , 150);
    	if(!jaExiste("cereja", boloFeito.getConfeitos()))
    		boloFeito.addConfeito("cereja");
    }

    @FXML
    void clicouEmProximo(ActionEvent event) {
    	botaoProximo.setVisible(false);
    	botaoProximo2.setVisible(true);
    	paneCobertura1.setVisible(false);
    	paneCobertura2.setVisible(false);
    	paneConfeitos1.setVisible(true);
    	paneConfeitos2.setVisible(true);
    	boloFeito.setCobertura(coberturaUsada);
    	boloFeito.setCor(corUsada);
    }
    
    @FXML
    void clicouEmProximo2(ActionEvent event) {
    	paneConfeitos1.setVisible(false);
    	paneConfeitos2.setVisible(false);
    	botaoProximo2.setVisible(false);
    	botaoNovoBolo.setVisible(true);
    	numEstrelas = boloFeito.darNota(gerador.getBoloPedido());
    	String nome = "/application/imagens/";
    	switch(numEstrelas) {
    		case 0:
    			nome = null;
    			break;
    		case 1: 
    			nome+="estrela.png";
    			break;
    		default:
    			nome+= numEstrelas+"estrelas.png";
    			break;
    	}
    	estrelas.setScaleX(numEstrelas);
    	estrelas.setScaleY(numEstrelas);
    	Image novaImagem = new Image(getClass().getResource(nome).toExternalForm());
    	estrelas.setImage(novaImagem);
    	estrelas.setVisible(true);
    }
    
    @FXML
    void clicouEmNovoBolo(ActionEvent event) {
    	this.initialize();
    	estrelas.setVisible(false);
    	botaoNovoBolo.setVisible(false);
    	botaoProximo.setVisible(true);
    	paneCobertura1.setVisible(true);
    	paneCobertura2.setVisible(true);
    	granuladoNoBolo.setVisible(false);
    	cocoRaladoNoBolo.setVisible(false);
    }
    
    public void mostrarPedido() {
    	if(gerador.getBoloPedido().getCobertura().equals("chantilly")) {
    		textoCobertura.setText("Cobertura:  "+gerador.getBoloPedido().getCobertura()+" "+ gerador.getBoloPedido().getCor());
    	} else {
    		String color = gerador.getBoloPedido().getCor();
    		if(!color.equals("azul")) {
    			color = color.substring(0, color.length() - 1);	//retira a letra o do final
    			color+="a";
    		}
    		textoCobertura.setText("Cobertura:  "+gerador.getBoloPedido().getCobertura()+" "+ color);
    	}
    	for(int i=0; i<gerador.getConfeitos().size();i++) {
    		Label textoNovo = new Label();
    		textoNovo.setText("*"+gerador.getConfeitos().get(i));
    		textoNovo.setLayoutX(114);
    		textoNovo.setLayoutY(189+(60*i));
    		textoNovo.setFont(new Font("Arial", 32));
    		textosConfeitos.add(textoNovo);
    		panePedido.getChildren().add(textoNovo);
    	}
    	panePedido.setVisible(true);
    }
    
    @FXML
    void clicouIniciar(ActionEvent event) {
    	panePedido.setVisible(false);
    }
    
    @FXML
    void clicouIniciarJogo(ActionEvent event) {
    	panePedido.setVisible(true);
    	paneInicial.setVisible(false);
    }

}


