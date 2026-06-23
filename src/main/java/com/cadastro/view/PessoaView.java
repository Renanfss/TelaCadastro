package com.cadastro.view;

import com.cadastro.model.Pessoa;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class PessoaView {
    private VBox layoutPrincipal;

    private TextField txtNome = new TextField();
    private TextField txtCpf = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtTelefone = new TextField();

    private Button btnSalvar = new Button("Salvar");
    private Button btnCancelar = new Button("Cancelar");
    private Button btnListar = new Button("Listar");


    private TableView<Pessoa> tabelaPessoas = new TableView<>();

    public PessoaView() {
        configurarLayout();
    }

    private void configurarLayout() {
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(10));
        grid.setVgap(10);
        grid.setHgap(10);

        grid.add(new Label("Nome:"), 0, 0);
        grid.add(txtNome, 1, 0);
        grid.add(new Label("CPF:"), 0, 1);
        grid.add(txtCpf, 1, 1);
        grid.add(new Label("E-mail:"), 0, 2);
        grid.add(txtEmail, 1, 2);
        grid.add(new Label("Telefone:"), 0, 3);
        grid.add(txtTelefone, 1, 3);

        HBox boxBotoes = new HBox(10);
        boxBotoes.getChildren().addAll(btnSalvar, btnCancelar, btnListar);

        // Configuração das Colunas da Tabela (Mapeia as propriedades da classe Pessoa)
        TableColumn<Pessoa, String> colNome = new TableColumn<>("Nome");
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colNome.setMinWidth(110);

        TableColumn<Pessoa, String> colCpf = new TableColumn<>("CPF");
        colCpf.setCellValueFactory(new PropertyValueFactory<>("cpf"));
        colCpf.setMinWidth(90);

        TableColumn<Pessoa, String> colEmail = new TableColumn<>("E-mail");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colEmail.setMinWidth(110);

        TableColumn<Pessoa, String> colTelefone = new TableColumn<>("Telefone");
        colTelefone.setCellValueFactory(new PropertyValueFactory<>("telefone"));
        colTelefone.setMinWidth(90);

        tabelaPessoas.getColumns().addAll(colNome, colCpf, colEmail, colTelefone);
        tabelaPessoas.setPrefHeight(150);

        layoutPrincipal = new VBox(15);
        layoutPrincipal.setPadding(new Insets(15));
        layoutPrincipal.getChildren().addAll(grid, boxBotoes, tabelaPessoas);
    }


    public Parent getLayout() { return layoutPrincipal; }
    public TextField getTxtNome() { return txtNome; }
    public TextField getTxtCpf() { return txtCpf; }
    public TextField getTxtEmail() { return txtEmail; }
    public TextField getTxtTelefone() { return txtTelefone; }
    public Button getBtnSalvar() { return btnSalvar; }
    public Button getBtnCancelar() { return btnCancelar; }
    public Button getBtnListar() { return btnListar; }
    public TableView<Pessoa> getTabelaPessoas() { return tabelaPessoas; }
}