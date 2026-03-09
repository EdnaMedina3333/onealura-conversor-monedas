package com.aluracursos.conversor;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;


public class Request{
        public Moneda buscarMoneda(String monedaBase, String monedaTarget, double cantidad) {
            String apiKey = System.getenv("EXCHANGE_RATE_KEY");

            if (apiKey == null || apiKey.isEmpty()) {
                throw new RuntimeException("ERROR: No se encontró la variable de entorno 'EXCHANGE_RATE_KEY'");
            }

            URI direccion = URI.create("https://v6.exchangerate-api.com/v6/" + apiKey + "/pair/" + monedaBase + "/" + monedaTarget + "/" + cantidad);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(direccion)
                    .GET()
                    .build();

            try {
                HttpResponse<String> response = client
                        .send(request, HttpResponse.BodyHandlers.ofString());
                return new Gson().fromJson(response.body(), Moneda.class);
            } catch (Exception e) {
                throw new RuntimeException("No pude realizar la conversión: " + e.getMessage());
            }
    }
}
