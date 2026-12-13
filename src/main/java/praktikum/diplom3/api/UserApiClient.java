package praktikum.diplom3.api;

import io.qameta.allure.Step;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserApiClient {
    private static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/api";
    private static final Pattern ACCESS_TOKEN_PATTERN =
            Pattern.compile("\"accessToken\"\\s*:\\s*\"([^\"]+)\"");

    private final HttpClient httpClient = HttpClient.newHttpClient();

    @Step("Создать пользователя через API: {email}")
    public String createUser(String name, String email, String password) {
        String body = String.format(
                "{\"name\":\"%s\",\"email\":\"%s\",\"password\":\"%s\"}", name, email, password);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/auth/register"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = send(request);
        if (response.statusCode() != 200) {
            throw new IllegalStateException("Не удалось создать пользователя: HTTP "
                    + response.statusCode() + " " + response.body());
        }
        return extractAccessToken(response.body());
    }

    @Step("Удалить пользователя через API")
    public void deleteUser(String accessToken) {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/auth/user"))
                .header("Authorization", accessToken)
                .DELETE()
                .build();

        HttpResponse<String> response = send(request);
        if (response.statusCode() != 202) {
            throw new IllegalStateException("Не удалось удалить пользователя: HTTP "
                    + response.statusCode() + " " + response.body());
        }
    }

    @Step("Удалить пользователя через API, если он существует: {email}")
    public boolean deleteUserIfExists(String email, String password) {
        String accessToken = login(email, password);
        if (accessToken == null) {
            return false;
        }
        deleteUser(accessToken);
        return true;
    }

    private String login(String email, String password) {
        String body = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password);
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> response = send(request);
        return response.statusCode() == 200 ? extractAccessToken(response.body()) : null;
    }

    private HttpResponse<String> send(HttpRequest request) {
        try {
            return httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        } catch (IOException | InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Ошибка запроса к API", e);
        }
    }

    private String extractAccessToken(String body) {
        Matcher matcher = ACCESS_TOKEN_PATTERN.matcher(body);
        if (!matcher.find()) {
            throw new IllegalStateException("В ответе API нет accessToken: " + body);
        }
        return matcher.group(1);
    }
}
