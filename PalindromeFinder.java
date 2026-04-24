import java.util.Scanner;

/**
 * Клас для виконання лабораторної роботи №3.
 * Варіант: 13 (C3=1, C17=13).
 * Завдання: Знайти в тексті підрядок максимальної довжини, що є паліндромом.
 */
public class Main {

    public static void main(String[] args) {
        try {
            // Використовуємо String згідно з варіантом C3=1
            String text = "Привіт! Радар зафіксував, що Аза і Пилип знайшли мадам.";
            
            if (text == null || text.isEmpty()) {
                throw new IllegalArgumentException("Текст не може бути порожнім.");
            }

            String longestPalindrome = findLongestPalindrome(text);

            System.out.println("Вхідний текст: " + text);
            if (!longestPalindrome.isEmpty() && longestPalindrome.length() > 1) {
                System.out.println("Найдовший паліндром: " + longestPalindrome);
                System.out.println("Довжина: " + longestPalindrome.length());
            } else {
                System.out.println("Паліндромів довжиною більше одного символу не знайдено.");
            }

        } catch (Exception e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }

    /**
     * Метод для пошуку найдовшого паліндрому.
     */
    public static String findLongestPalindrome(String s) {
        if (s == null || s.length() < 2) return s;

        String longest = "";
        for (int i = 0; i < s.length(); i++) {
            // Перевірка паліндромів непарної довжини
            String p1 = expandAroundCenter(s, i, i);
            if (p1.length() > longest.length()) longest = p1;

            // Перевірка паліндромів парної довжини
            String p2 = expandAroundCenter(s, i, i + 1);
            if (p2.length() > longest.length()) longest = p2;
        }
        return longest;
    }

    private static String expandAroundCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && 
               Character.toLowerCase(s.charAt(left)) == Character.toLowerCase(s.charAt(right))) {
            left--;
            right++;
        }
        return s.substring(left + 1, right);
    }
}
