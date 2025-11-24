package com.alexandre;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        //BARRA LATERAL
        VBox sidebar = new VBox(20); // Espaçamento
        sidebar.setPadding(new Insets(30));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #111827;"); // Fundo escuro

        //botão HOME
        Label menuHome = criarItemMenu("🏠  Home", true);

        // Add o Home na barra lateral
        sidebar.getChildren().add(menuHome);

        //CONTEÚDO PRINCIPAL
        VBox content = new VBox(15);
        content.setPadding(new Insets(40));
        content.setStyle("-fx-background-color: #F9FAFB;"); 
        HBox.setHgrow(content, Priority.ALWAYS); 

        // Cabeçalho
        Label dataLabel = new Label("☀ 23/11/2025");
        dataLabel.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 12px;");
        
        Label welcomeLabel = new Label("Bem-vindo(a), Usuário(a)");
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        welcomeLabel.setStyle("-fx-text-fill: #111827;");

        //Box da Frase do Dia
        VBox fraseBox = new VBox(10);
        fraseBox.setPadding(new Insets(20));
        fraseBox.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");
        
        Label tituloFrase = new Label("Frase do dia:");
        tituloFrase.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        
        Label textoFrase = new Label("\"A disciplina te leva onde a\nmotivação não chega\"");
        textoFrase.setFont(Font.font("Georgia", 18));
        textoFrase.setWrapText(true);

        fraseBox.getChildren().addAll(tituloFrase, textoFrase);

        //Seção de Progresso
        Label tituloProgresso = new Label("Progresso do seu dia");
        tituloProgresso.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        tituloProgresso.setPadding(new Insets(20, 0, 5, 0));

        Label statTarefas = new Label("✔ Tarefas concluídas: 2/5");
        statTarefas.setStyle("-fx-font-size: 14px; -fx-text-fill: #374151;");
        
        Label statHabitos = new Label("🍃 Hábitos cumpridos: 1/3");
        statHabitos.setStyle("-fx-font-size: 14px; -fx-text-fill: #374151;");

        // Badge "No Foco"
        Label badgeFoco = new Label("Você está há 4 dias no foco!");
        badgeFoco.setPadding(new Insets(8, 12, 8, 12));
        badgeFoco.setStyle("-fx-background-color: #E5E7EB; -fx-text-fill: #374151; -fx-background-radius: 15; -fx-font-weight: bold;");
        
        VBox badgeContainer = new VBox(badgeFoco);
        badgeContainer.setPadding(new Insets(15, 0, 0, 0));

        content.getChildren().addAll(
            dataLabel, 
            welcomeLabel, 
            new Label(""), 
            fraseBox, 
            tituloProgresso, 
            statTarefas, 
            statHabitos,
            badgeContainer
        );

        //MONTAGEM DA TELA
        HBox root = new HBox(sidebar, content);
        Scene scene = new Scene(root, 750, 500);
        stage.setTitle("Jornada & Progresso");
        stage.setScene(scene);
        stage.show();
    }

    // Método para criar o botão bonito
    private Label criarItemMenu(String texto, boolean ativo) {
        Label label = new Label(texto);
        label.setFont(Font.font("Arial", 14));
        if (ativo) {
            label.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
        } else {
            label.setStyle("-fx-text-fill: #9CA3AF;");
        }
        label.setPadding(new Insets(5));
        return label;
    }

    public static void main(String[] args) {
        launch();
    }
}