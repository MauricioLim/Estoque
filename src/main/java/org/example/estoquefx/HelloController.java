package org.example.estoquefx;

import estoque.Item;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML
    private Label welcomeText;

    @FXML
    private TextField nome;

    @FXML
    private TextField unidade;
    @FXML
    private TextField quantidade;
    @FXML
    private TextField valor;


    @FXML
    protected void onHelloButtonClick() {

        Item teste = new Item(nome.getText(), unidade.getText(), Double.parseDouble(quantidade.getText()), Double.parseDouble(valor.getText()));

        String texto = teste.getNome() + " - " + teste.getUnidade() + " - " + teste.getQuantidade() + " - " + teste.getValor();

        welcomeText.setText(texto);

    }

    public String mensagem(){
        return "Ola mundo";
    }

}
