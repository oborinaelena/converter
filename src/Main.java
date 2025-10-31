import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Выберите что переводить: 1 - масса, 2 - расстояние");
        int type = scanner.nextInt();

        if (type == 1) {
            System.out.println("Выберите единицу измерения: 1 - килограмм, 2 - фунт, 3 - унция, 4 - грамм");
            int unit = scanner.nextInt();

            System.out.println("Введите число:");
            double value = scanner.nextDouble();

            convertMass(unit, value);

        } else if (type == 2) {
            System.out.println("Выберите единицу измерения: 1 - метр, 2 - миля, 3 - ярд, 4 - фут");
            int unit = scanner.nextInt();

            System.out.println("Введите число:");
            double value = scanner.nextDouble();

            convertDistance(unit, value);

        } else {
            System.out.println("Ошибка: нужно выбрать 1 или 2.");
        }

        scanner.close();
    }

    private static void convertMass(int unit, double value) {
        double kilograms = switch (unit) {
            case 1 -> value;
            case 2 -> value * 0.453592;
            case 3 -> value * 0.0283495;
            case 4 -> value / 1000;
            default -> -1;
        };

        if (kilograms < 0) {
            System.out.println("Ошибка: неизвестная единица массы.");
            return;
        }

        System.out.println("\nРезультат:");

        // Выводим введённую единицу как есть
        switch (unit) {
            case 1 -> System.out.printf("Килограммы: %.3f%n", value);
            case 2 -> System.out.printf("Фунты: %.3f%n", value);
            case 3 -> System.out.printf("Унции: %.3f%n", value);
            case 4 -> System.out.printf("Граммы: %.3f%n", value);
        }

        // Выводим остальные пересчитанные
        if (unit != 1)
            System.out.printf("Килограммы: %.3f%n", kilograms);
        if (unit != 2)
            System.out.printf("Фунты: %.3f%n", kilograms / 0.453592);
        if (unit != 3)
            System.out.printf("Унции: %.3f%n", kilograms / 0.0283495);
        if (unit != 4)
            System.out.printf("Граммы: %.3f%n", kilograms * 1000);
    }

    private static void convertDistance(int unit, double value) {
        double meters = switch (unit) {
            case 1 -> value;
            case 2 -> value * 1609.34;
            case 3 -> value * 0.9144;
            case 4 -> value * 0.3048;
            default -> -1;
        };

        if (meters < 0) {
            System.out.println("Ошибка: неизвестная единица расстояния.");
            return;
        }

        System.out.println("\nРезультат:");

        // Выводим введённую единицу как есть
        switch (unit) {
            case 1 -> System.out.printf("Метры: %.3f%n", value);
            case 2 -> System.out.printf("Мили: %.3f%n", value);
            case 3 -> System.out.printf("Ярды: %.3f%n", value);
            case 4 -> System.out.printf("Футы: %.3f%n", value);
        }

        // Выводим остальные пересчитанные
        if (unit != 1)
            System.out.printf("Метры: %.3f%n", meters);
        if (unit != 2)
            System.out.printf("Мили: %.3f%n", meters / 1609.34);
        if (unit != 3)
            System.out.printf("Ярды: %.3f%n", meters / 0.9144);
        if (unit != 4)
            System.out.printf("Футы: %.3f%n", meters / 0.3048);
    }
}