package org.example;

import java.util.HashMap;
import java.util.Map;

public class Translator {
    private final Map<String, String> dictionary;

    public Translator() {
        this.dictionary = new HashMap<>();
    }

    public void addWord(String english, String ukrainian) {
        if (english == null || ukrainian == null || english.trim().isEmpty() || ukrainian.trim().isEmpty()) {
            System.out.println("Слова не можуть бути порожніми!");
            return;
        }
        dictionary.put(english.toLowerCase().trim(), ukrainian.trim());
        System.out.println("Додано: " + english + " -> " + ukrainian);
    }


    public String translate(String phrase) {
        if (phrase == null || phrase.trim().isEmpty()) {
            return "Введіть фразу для перекладу!";
        }

        String[] words = phrase.split("\\s+");
        StringBuilder translatedPhrase = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String punctuation = "";
            String cleanWord = word;

            if (word.matches(".*[.,!?;:]$")) {
                punctuation = word.substring(word.length() - 1);
                cleanWord = word.substring(0, word.length() - 1);
            }

            String translatedWord = dictionary.get(cleanWord.toLowerCase());

            if (translatedWord != null) {
                translatedPhrase.append(translatedWord);
            } else {
                translatedPhrase.append("[").append(cleanWord).append("]");
            }

            translatedPhrase.append(punctuation);

            if (i < words.length - 1) {
                translatedPhrase.append(" ");
            }
        }

        return translatedPhrase.toString();
    }

    public boolean hasWord(String english) {
        return dictionary.containsKey(english.toLowerCase().trim());
    }

    public void printDictionary() {
        if (dictionary.isEmpty()) {
            System.out.println("Словник порожній!");
            return;
        }

        System.out.println("\n" + " ".repeat(50));
        System.out.println("              СЛОВНИК");
        System.out.println(" ".repeat(50));

        dictionary.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.printf("%-20s -> %s\n", entry.getKey(), entry.getValue()));

        System.out.println(" ".repeat(50));
        System.out.println("Всього слів у словнику: " + dictionary.size());
    }

    public int getDictionarySize() {
        return dictionary.size();
    }

    public void clearDictionary() {
        dictionary.clear();
        System.out.println("Словник очищено!");
    }
}