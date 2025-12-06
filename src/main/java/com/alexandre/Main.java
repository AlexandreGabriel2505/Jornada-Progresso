package com.alexandre;

import com.alexandre.model.Habito;
import com.alexandre.model.Tarefa;
import com.alexandre.service.HabitoService;
import com.alexandre.service.TarefaService;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;
import java.util.List;
import java.util.Optional;

public class Main extends Application {

    private TarefaService tarefaService;
    private HabitoService habitoService;
    private BorderPane root;
    private String nomeUsuario; 
    private final int ESPACAMENTO = 15;
    
    @Override
    public void start(Stage stage) {
        // --- 0. INICIALIZAÇÃO ---
        tarefaService = new TarefaService();
        habitoService = new HabitoService();
        
        // 1. Captura o nome
        this.nomeUsuario = capturarNomeUsuario(); 

        // ---  LAYOUT ---
        root = new BorderPane();
        root.setLeft(criarSidebar()); 
        root.setCenter(criarDashboard()); 

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Jornada & Progresso - " + nomeUsuario);
        stage.setScene(scene);
        stage.show();
    }
    
    // --- TELA 1: DASHBOARD (HOME) ---
    private VBox criarDashboard() {
        VBox content = new VBox(ESPACAMENTO);
        content.setPadding(new Insets(40));
        content.setStyle("-fx-background-color: #F9FAFB;"); 
        
        Label dataLabel = new Label("☀ 06/12/2025"); 
        dataLabel.setStyle("-fx-text-fill: #6B7280; -fx-font-size: 12px;");
        
        Label welcomeLabel = new Label("Bem-vindo(a), " + this.nomeUsuario); 
        welcomeLabel.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        welcomeLabel.setStyle("-fx-text-fill: #111827;");

        VBox fraseBox = new VBox(10);
        fraseBox.setPadding(new Insets(20));
        fraseBox.setStyle("-fx-background-color: white; -fx-background-radius: 8; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.05), 5, 0, 0, 2);");
        
        Label tituloFrase = new Label("Frase do dia:");
        tituloFrase.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        Label textoFrase = new Label("\"A disciplina te leva onde a motivação não chega\"");
        textoFrase.setFont(Font.font("Georgia", 18));
        fraseBox.getChildren().addAll(tituloFrase, textoFrase);

        Label progressTitle = new Label("Resumo do Dia:");
        progressTitle.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        progressTitle.setPadding(new Insets(ESPACAMENTO, 0, 5, 0));

        long tarefasTotal = tarefaService.listarTarefas().size();
        long tarefasFeitas = tarefaService.listarTarefas().stream().filter(Tarefa::isConcluida).count();
        long habitosTotal = habitoService.listarHabitos().size();

        Label statTarefas = new Label(String.format("✔ Tarefas: %d concluídas de %d", tarefasFeitas, tarefasTotal)); 
        Label statHabitos = new Label(String.format("⏱ Hábitos monitorados: %d", habitosTotal));
        statTarefas.setStyle("-fx-font-size: 14px; -fx-text-fill: #374151;");
        statHabitos.setStyle("-fx-font-size: 14px; -fx-text-fill: #374151;");
        
        content.getChildren().addAll(dataLabel, welcomeLabel, new Separator(), fraseBox, progressTitle, statTarefas, statHabitos);
        return content;
    }

    // --- TELA 2: TAREFAS ---
    private ScrollPane criarTelaGerenciamentoTarefas() {
        VBox listagemLayout = new VBox(ESPACAMENTO);
        listagemLayout.setPadding(new Insets(20));
        listagemLayout.setAlignment(Pos.TOP_LEFT);
        
        Label titulo = new Label("SUAS TAREFAS");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        
        Button btnAdicionar = new Button("➕ Nova Tarefa");
        btnAdicionar.setOnAction(e -> root.setCenter(criarFormularioTarefas()));

        listagemLayout.getChildren().addAll(titulo, btnAdicionar, new Separator());
        
        List<Tarefa> tarefas = tarefaService.listarTarefas();
        if (tarefas.isEmpty()) {
            listagemLayout.getChildren().add(new Label("Nenhuma tarefa cadastrada."));
        } else {
            for (Tarefa t : tarefas) {
                listagemLayout.getChildren().add(criarItemListaTarefa(t));
            }
        }

        ScrollPane scroll = new ScrollPane(listagemLayout);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: #F9FAFB;");
        return scroll;
    }

    private VBox criarFormularioTarefas() {
        VBox form = new VBox(ESPACAMENTO);
        form.setPadding(new Insets(40));
        form.setStyle("-fx-background-color: #F9FAFB;");

        Label titulo = new Label("CADASTRAR TAREFA");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TextField campoTitulo = new TextField();
        campoTitulo.setPromptText("Título...");
        TextArea campoDescricao = new TextArea();
        campoDescricao.setPromptText("Descrição...");
        campoDescricao.setPrefRowCount(3);

        Button btnSalvar = new Button("SALVAR");
        btnSalvar.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");

        btnSalvar.setOnAction(e -> {
            if (!campoTitulo.getText().isEmpty()) {
                tarefaService.adicionarTarefa(new Tarefa(campoTitulo.getText(), campoDescricao.getText()));
                showAlert(AlertType.INFORMATION, "Sucesso", "Tarefa salva!");
                root.setCenter(criarTelaGerenciamentoTarefas());
            }
        });

        form.getChildren().addAll(titulo, new Label("Título:"), campoTitulo, new Label("Descrição:"), campoDescricao, btnSalvar);
        return form;
    }

    // ITEM DE LISTA TAREFA COM LIXEIRA
    private HBox criarItemListaTarefa(Tarefa tarefa) {
        HBox itemBox = new HBox(10);
        itemBox.setAlignment(Pos.CENTER_LEFT);
        itemBox.setPadding(new Insets(10));
        itemBox.setStyle("-fx-background-color: white; -fx-background-radius: 5; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 3, 0, 0, 1);");
        HBox.setHgrow(itemBox, Priority.ALWAYS);

        CheckBox checkBox = new CheckBox();
        checkBox.setSelected(tarefa.isConcluida());
        
        Label titulo = new Label(tarefa.getTitulo());
        titulo.setStyle(tarefa.isConcluida() ? "-fx-strikethrough: true; -fx-opacity: 0.7;" : "-fx-font-weight: bold;");

        checkBox.setOnAction(e -> {
            tarefa.setConcluida(checkBox.isSelected());
            tarefaService.atualizarTarefa(tarefa);
            root.setCenter(criarDashboard()); 
            root.setCenter(criarTelaGerenciamentoTarefas());
        });
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Botão de Excluir
        Button btnExcluir = new Button("🗑");
        btnExcluir.setStyle("-fx-background-color: transparent; -fx-text-fill: #EF4444; -fx-font-weight: bold; -fx-cursor: hand;");
        
        btnExcluir.setOnAction(e -> {
            Alert confirmacao = new Alert(AlertType.CONFIRMATION);
            confirmacao.setTitle("Excluir Tarefa");
            confirmacao.setHeaderText(null);
            confirmacao.setContentText("Deseja excluir esta tarefa?");
            Optional<ButtonType> result = confirmacao.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                tarefaService.removerTarefa(tarefa);
                root.setCenter(criarTelaGerenciamentoTarefas()); 
            }
        });

        itemBox.getChildren().addAll(checkBox, titulo, spacer, btnExcluir);
        return itemBox;
    }

    // --- TELA 3: HÁBITOS ---
    private ScrollPane criarTelaGerenciamentoHabitos() {
        VBox layout = new VBox(ESPACAMENTO);
        layout.setPadding(new Insets(20));
        
        Label titulo = new Label("SEUS HÁBITOS");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        
        Button btnAdicionar = new Button("➕ Novo Hábito");
        btnAdicionar.setOnAction(e -> root.setCenter(criarFormularioHabitos()));

        layout.getChildren().addAll(titulo, btnAdicionar, new Separator());
        
        List<Habito> habitos = habitoService.listarHabitos();
        if (habitos.isEmpty()) {
            layout.getChildren().add(new Label("Nenhum hábito cadastrado."));
        } else {
            for (Habito h : habitos) {
                layout.getChildren().add(criarItemListaHabito(h));
            }
        }

        ScrollPane scroll = new ScrollPane(layout);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background-color: #F9FAFB;");
        return scroll;
    }

    private VBox criarFormularioHabitos() {
        VBox form = new VBox(ESPACAMENTO);
        form.setPadding(new Insets(40));
        form.setStyle("-fx-background-color: #F9FAFB;");
        
        Label titulo = new Label("CADASTRAR HÁBITO");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));

        TextField campoNome = new TextField();
        campoNome.setPromptText("Ex: Beber Água");
        TextField campoFreq = new TextField();
        campoFreq.setPromptText("Ex: Diário");

        Button btnSalvar = new Button("SALVAR");
        btnSalvar.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white;");

        btnSalvar.setOnAction(e -> {
            if (!campoNome.getText().isEmpty()) {
                habitoService.adicionarHabito(new Habito(campoNome.getText(), campoFreq.getText()));
                showAlert(AlertType.INFORMATION, "Sucesso", "Hábito salvo!");
                root.setCenter(criarTelaGerenciamentoHabitos());
            }
        });

        form.getChildren().addAll(titulo, new Label("Nome:"), campoNome, new Label("Frequência:"), campoFreq, btnSalvar);
        return form;
    }

    // ITEM DE LISTA HÁBITO COM CHECK VERDE E LIXEIRA
    private HBox criarItemListaHabito(Habito habito) {
        HBox itemBox = new HBox(10);
        itemBox.setAlignment(Pos.CENTER_LEFT);
        itemBox.setPadding(new Insets(10));
        itemBox.setStyle("-fx-background-color: white; -fx-background-radius: 5; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.1), 3, 0, 0, 1);");
        HBox.setHgrow(itemBox, Priority.ALWAYS);
        
        Label titulo = new Label(habito.getNome() + " (" + habito.getFrequencia() + ")");
        titulo.setStyle("-fx-font-size: 14px;");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Check Verde para marcar dia
        CheckBox checkDia = new CheckBox("Dia Concluído");
        checkDia.setStyle("-fx-font-weight: bold; -fx-text-fill: #4CAF50;");
        checkDia.setSelected(habito.getDiasSeguidos() > 0);
        
        checkDia.setOnAction(e -> {
            if (checkDia.isSelected()) {
                habito.setDiasSeguidos(habito.getDiasSeguidos() + 1);
            } else {
                habito.setDiasSeguidos(Math.max(0, habito.getDiasSeguidos() - 1));
            }
            habitoService.atualizarHabito(habito);
            root.setCenter(criarDashboard());
            root.setCenter(criarTelaGerenciamentoHabitos());
        });

        // Botão de Excluir
        Button btnExcluir = new Button("🗑");
        btnExcluir.setStyle("-fx-background-color: transparent; -fx-text-fill: #EF4444; -fx-font-size: 14px; -fx-cursor: hand;");
        
        btnExcluir.setOnAction(e -> {
            Alert confirmacao = new Alert(AlertType.CONFIRMATION);
            confirmacao.setTitle("Excluir Hábito");
            confirmacao.setHeaderText(null);
            confirmacao.setContentText("Deseja excluir este hábito?");
            Optional<ButtonType> result = confirmacao.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                habitoService.removerHabito(habito);
                root.setCenter(criarTelaGerenciamentoHabitos());
            }
        });

        itemBox.getChildren().addAll(titulo, spacer, checkDia, btnExcluir);
        return itemBox;
    }

    // --- SIDEBAR E UTILITÁRIOS ---
    private VBox criarSidebar() {
        VBox sidebar = new VBox(10); 
        sidebar.setPadding(new Insets(30, 10, 10, 10));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #111827;"); 

        Button btnHome = criarBotaoMenu("🏠  Home");
        Button btnTarefas = criarBotaoMenu("☑  Tarefas");
        Button btnHabitos = criarBotaoMenu("⏱  Hábitos");
        Button btnProgresso = criarBotaoMenu("📊  Progresso");
        Button btnConquistas = criarBotaoMenu("🏆  Conquistas");
        
        btnHome.setOnAction(e -> root.setCenter(criarDashboard()));
        btnTarefas.setOnAction(e -> root.setCenter(criarTelaGerenciamentoTarefas())); 
        btnHabitos.setOnAction(e -> root.setCenter(criarTelaGerenciamentoHabitos())); 
        
        btnProgresso.setOnAction(e -> showAlert(AlertType.INFORMATION, "Em Breve", "Funcionalidade para próxima etapa."));
        btnConquistas.setOnAction(e -> showAlert(AlertType.INFORMATION, "Em Breve", "Funcionalidade para próxima etapa."));

        sidebar.getChildren().addAll(btnHome, new Separator(), btnTarefas, btnHabitos, btnProgresso, btnConquistas);
        return sidebar;
    }
    
    private Button criarBotaoMenu(String texto) {
        Button btn = new Button(texto);
        btn.setPrefWidth(200);
        btn.setAlignment(Pos.BASELINE_LEFT);
        btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #9CA3AF; -fx-font-size: 14px;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #1F2937; -fx-text-fill: white; -fx-font-size: 14px;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #9CA3AF; -fx-font-size: 14px;"));
        return btn;
    }

    private void showAlert(AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private String capturarNomeUsuario() {
        TextInputDialog dialog = new TextInputDialog("Usuário");
        dialog.setTitle("Bem-vindo");
        dialog.setHeaderText("Identificação");
        dialog.setContentText("Seu nome:");
        Optional<String> result = dialog.showAndWait();
        return result.orElse("Usuário");
    }

    public static void main(String[] args) {
        launch();
    }
}