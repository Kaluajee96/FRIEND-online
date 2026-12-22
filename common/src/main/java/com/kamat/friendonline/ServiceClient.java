package com.kamat.friendonline;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;

public final class ServiceClient {
    private final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5)).build();
    private final String baseUrl;

    public ServiceClient(String baseUrl) {
        this.baseUrl = baseUrl.replaceAll("/+$", "");
    }

    public CompletableFuture<String> getFriends() {
        return request("GET", "/v1/friends", null);
    }

    public CompletableFuture<String> sendFriendRequest(String friendName) {
        return request("POST", "/v1/friends/request",
                "{\"friendName\":\"" + escape(friendName) + "\"}");
    }

    public CompletableFuture<String> createInvite(String target, String worldMode) {
        return request("POST", "/v1/invites",
                "{\"target\":\"" + escape(target) + "\",\"worldMode\":\"" + escape(worldMode) + "\"}");
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private CompletableFuture<String> request(String method, String path, String body) {
        try {
            HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(baseUrl + path))
                    .timeout(Duration.ofSeconds(10))
                    .header("Content-Type", "application/json");
            if ("GET".equals(method)) builder.GET();
            else builder.POST(HttpRequest.BodyPublishers.ofString(body == null ? "{}" : body));
            return client.sendAsync(builder.build(), HttpResponse.BodyHandlers.ofString())
                    .thenApply(response -> {
                        if (response.statusCode() < 200 || response.statusCode() >= 300)
                            throw new RuntimeException("FRIEND online service returned HTTP " + response.statusCode());
                        return response.body();
                    });
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }
}
