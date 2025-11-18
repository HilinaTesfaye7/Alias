package utils;

import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

public class APIClient {

    public static Response get(String baseUrl, String endpoint) {
        return given()
                .baseUri(baseUrl)
                .when()
                .get(endpoint);
    }

    public static Response getWithHeaders(String baseUrl, String endpoint, Map<String, String> headers) {
        return given()
                .baseUri(baseUrl)
                .headers(headers)
                .when()
                .get(endpoint);
    }

    public static Response post(String baseUrl, String endpoint, Object body) {
        return given()
                .baseUri(baseUrl)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint);
    }

    public static Response postWithHeaders(String baseUrl, String endpoint, Map<String, String> headers, Object body) {
        return given()
                .baseUri(baseUrl)
                .headers(headers)
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post(endpoint);
    }

    public static Response deleteWithHeaders(String baseUrl, String endpoint, Map<String, String> headers) {
        return given()
                .baseUri(baseUrl)
                .headers(headers)
                .when()
                .delete(endpoint);
    }
}
