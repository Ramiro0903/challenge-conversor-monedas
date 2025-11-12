package com.mx.alura.process;

import com.google.gson.Gson;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaConversion {
    public Conversion realizaConversion(int opcion, float cantidad){
        String monedaOrigen = "";
        String monedaSalida = "";

        if(opcion == 1){
            monedaOrigen= "USD";
            monedaSalida= "ARS";
        } else if (opcion == 2) {
            monedaOrigen= "ARS";
            monedaSalida= "USD";
        } else if (opcion == 3) {
            monedaOrigen= "USD";
            monedaSalida= "BRL";
        } else if (opcion == 4) {
            monedaOrigen= "BRL";
            monedaSalida= "USD";
        } else if (opcion == 5) {
            monedaOrigen= "USD";
            monedaSalida= "COP";
        } else if (opcion == 6) {
            monedaOrigen= "COP";
            monedaSalida= "USD";
        } else if (opcion == 7) {
            monedaOrigen= "USD";
            monedaSalida= "MXN";
        } else if (opcion == 8) {
            monedaOrigen= "MXN";
            monedaSalida= "USD";
        }

        URI direccionApi= URI.create("https://v6.exchangerate-api.com/v6/cbb8093fda46eb9c62b87597/pair/" + monedaOrigen + "/"
                + monedaSalida + "/" + cantidad);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(direccionApi)
                .build();
        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());
            return new Gson().fromJson(response.body(), Conversion.class);
        } catch (Exception e) {
            throw new RuntimeException("No realizó la conversión.");
        }
    }
}
