
package com.astronet.planet;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class NasaApiClient {

    private static final String API_URL =
            "https://exoplanetarchive.ipac.caltech.edu/TAP/sync";

    private final HttpClient httpClient;

    public NasaApiClient() {
        this.httpClient = HttpClient.newHttpClient();
    }

    public String searchPlanet(String planetName) throws Exception {

        String safePlanetName = planetName.replace("'", "''");

        String query = "SELECT TOP 5 pl_name, hostname, disc_year "
                + "FROM pscomppars "
                + "WHERE pl_name LIKE '%" + safePlanetName + "%'";

        String encodedQuery = URLEncoder.encode(
                query, StandardCharsets.UTF_8);

        String url = API_URL + "?query=" + encodedQuery + "&format=json";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request, HttpResponse.BodyHandlers.ofString());

        return response.body();
    }
}

