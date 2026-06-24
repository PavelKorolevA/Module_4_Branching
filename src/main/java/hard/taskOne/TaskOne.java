package hard.taskOne;

import java.util.Scanner;

public class TaskOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите цифру в зависимости от нужного расчета площади: 1 - прямоугольник," +
                "2 - треугольник, 3 - круг");
        int input = sc.nextInt();
        switch (input) {
            case 1:
                System.out.println("Введите величину стороны a: ");
                int a = sc.nextInt();
                System.out.println("Введите величину стороны b: ");
                int b = sc.nextInt();
                int rectangle = a * b;
                System.out.println("Площадь прямоугольника = " + rectangle);
                break;
            case 2:
                System.out.println("Введите величину стороны x: ");
                int x = sc.nextInt();
                System.out.println("Ведите величину высоты h: ");
                int h = sc.nextInt();
                int triangle = (x / 2) * h;
                System.out.println("Площадь треугольника = " + triangle);
                break;
            case 3:
                System.out.println("Введите величину радиуса r: ");
                int r = sc.nextInt();
                double circle = Math.PI * Math.pow(r, 2);
                System.out.printf("Площадь круга = " + "%.2f",circle);
                break;
            default:
                System.out.println("Вы ввели неверное значение");
        }
    }
}
