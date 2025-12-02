package com.desafio;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.io.IOException;

public class PageFetcher {

    public String fetchTextFromUrl(String url) throws IOException {
        // O Jsoup conecta, baixa e o .text() já remove as tags HTML, deixando só o texto visível.
        Document doc = Jsoup.connect(url)
                .userAgent("Mozilla/5.0") // Evita bloqueios simples simulando um navegador
                .timeout(5000)
                .get();
        return doc.body().text();
    }
}