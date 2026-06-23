package com.cadastro;

import com.cadastro.controller.PessoaController;
import com.cadastro.view.PessoaView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("Cadastro de Pessoas - Arquitetura MVC");

        // 1. Instancia a View
        PessoaView view = new PessoaView();

        // 2. Instancia o Controller passando a View
        PessoaController controller = new PessoaController(view);

        // 3. Define a cena usando o layout construído dentro da View
        // Ajustado para acomodar a TableView
        Scene scene = new Scene(view.getLayout(), 480, 420);

        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}