package easy.taskOne;

import java.util.Scanner;

public class TaskOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите значение x: ");
        int x = sc.nextInt();
        int y;
        if (x > 0) {
            y = 2 * x;
        } else {
            y = -2 * x;
        }
        System.out.println(y);
    }
}
