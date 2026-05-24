package com.cadastro;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.ArrayList;

public class Main extends Application {

    // Armazena as informações em memória
    private ArrayList<Pessoa> listaPessoas = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cadastro de Pessoas");

        TextField txtNome = new TextField();
        TextField txtCpf = new TextField();
        TextField txtEmail = new TextField();
        TextField txtTelefone = new TextField();

        Label lblNome = new Label("Nome:");
        Label lblCpf = new Label("CPF:");
        Label lblEmail = new Label("E-mail:");
        Label lblTelefone = new Label("Telefone:");

        Button btnSalvar = new Button("Salvar");
        Button btnCancelar = new Button("Cancelar");
        Button btnListar = new Button("Listar");

        // CAPTURA DE EVENTOS


        btnSalvar.setOnAction(e -> {
            String nome = txtNome.getText();
            String cpf = txtCpf.getText();
            String email = txtEmail.getText();
            String telefone = txtTelefone.getText();

            if (!nome.isEmpty() && !cpf.isEmpty()) {
                Pessoa novaPessoa = new Pessoa(nome, cpf, email, telefone);
                listaPessoas.add(novaPessoa);
                System.out.println("Sucesso: Pessoa cadastrada com sucesso!");

                limparCampos(txtNome, txtCpf, txtEmail, txtTelefone);
            } else {
                System.out.println("Aviso: Os campos Nome e CPF são obrigatórios.");
            }
        });

        btnCancelar.setOnAction(e -> {
            limparCampos(txtNome, txtCpf, txtEmail, txtTelefone);
            System.out.println("Ação: Campos limpos.");
        });

        btnListar.setOnAction(e -> listarRegistros());

        // OGANIZAÇÃO DA INTERFACE GRÁFICA

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(lblNome, 0, 0);
        grid.add(txtNome, 1, 0);
        grid.add(lblCpf, 0, 1);
        grid.add(txtCpf, 1, 1);
        grid.add(lblEmail, 0, 2);
        grid.add(txtEmail, 1, 2);
        grid.add(lblTelefone, 0, 3);
        grid.add(txtTelefone, 1, 3);

        HBox boxBotoes = new HBox(10);
        boxBotoes.getChildren().addAll(btnSalvar, btnCancelar, btnListar);

        VBox layoutPrincipal = new VBox(15);
        layoutPrincipal.setPadding(new Insets(15));
        layoutPrincipal.getChildren().addAll(grid, boxBotoes);

        Scene scene = new Scene(layoutPrincipal, 350, 250);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void limparCampos(TextField nome, TextField cpf, TextField email, TextField telefone) {
        nome.clear();
        cpf.clear();
        email.clear();
        telefone.clear();
    }

    private void listarRegistros() {
        System.out.println("\n--- Lista de Pessoas Cadastradas ---");
        if (listaPessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado na memória.");
        } else {
            for (Pessoa p : listaPessoas) {
                System.out.println(p.toString());
            }
        }
        System.out.println("------------------------------------\n");
    }

    public static void main(String[] args) {
        launch(args);
    }
}