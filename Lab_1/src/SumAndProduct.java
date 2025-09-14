import java.util.*;

public class SumAndProduct {
    public static void main(String[] args) {
        // Проверяем, переданы ли аргументы
        Scanner scanner = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        System.out.println("Введите ТОЛЬКО целые числа. Введите любой нечисловой символ, чтобы завершить:");

        while (true) {
            System.out.print("Введите число: ");
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                numbers.add(number);
            } else {
                System.out.println("Ввод завершён: '" + scanner.next() + "' — не целое число.");
                break;
            }
        }
// Проверяем, были ли введены числа
        if (numbers.isEmpty()) {
            System.out.println("Числа не были введены.");
            scanner.close();
            return;
        }

        // Подсчёт суммы и произведения
        long sum = 0;
        long product = 1;

        System.out.print("Обработанные числа: ");
        for (int number : numbers) {
            System.out.print(number + " ");
            sum += number;
            product *= number;
        }
        System.out.println();

        // Вывод результата
        System.out.println("Сумма: " + sum);
        System.out.println("Произведение: " + product);

        scanner.close();
    }
}