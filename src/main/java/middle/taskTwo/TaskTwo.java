package middle.taskTwo;

import java.util.Scanner;

public class TaskTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите большее число: ");
        int big = sc.nextInt();
        System.out.println("Введите меньшее число: ");
        int small = sc.nextInt();
        int remainder = big % small;


        if (big % small == 0) {
            System.out.println("Первое число кратно второму, УСПЕХ!");
        } else {
            System.out.println("ПАРА ПА ПАМ! УВЫ! Первое число оказалось не кратным и его остаток составил: "  + remainder);
        }
    }
}
