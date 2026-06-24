package middle.taskOne;

import java.util.Scanner;

public class TaskOne {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите первое значение: ");
        int numberOne = sc.nextInt();
        System.out.println("Введите второе значение: ");
        int numberTwo = sc.nextInt();
        System.out.println("Введите третье значение: ");
        int numberThree = sc.nextInt();
        int max;
        int min;
        int mid;

        if (numberOne > numberTwo && numberOne > numberThree) {
            if (numberTwo > numberThree) {
                min = numberThree;
                mid = numberTwo;
            } else  {
                min = numberTwo;
                mid = numberThree;
            }
            max = numberOne;
            System.out.println("Максимальное значение max: " + max);
            System.out.println("Минимальное значение min: " + min);
            System.out.println("Среднее значение mid: " + mid);
        } else if (numberTwo > numberOne && numberTwo > numberThree) {
            if (numberOne > numberThree) {
                min = numberThree;
                mid = numberOne;
            }  else  {
                min = numberOne;
                mid = numberThree;
            }
            max = numberTwo;
            System.out.println("Максимальное значение max: " + max);
            System.out.println("Минимальное значение min: " + min);
            System.out.println("Среднее значение mid: " + mid);
        } else if (numberThree > numberOne && numberThree > numberTwo) {
            if (numberOne > numberTwo) {
                min = numberTwo;
                mid = numberOne;
            }  else  {
                min = numberOne;
                mid = numberTwo;
            }
            max = numberThree;
            System.out.println("Максимальное значение max: " + max);
            System.out.println("Минимальное значение min: " + min);
            System.out.println("Среднее значение mid: " + mid);
        }
    }
}
