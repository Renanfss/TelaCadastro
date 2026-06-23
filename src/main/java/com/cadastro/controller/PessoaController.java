package com.cadastro.controller;

import com.cadastro.model.Pessoa;
import com.cadastro.view.PessoaView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.ArrayList;

public class PessoaController {
    private PessoaView view;

    // Armazenamento em memória
    private ArrayList<Pessoa> listaPessoas = new ArrayList<>();

    private ObservableList<Pessoa> dadosTabela = FXCollections.observableArrayList();

    public PessoaController(PessoaView view) {
        this.view = view;

        this.view.getTabelaPessoas().setItems(dadosTabela);
        vincularEventos();
    }

    private void vincularEventos() {
        view.getBtnSalvar().setOnAction(e -> salvarPessoa());
        view.getBtnCancelar().setOnAction(e -> limparFormulario());
        view.getBtnListar().setOnAction(e -> listarNoConsole());
    }

    private void salvarPessoa() {
        String nome = view.getTxtNome().getText();
        String cpf = view.getTxtCpf().getText();
        String email = view.getTxtEmail().getText();
        String telefone = view.getTxtTelefone().getText();

        if (!nome.isEmpty() && !cpf.isEmpty()) {

            Pessoa novaPessoa = new Pessoa(nome, cpf, email, telefone);

            listaPessoas.add(novaPessoa);
            dadosTabela.add(novaPessoa);

            System.out.println("Sucesso: Pessoa cadastrada com sucesso!");
            limparCampos();
        } else {
            System.out.println("Aviso: Os campos Nome e CPF são obrigatórios.");
        }
    }

    private void limparFormulario() {
        limparCampos();
        System.out.println("Ação: Campos limpos.");
    }

    private void limparCampos() {
        view.getTxtNome().clear();
        view.getTxtCpf().clear();
        view.getTxtEmail().clear();
        view.getTxtTelefone().clear();
    }

    private void listarNoConsole() {
        System.out.println("\n--- Lista de Pessoas Cadastradas (Console) ---");
        if (listaPessoas.isEmpty()) {
            System.out.println("Nenhum registro encontrado na memória.");
        } else {
            for (Pessoa p : listaPessoas) {
                System.out.println(p.toString());
            }
        }
        System.out.println("------------------------------------\n");
    }
}