package com.redditapp;

import java.util.*;
import java.util.stream.Collectors;

public class TrendAnalyzer implements RedditObserver {

    private Map<String, Integer> wordCount = new HashMap<>();
    private Map<String, Integer> previousWordCount = new HashMap<>();

    @Override
    public void update(String postTitle) {
        String[] words = postTitle.toLowerCase().split("\\W+");
        for (String w : words) {
            if (w.length() > 3) { // Kısa kelimeleri ignorla
                wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
            }
        }
    }
    // Metin dosyasının tamamını analiz eder
    public void analyzeText(String text) {
        String[] words = text.toLowerCase().split("\\W+");
        for (String w : words) {
            if (w.length() > 3) {
                wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
            }
        }
    }
    public void clear() {
        previousWordCount = new HashMap<>(wordCount); // Önceki trendleri hafızada tut
        wordCount.clear();
    }

    // Kelime aralık tablosu
    public String getTrendsAsString() {
        return wordCount.entrySet().stream()
                .sorted((a,b) -> b.getValue() - a.getValue())
                .limit(10)
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .collect(Collectors.joining("\n"));
    }

    // Trend tahmini
    public String getPredictedTrends() {
        Map<String, Integer> predictions = new HashMap<>();

        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            String word = entry.getKey();
            int count = entry.getValue();
            int prevCount = previousWordCount.getOrDefault(word, 0);

            int score = count - prevCount; // artış olursa trend olabilir
            if (score > 0) {
                predictions.put(word, score);
            }
        }

            // skor sırasına göre en çok artan kelimeleri seçme
        return predictions.entrySet().stream()
                .sorted((a,b) -> b.getValue() - a.getValue())
                .limit(10)
                .map(entry -> entry.getKey() + " (trend skoru: " + entry.getValue() + ")")
                .collect(Collectors.joining("\n"));
    }
}
