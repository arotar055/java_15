import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Введення меж діапазону
        System.out.print("Введіть першу межу: ");
        int start = scanner.nextInt();

        System.out.print("Введіть другу межу: ");
        int end = scanner.nextInt();

        System.out.print("Введіть крок: ");
        int step = scanner.nextInt();

        // Якщо крок = 0, змінюємо на 1
        if (step == 0) {
            step = 1;
        }

        // Якщо межі рівні
        if (start == end) {
            System.out.println(start);
        }
        // Якщо перша межа менша — рухаємося вгору
        else if (start < end) {
            for (int i = start; i <= end; i += step) {
                System.out.print(i + " ");
            }
        }
        // Якщо перша межа більша — рухаємося вниз
        else {
            for (int i = start; i >= end; i -= step) {
                System.out.print(i + " ");
            }
        }

        scanner.close();
    }
}
