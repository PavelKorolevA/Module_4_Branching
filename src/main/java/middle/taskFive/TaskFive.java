package middle.taskFive;

import java.util.Scanner;

public class TaskFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите значение a: ");
        int a = sc.nextInt();
        System.out.println("Введите значение b: ");
        int b = sc.nextInt();
        System.out.println("Введите значение c: ");
        int c = sc.nextInt();

        double D = Math.pow(b, 2) - 4 * a * c;

        if (D > 0) {
            System.out.println("Дискриминант равен: " + D + " и имеет два корня уравнения.");
        } else if (D == 0) {
            System.out.println("Дискриминант равен: " + D + " и имеет один корень уравнения.");
        } else {
            System.out.println("Дискриминант равен: " + D + " и не имеет корней уравнения.");
        }
    }
}
