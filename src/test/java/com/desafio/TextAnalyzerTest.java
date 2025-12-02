package com.desafio;

import org.junit.jupiter.api.Test;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class TextAnalyzerTest {

    @Test
    public void testCountPhrase() {
        TextAnalyzer analyzer = new TextAnalyzer();
        String text = "O rato roeu a roupa do rei de Roma. O rei ficou bravo '";
        
        assertEquals(2, analyzer.countPhraseOccurrences(text, "rei"));
        assertEquals(1, analyzer.countPhraseOccurrences(text, "Roma"));
        assertEquals(0, analyzer.countPhraseOccurrences(text, "Java"));
    }

    @Test
    public void testCountWords() {
        TextAnalyzer analyzer = new TextAnalyzer();
        String text = "Los bloques de construcción son la base de los bloques de la vida. Los bloques ayudan a crear estructuras sólidas.";
        String phrase = "bloques de";

        Map<String, Integer> result = analyzer.countWordsInPhrase(text, phrase);

        assertEquals(3, result.get("bloques"));
        assertEquals(3, result.get("de"));
    }
}