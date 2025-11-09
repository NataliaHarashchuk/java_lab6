package org.example;

import java.util.Scanner;

public class TranslatorApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Translator translator = new Translator();

        initializeDictionary(translator);

        System.out.println("\n" + " ".repeat(60));
        System.out.println("        АНГЛО-УКРАЇНСЬКИЙ ПЕРЕКЛАДАЧ");
        System.out.println(" ".repeat(60));
        System.out.println("Словник наповнено базовими словами.");
        System.out.println("Ви можете додати власні слова або відразу почати переклад.\n");

        boolean running = true;

        while (running) {
            displayMenu();
            System.out.print("Виберіть опцію: ");

            try {
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        translatePhrase(scanner, translator);
                        break;

                    case "2":
                        addNewWord(scanner, translator);
                        break;

                    case "3":
                        translator.printDictionary();
                        break;

                    case "4":
                        addMultipleWords(scanner, translator);
                        break;

                    case "5":
                        System.out.print("Ви впевнені? (так/ні): ");
                        String confirm = scanner.nextLine().trim().toLowerCase();
                        if (confirm.equals("так") || confirm.equals("yes")) {
                            translator.clearDictionary();
                            initializeDictionary(translator);
                        }
                        break;

                    case "0":
                        System.out.println("\n" + "=".repeat(60));
                        System.out.println("Дякуємо за використання перекладача! До побачення!");
                        System.out.println("=".repeat(60));
                        running = false;
                        break;

                    default:
                        System.out.println("Неправильний вибір! Спробуйте ще раз.");
                }

            } catch (Exception e) {
                System.out.println("Помилка: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMenu() {
        System.out.println("\n" + " ".repeat(60));
        System.out.println("МЕНЮ:");
        System.out.println("  1. Перекласти фразу");
        System.out.println("  2. Додати нове слово до словника");
        System.out.println("  3. Показати весь словник");
        System.out.println("  4. Додати декілька слів підряд");
        System.out.println("  5. Очистити та перезавантажити словник");
        System.out.println("  0. Вихід");
        System.out.println(" ".repeat(60));
    }

    private static void translatePhrase(Scanner scanner, Translator translator) {
        System.out.println("\n    ПЕРЕКЛАД ФРАЗИ    ");
        System.out.print("Введіть фразу англійською: ");
        String phrase = scanner.nextLine().trim();

        if (phrase.isEmpty()) {
            System.out.println("Фраза не може бути порожньою!");
            return;
        }

        String translation = translator.translate(phrase);

        System.out.println("\n" + "═".repeat(60));
        System.out.println("Оригінал:  " + phrase);
        System.out.println("Переклад:  " + translation);
        System.out.println(" ".repeat(60));

        // Перевірка, чи є неперекладені слова
        if (translation.contains("[") && translation.contains("]")) {
            System.out.println("\nДеякі слова не знайдено у словнику (позначені [ ])");
            System.out.println("Додайте їх через меню 'Додати нове слово'");
        }
    }

    private static void addNewWord(Scanner scanner, Translator translator) {
        System.out.println("\n    ДОДАВАННЯ НОВОГО СЛОВА    ");
        System.out.print("Введіть слово англійською: ");
        String english = scanner.nextLine().trim();

        if (english.isEmpty()) {
            System.out.println("Слово не може бути порожнім!");
            return;
        }

        if (translator.hasWord(english)) {
            System.out.println("Це слово вже є у словнику!");
            System.out.print("Хочете замінити переклад? (так/ні): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!confirm.equals("так") && !confirm.equals("yes")) {
                System.out.println("Операція скасована.");
                return;
            }
        }

        System.out.print("Введіть переклад українською: ");
        String ukrainian = scanner.nextLine().trim();

        translator.addWord(english, ukrainian);
    }

    private static void addMultipleWords(Scanner scanner, Translator translator) {
        System.out.println("\n    ДОДАВАННЯ ДЕКІЛЬКОХ СЛІВ    ");
        System.out.println("Введіть пари слів у форматі: англійське слово -> український переклад");
        System.out.println("Для завершення введіть порожній рядок");

        int count = 0;
        while (true) {
            System.out.print("\nСлово " + (count + 1) + " (або Enter для завершення): ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                break;
            }

            if (!input.contains("->")) {
                System.out.println("Неправильний формат! Використовуйте: english -> український");
                continue;
            }

            String[] parts = input.split("->");
            if (parts.length != 2) {
                System.out.println("Неправильний формат! Використовуйте: english -> український");
                continue;
            }

            String english = parts[0].trim();
            String ukrainian = parts[1].trim();

            translator.addWord(english, ukrainian);
            count++;
        }

        System.out.println("\nДодано " + count + " слів до словника!");
    }

    private static void initializeDictionary(Translator translator) {
        translator.addWord("hello", "привіт");
        translator.addWord("world", "світ");
        translator.addWord("good", "добрий");
        translator.addWord("morning", "ранок");
        translator.addWord("evening", "вечір");
        translator.addWord("night", "ніч");
        translator.addWord("day", "день");
        translator.addWord("book", "книга");
        translator.addWord("cat", "кіт");
        translator.addWord("dog", "собака");
        translator.addWord("house", "будинок");
        translator.addWord("car", "автомобіль");
        translator.addWord("love", "любов");
        translator.addWord("life", "життя");
        translator.addWord("friend", "друг");
        translator.addWord("family", "сім'я");
        translator.addWord("mother", "мати");
        translator.addWord("father", "батько");
        translator.addWord("child", "дитина");
        translator.addWord("water", "вода");
        translator.addWord("food", "їжа");
        translator.addWord("work", "робота");
        translator.addWord("school", "школа");
        translator.addWord("university", "університет");
        translator.addWord("student", "студент");
        translator.addWord("teacher", "вчитель");
        translator.addWord("computer", "комп'ютер");
        translator.addWord("phone", "телефон");
        translator.addWord("internet", "інтернет");
        translator.addWord("music", "музика");
        translator.addWord("movie", "фільм");
        translator.addWord("game", "гра");
        translator.addWord("sport", "спорт");
        translator.addWord("football", "футбол");
        translator.addWord("basketball", "баскетбол");
        translator.addWord("time", "час");
        translator.addWord("year", "рік");
        translator.addWord("month", "місяць");
        translator.addWord("week", "тиждень");
        translator.addWord("today", "сьогодні");
        translator.addWord("tomorrow", "завтра");
        translator.addWord("yesterday", "вчора");
        translator.addWord("now", "зараз");
        translator.addWord("later", "пізніше");
        translator.addWord("early", "рано");
        translator.addWord("late", "пізно");
        translator.addWord("big", "великий");
        translator.addWord("small", "малий");
        translator.addWord("beautiful", "гарний");
        translator.addWord("ugly", "некрасивий");
        translator.addWord("fast", "швидкий");
        translator.addWord("slow", "повільний");
        translator.addWord("hot", "гарячий");
        translator.addWord("cold", "холодний");
        translator.addWord("warm", "теплий");
        translator.addWord("cool", "прохолодний");
        translator.addWord("happy", "щасливий");
        translator.addWord("sad", "сумний");
        translator.addWord("angry", "злий");
        translator.addWord("tired", "втомлений");
        translator.addWord("hungry", "голодний");
        translator.addWord("thirsty", "спраглий");
        translator.addWord("yes", "так");
        translator.addWord("no", "ні");
        translator.addWord("maybe", "можливо");
        translator.addWord("please", "будь ласка");
        translator.addWord("thank", "дякую");
        translator.addWord("you", "ти");
        translator.addWord("welcome", "ласкаво просимо");
        translator.addWord("sorry", "вибачте");
        translator.addWord("excuse", "пробачте");
        translator.addWord("help", "допомога");
        translator.addWord("question", "питання");
        translator.addWord("answer", "відповідь");
        translator.addWord("problem", "проблема");
        translator.addWord("solution", "рішення");
        translator.addWord("idea", "ідея");
        translator.addWord("think", "думати");
        translator.addWord("know", "знати");
        translator.addWord("understand", "розуміти");
        translator.addWord("speak", "говорити");
        translator.addWord("listen", "слухати");
        translator.addWord("read", "читати");
        translator.addWord("write", "писати");
        translator.addWord("learn", "вчити");
        translator.addWord("teach", "навчати");
        translator.addWord("study", "навчатися");
        translator.addWord("play", "грати");
        translator.addWord("run", "бігти");
        translator.addWord("walk", "ходити");
        translator.addWord("jump", "стрибати");
        translator.addWord("swim", "плавати");
        translator.addWord("fly", "літати");
        translator.addWord("drive", "керувати");
        translator.addWord("eat", "їсти");
        translator.addWord("drink", "пити");
        translator.addWord("sleep", "спати");
        translator.addWord("wake", "прокидатися");
        translator.addWord("sit", "сидіти");
        translator.addWord("stand", "стояти");
        translator.addWord("come", "приходити");
        translator.addWord("go", "йти");
        translator.addWord("stay", "залишатися");
        translator.addWord("leave", "залишати");
        translator.addWord("return", "повертатися");
        translator.addWord("give", "давати");
        translator.addWord("take", "брати");
        translator.addWord("buy", "купувати");
        translator.addWord("sell", "продавати");
        translator.addWord("make", "робити");
        translator.addWord("create", "створювати");
        translator.addWord("build", "будувати");
        translator.addWord("destroy", "руйнувати");
        translator.addWord("open", "відкривати");
        translator.addWord("close", "закривати");
        translator.addWord("start", "починати");
        translator.addWord("finish", "закінчувати");
        translator.addWord("continue", "продовжувати");
        translator.addWord("stop", "зупинятися");
        translator.addWord("begin", "розпочинати");
        translator.addWord("end", "кінець");
        translator.addWord("change", "змінювати");
        translator.addWord("move", "рухатися");
        translator.addWord("turn", "повертати");
        translator.addWord("push", "штовхати");
        translator.addWord("pull", "тягти");
        translator.addWord("hold", "тримати");
        translator.addWord("catch", "ловити");
        translator.addWord("throw", "кидати");
        translator.addWord("hit", "вдаряти");
        translator.addWord("kick", "бити");
        translator.addWord("cut", "різати");
        translator.addWord("break", "ламати");
        translator.addWord("fix", "ремонтувати");
        translator.addWord("clean", "чистити");
        translator.addWord("wash", "мити");
        translator.addWord("dry", "сушити");
        translator.addWord("cook", "готувати");
        translator.addWord("bake", "пекти");
        translator.addWord("boil", "варити");
        translator.addWord("fry", "смажити");
        translator.addWord("mix", "змішувати");
        translator.addWord("pour", "наливати");
        translator.addWord("fill", "наповнювати");
        translator.addWord("empty", "порожній");
        translator.addWord("full", "повний");
        translator.addWord("half", "половина");
        translator.addWord("whole", "цілий");
        translator.addWord("part", "частина");
        translator.addWord("piece", "шматок");
        translator.addWord("all", "всі");
        translator.addWord("some", "деякі");
        translator.addWord("many", "багато");
        translator.addWord("few", "мало");
        translator.addWord("more", "більше");
        translator.addWord("less", "менше");
        translator.addWord("most", "найбільше");
        translator.addWord("least", "найменше");
        translator.addWord("every", "кожен");
        translator.addWord("each", "кожний");
        translator.addWord("other", "інший");
        translator.addWord("another", "інший");
        translator.addWord("same", "такий самий");
        translator.addWord("different", "різний");
        translator.addWord("new", "новий");
        translator.addWord("old", "старий");
        translator.addWord("young", "молодий");
        translator.addWord("fresh", "свіжий");
        translator.addWord("clean", "чистий");
        translator.addWord("dirty", "брудний");
        translator.addWord("light", "світлий");
        translator.addWord("dark", "темний");
        translator.addWord("bright", "яскравий");
        translator.addWord("color", "колір");
        translator.addWord("red", "червоний");
        translator.addWord("blue", "синій");
        translator.addWord("green", "зелений");
        translator.addWord("yellow", "жовтий");
        translator.addWord("orange", "помаранчевий");
        translator.addWord("purple", "фіолетовий");
        translator.addWord("pink", "рожевий");
        translator.addWord("brown", "коричневий");
        translator.addWord("black", "чорний");
        translator.addWord("white", "білий");
        translator.addWord("gray", "сірий");

        System.out.println("Словник ініціалізовано (" + translator.getDictionarySize() + " слів)");
    }
}