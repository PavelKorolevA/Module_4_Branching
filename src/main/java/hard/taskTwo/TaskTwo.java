package hard.taskTwo;

import java.util.Scanner;

public class TaskTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String rules = """ 
                      ВНИМАНИЕ!
        Значения ввода должны быть следующими:
        - по вертикали от "a" до "h"
        - по горизонтали от 1 до 8""";
        System.out.println(rules);
        System.out.println("Введите значение через пробел по вертикали и горизонтали для пешки: ");
        char pawnX = sc.next().charAt(0);
        int pawnY = sc.nextInt();
        System.out.println("Введите значение через пробел по вертикали и горизонтали для слона: ");
        char elephantX = sc.next().charAt(0);
        int elephantY = sc.nextInt();

        if ( Math.abs(elephantX - pawnX) == Math.abs(elephantY - pawnY) ) {
            System.out.println("Слон бьет пешку");
        } else {
            System.out.println("Слон не бьет пешку");
        }
    }
}
