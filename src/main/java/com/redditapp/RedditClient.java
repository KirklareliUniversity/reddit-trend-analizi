package com.redditapp;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class RedditClient {

    private static RedditClient instance;
    private List<RedditObserver> observers = new ArrayList<>();

    private RedditClient() { }

    // Singleton
    public static RedditClient getInstance() {
        if (instance == null) {
            instance = new RedditClient();
        }
        return instance;
    }

    // Observer ekleme
    public void addObserver(RedditObserver observer) {
        observers.add(observer);
    }

    // Observer update gönderme
    private void notifyObservers(String postTitle) {
        for (RedditObserver obs : observers) {
            obs.update(postTitle);
        }
    }

    // Redditten veri çekme
    public List<String> fetchTopPosts(String subreddit, int limit) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String url = "https://www.reddit.com/r/" + subreddit + "/top.json?limit=" + limit;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(url))
                .header("User-Agent", "JavaRedditApp/1.0")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request,
                HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        JsonArray posts = json.getAsJsonObject("data").getAsJsonArray("children");

        List<String> titles = new ArrayList<>();
        for (int i = 0; i < posts.size(); i++) {
            JsonObject postData = posts.get(i).getAsJsonObject().getAsJsonObject("data");
            String title = postData.get("title").getAsString();
            titles.add(title);
            notifyObservers(title);  // Observer’a bildir
        }
        return titles;
    }
}
