package com.desafio;

import java.util.Map;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PageFetcher fetcher = new PageFetcher();
        TextAnalyzer analyzer = new TextAnalyzer();

        try {
            System.out.println("inicio do programa de contagem de palavras/frases na web");
            
            System.out.print("URL de entrada: ");
            String url = scanner.nextLine();

            System.out.print("Frase a procurar: ");
            String phrase = scanner.nextLine();

            System.out.println("Aguarde, acessando URL...");
            String pageContent = fetcher.fetchTextFromUrl(url);

            // 1. Contar a frase completa
            int phraseCount = analyzer.countPhraseOccurrences(pageContent, phrase);
            
            // 2. Contar palavras individuais
            Map<String, Integer> wordsCount = analyzer.countWordsInPhrase(pageContent, phrase);

            // Resultados
            System.out.println("\nResultados:");
            System.out.println("\"" + phrase + "\" => repete " + phraseCount + " vezes");

            for (Map.Entry<String, Integer> entry : wordsCount.entrySet()) {
                System.out.println("\"" + entry.getKey() + "\" => repete " + entry.getValue() + " vezes");
            }

        } catch (Exception e) {
            System.err.println("Ocorreu um erro ao processar: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}