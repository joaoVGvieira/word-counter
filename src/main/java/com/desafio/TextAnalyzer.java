package com.desafio;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TextAnalyzer {

    // Conta uma expressão usando regex
    private int countByRegex(String text, String regex) {
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        while (matcher.find()) count++;
        return count;
    }

    // Conta quantas vezes a frase aparece exatamente como frase/palavra inteira
    public int countPhraseOccurrences(String sourceText, String phrase) {
        if (sourceText == null || phrase == null || phrase.isEmpty()) return 0;

        String regex = "\\b" + Pattern.quote(phrase) + "\\b";
        return countByRegex(sourceText, regex);
    }

    // Conta cada palavra individualmente
    public Map<String, Integer> countWordsInPhrase(String sourceText, String phrase) {
        Map<String, Integer> result = new HashMap<>();
        if (sourceText == null || phrase == null || phrase.isEmpty()) return result;

        for (String word : phrase.split("\\s+")) {
            String regex = "\\b" + Pattern.quote(word) + "\\b";
            result.put(word, countByRegex(sourceText, regex));
        }

        return result;
    }
}
