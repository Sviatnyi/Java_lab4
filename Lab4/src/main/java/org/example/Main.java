package org.example;

import java.util.*;

/**
 * Клас, що представляє літеру (букву).
 */
class Letter {
    private final char value;

    public Letter(char value) {
        this.value = value;
    }

    /**
     * МОДИФІКАЦІЯ: Виводимо літеру в одинарних лапках, щоб показати тип char.
     */
    @Override
    public String toString() {
        return "'" + value + "'";
    }
}

/**
 * Загальний інтерфейс для елементів речення (Слово або Розділовий знак).
 */
interface SentenceMember {
    String toString();
}

/**
 * Клас, що представляє слово.
 * Складається з масиву (списку) об'єктів Letter.
 */
class Word implements SentenceMember {
    private final List<Letter> letters;

    public Word(String wordString) {
        this.letters = new ArrayList<>();
        for (char c : wordString.toCharArray()) {
            this.letters.add(new Letter(c));
        }
    }

    /**
     * МОДИФІКАЦІЯ: Обгортаємо слово в тег Word{...}, щоб було видно структуру об'єкта.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Word{");
        for (Letter l : letters) {
            sb.append(l.toString());
        }
        sb.append("}");
        return sb.toString();
    }
}

/**
 * Клас, що представляє розділовий знак.
 */
class Punctuation implements SentenceMember {
    private final String symbol;

    public Punctuation(String symbol) {
        this.symbol = symbol;
    }

    @Override
    public String toString() {
        return "Punct{" + symbol + "}";
    }
}

/**
 * Клас, що представляє речення.
 * Складається з масиву слів та розділових знаків.
 */
class Sentence {
    private final List<SentenceMember> members;

    public Sentence(String sentenceString) {
        this.members = new ArrayList<>();
        parseSentence(sentenceString);
    }

    private void parseSentence(String sentenceString) {
        // Розбиваємо по пробілах
        String[] rawTokens = sentenceString.trim().split("\\s+");

        for (String token : rawTokens) {
            // Розділяємо слово і знаки (спрощено)
            String wordPart = token.replaceAll("[^a-zA-Zа-яА-ЯіІїЇєЄґҐ0-9]", "");
            String punctPart = token.replaceAll("[a-zA-Zа-яА-ЯіІїЇєЄґҐ0-9]", "");

            if (!wordPart.isEmpty()) {
                members.add(new Word(wordPart));
            }
            if (!punctPart.isEmpty()) {
                members.add(new Punctuation(punctPart));
            }
        }
    }

    public int countWords() {
        int count = 0;
        for (SentenceMember member : members) {
            if (member instanceof Word) {
                count++;
            }
        }
        return count;
    }

    /**
     * МОДИФІКАЦІЯ: Виводимо межі речення явно.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[SENTENCE: ");
        for (int i = 0; i < members.size(); i++) {
            sb.append(members.get(i).toString());
            // Додаємо візуальний роздільник замість звичайного пробілу
            if (i < members.size() - 1 && members.get(i+1) instanceof Word) {
                sb.append(" _ ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}

/**
 * Клас, що представляє текст.
 */
class Text {
    private List<Sentence> sentences;

    public Text(String rawText) {
        this.sentences = new ArrayList<>();
        parseText(rawText);
    }

    private void parseText(String text) {
        // Заміна табуляцій та пробілів одним пробілом
        String cleanedText = text.replaceAll("[\\t\\s]+", " ");
        String[] rawSentences = cleanedText.split("(?<=[.!?])\\s*");

        for (String s : rawSentences) {
            if (!s.isBlank()) {
                sentences.add(new Sentence(s));
            }
        }
    }

    public void sortSentencesByWordCount() {
        sentences.sort(Comparator.comparingInt(Sentence::countWords));
    }

    public List<Sentence> getSentences() {
        return sentences;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Sentence s : sentences) {
            sb.append(s.toString()).append("\n");
        }
        return sb.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Лабораторна робота №4 — Класи (варіант 3418)");

        // --- СПЕЦІАЛЬНИЙ КОМЕНТАР ДЛЯ ДЕМОНСТРАЦІЇ ---
        System.out.println("(!) УВАГА: Виведення модифіковано для демонстрації об'єктної структури.");
        System.out.println("(!) Замість звичайного тексту відображається внутрішня будова класів: [SENTENCE], Word{...}, 'letter'.\n");
        // ---------------------------------------------

        try {
            String rawText = """
                    Уранці над    містом стояв густий туман.
                    Вузькі вулички   сповнені запахом свіжого хліба та мокрого каміння.
                    Старий годинник на ратуші відбив сьому, і вікна будинків засвітилися м’яким світлом.
                    Марко вийшов із дому, накинувши на плечі старе пальто, і рушив до річки.
                    Там, на пристані, вже чекали рибалки, що звикли зустрічати світанок разом із першим подихом вітру.
                    Десь неподалік гавкнула собака, і звук розчинився в густій імлі.
                    Вода тихо торкалася дерев’яних човнів, немов шепотіла щось на своїй мові.
                    Марко зупинився, вдихнув прохолоду і посміхнувся.
                    Новий день починався.
                    """;

            System.out.println("--- 1. Створення та парсинг тексту ---");
            Text textObject = new Text(rawText);

            // Виводимо одне речення для прикладу "до сортування"
            System.out.println("Приклад структури (перше речення):");
            if (!textObject.getSentences().isEmpty()) {
                System.out.println(textObject.getSentences().get(0));
            }

            System.out.println("\n--- 2. Сортування (за кількістю слів) ---");
            textObject.sortSentencesByWordCount();

            System.out.println("Результат:");
            for (Sentence s : textObject.getSentences()) {
                System.out.printf("(Слів: %d) => %s%n", s.countWords(), s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}