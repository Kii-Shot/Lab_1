import java.util.*;

public class FrequencySort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод количества чисел
        System.out.print("Введите количество чисел (n): ");
        int n;
        try {
            n = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите целое число.");
            return;
        }

        if (n <= 0) {
            System.out.println("Количество чисел должно быть положительным.");
            return;
        }

        // Чтение n чисел
        List<Integer> numbers = new ArrayList<>();
        System.out.println("Введите " + n + " целых чисел:");
        for (int i = 0; i < n; i++) {
            while (true) {
                try {
                    System.out.print((i + 1) + ": ");
                    int num = Integer.parseInt(scanner.nextLine());
                    numbers.add(num);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Неверный формат. Введите целое число.");
                }
            }
        }

        // Подсчёт частоты встречаемости
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for (int num : numbers) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        // Сортировка по частоте (по убыванию), при равной частоте — можно сортировать по числу (опционально)
        List<Map.Entry<Integer, Integer>> sortedEntries = new ArrayList<>(frequencyMap.entrySet());
        sortedEntries.sort((a, b) -> {
            int freqCompare = Integer.compare(b.getValue(), a.getValue()); // по частоте: убывание
            if (freqCompare != 0) return freqCompare;
            return Integer.compare(a.getKey(), b.getKey()); // если частоты равны — по возрастанию числа
        });

        // Вывод результата: только числа, отсортированные по частоте
        System.out.println("\nЧисла в порядке убывания частоты встречаемости:");
        for (Map.Entry<Integer, Integer> entry : sortedEntries) {
            int number = entry.getKey();
            int frequency = entry.getValue();
            System.out.println(number + " (встречается " + frequency + " раз(а))");
        }

        scanner.close();
    }
}