package com.redditapp;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.FileChooser;

import java.io.File;
import java.nio.file.Files;
import java.util.List;

public class App extends Application {

    private RedditClient client;
    private TrendAnalyzer analyzer;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        client = RedditClient.getInstance();
        analyzer = new TrendAnalyzer();
        client.addObserver(analyzer);

        VBox root = new VBox(10);
        root.setPadding(new Insets(15));

        // SUBREDDIT BÖLÜMÜ
        HBox subredditBox = new HBox(5);
        TextField subredditField = new TextField();
        Button fetchButton = new Button("Veri Çek");
        subredditBox.getChildren().addAll(subredditField, fetchButton);

        // Metin Dosyası Ekleme
        Button fileButton = new Button("Metin Dosyası Seç");

        ListView<String> listView = new ListView<>();

        TextArea trendArea = new TextArea();
        trendArea.setEditable(false);
        trendArea.setPromptText("Trendler burada gösterilecek");

        // DOSYA BUTONUNU EKLEDİK
        root.getChildren().addAll(
                subredditBox,
                fileButton,
                new Label("Başlıklar:"),
                listView,
                new Label("Trend Analizi:"),
                trendArea
        );

        //METİN DOSYASI ANALİZİ
        fileButton.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Metin Dosyası Seç");
            chooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Metin Dosyaları", "*.txt", "*.md", "*.log")
            );

            File file = chooser.showOpenDialog(stage);
            if (file == null) return;

            try {
                analyzer.clear();
                listView.getItems().clear();
                trendArea.clear();

                String content = Files.readString(file.toPath());

                // ANALİZ ET
                analyzer.analyzeText(content);

                // DOSYAYI SATIR SATIR LİSTEYE EKLE
                List<String> lines = Files.readAllLines(file.toPath());
                listView.getItems().addAll(lines);

                // TRENDLERİ GÖSTER
                trendArea.setText(analyzer.getTrendsAsString());

            } catch (Exception ex) {
                showAlert("Dosya okunamadı: " + ex.getMessage());
            }
        });

        // REDDIT VERİ ÇEKME BUTONU
        fetchButton.setOnAction(e -> {
            String subreddit = subredditField.getText().trim();
            if (subreddit.isEmpty()) {
                showAlert("Lütfen bir subreddit adı girin");
                return;
            }

            listView.getItems().clear();
            trendArea.clear();
            analyzer.clear();

            try {
                List<String> posts = client.fetchTopPosts(subreddit, 20);
                listView.getItems().addAll(posts);

                trendArea.setText(analyzer.getTrendsAsString());
            } catch (Exception ex) {
                showAlert("Veri çekilirken hata: " + ex.getMessage());
            }
        });

        Scene scene = new Scene(root, 600, 500);
        stage.setTitle("Reddit Trend Analiz Uygulaması");
        stage.setScene(scene);
        stage.show();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK);
        alert.showAndWait();
    }
}
