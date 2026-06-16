import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class main {

    // 1. Четные числа из массива
    public static int[] getEvenNumbers(int[] array) {
        return Arrays.stream(array)
                .filter(n -> n % 2 == 0)
                .toArray();
    }

    // 2. Общие элементы в двух массивах
    public static int[] getCommonElements(int[] array1, int[] array2) {
        Set<Integer> set1 = Arrays.stream(array1).boxed().collect(Collectors.toSet());
        return Arrays.stream(array2)
                .filter(set1::contains)
                .distinct()
                .toArray();
    }

    // 3. Строки, начинающиеся с большой буквы
    public static List<String> getStringsStartingWithCapital(List<String> list) {
        return list.stream()
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }

    // 4. Квадраты чисел
    public static List<Integer> getSquares(List<Integer> list) {
        return list.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    // 5. Строки, содержащие заданную подстроку
    public static List<String> getStringsContainingSubstring(List<String> list, String substring) {
        return list.stream()
                .filter(s -> s.contains(substring))
                .collect(Collectors.toList());
    }

    // 6. Числа, делящиеся на заданное число
    public static List<Integer> getNumbersDivisibleBy(List<Integer> list, int divisor) {
        return list.stream()
                .filter(n -> n % divisor == 0)
                .collect(Collectors.toList());
    }

    // 7. Строки с длиной больше заданного значения
    public static List<String> getStringsLongerThan(List<String> list, int length) {
        return list.stream()
                .filter(s -> s.length() > length)
                .collect(Collectors.toList());
    }

    // 8. Числа больше заданного значения
    public static List<Integer> getNumbersGreaterThan(List<Integer> list, int value) {
        return list.stream()
                .filter(n -> n > value)
                .collect(Collectors.toList());
    }

    // 9. Строки, содержащие только буквы
    public static List<String> getStringsWithOnlyLetters(List<String> list) {
        return list.stream()
                .filter(s -> s.matches("[a-zA-Zа-яА-Я]+"))
                .collect(Collectors.toList());
    }

    // 10. Числа меньше заданного значения
    public static List<Integer> getNumbersLessThan(List<Integer> list, int value) {
        return list.stream()
                .filter(n -> n < value)
                .collect(Collectors.toList());
    }

    // === Тестирование ===
    public static void main(String[] args) {
        // Тест 1: Четные числа
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("1. Even numbers: " + Arrays.toString(getEvenNumbers(numbers)));

        // Тест 2: Общие элементы
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        System.out.println("2. Common elements: " + Arrays.toString(getCommonElements(arr1, arr2)));

        // Тест 3: Строки с большой буквы
        List<String> strings = Arrays.asList("Apple", "banana", "Cherry", "date", "Elderberry");
        System.out.println("3. Starting with capital: " + getStringsStartingWithCapital(strings));

        // Тест 4: Квадраты чисел
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("4. Squares: " + getSquares(nums));

        // Тест 5: Строки с подстрокой
        List<String> fruits = Arrays.asList("apple", "banana", "grape", "pineapple", "orange");
        System.out.println("5. Containing 'apple': " + getStringsContainingSubstring(fruits, "apple"));

        // Тест 6: Числа, делящиеся на 3
        List<Integer> numbersList = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("6. Divisible by 3: " + getNumbersDivisibleBy(numbersList, 3));

        // Тест 7: Строки длиннее 5 символов
        List<String> words = Arrays.asList("cat", "elephant", "dog", "giraffe", "bird");
        System.out.println("7. Longer than 5: " + getStringsLongerThan(words, 5));

        // Тест 8: Числа больше 5
        System.out.println("8. Greater than 5: " + getNumbersGreaterThan(numbersList, 5));

        // Тест 9: Только буквы
        List<String> mixed = Arrays.asList("Hello", "World123", "Java", "C++", "Python");
        System.out.println("9. Only letters: " + getStringsWithOnlyLetters(mixed));

        // Тест 10: Числа меньше 5
        System.out.println("10. Less than 5: " + getNumbersLessThan(numbersList, 5));
    }
}