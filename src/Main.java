import java.util.StringJoiner;

public class Main {
    public static void main(String[] args) {
        // Задание 1
        String text = "  ABCabc  ";

        // 1. replace() — заменяет часть строки на другую
        System.out.println("Замена 'ABC' на 'abc': " + text.replace("ABC", "abc"));

        // 2. trim() — удаляет пробелы в начале и конце строки
        System.out.println("После trim(): '" + text.trim() + "'");

        // 3. toLowerCase() — переводит все символы в нижний регистр
        System.out.println("В нижнем регистре: " + text.toLowerCase());

        // 4. toUpperCase() — переводит все символы в верхний регистр
        System.out.println("В верхнем регистре: " + text.toUpperCase());

        // 5. equals() — сравнивает строки с учётом регистра
        System.out.println("Равно 'ABCabc'? " + text.trim().equals("abcabc"));

        // 6. equalsIgnoreCase() — сравнивает строки без учёта регистра
        System.out.println("Равно без учёта регистра? " + text.trim().equalsIgnoreCase("ABCabc"));

        // 7. length() — возвращает длину строки
        System.out.println("Длина строки: " + text.length());

        // 8. substring() — извлекает подстроку с указанными границами
        System.out.println("Подстрока (2, 5): " + text.substring(2, 5));

        // 9. contains() — проверяет, содержит ли строка указанную подстроку
        System.out.println("Содержит 'abc'? " + text.contains("abc"));

        // 10. charAt() — возвращает символ по индексу
        System.out.println("Символ под индексом 2: " + text.charAt(2));

        // Задание 2
        // Объединение строк через запятую
        StringJoiner joiner = new StringJoiner(", ");
        joiner.add("A");
        joiner.add("B");
        joiner.add("C");
        System.out.println(joiner);

        // С префиксом и суффиксом
        StringJoiner languages = new StringJoiner(", ", "[", "]");
        languages.add("D");
        languages.add("E");
        languages.add("F");
        System.out.println(languages);

        // Объединение двух StringJoiner
        joiner.merge(languages);
        System.out.println(joiner);

        // Задание 3
        // Тройные кавычки ограничивают текстовые блоки. 
        // Так можно хранить многострочный текст без экранирования, с сохранением форматирования
        String json = """
                {
                    "name": "Gleb",
                    "age": 20,
                }
                """;

        System.out.println(json);
    }
}
