package middle.taskFour;

import java.util.Scanner;

public class TaskFour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите список имеющихся продуктов: ");
        String products = sc.nextLine();

        boolean hasMilk = products.contains("Молоко");
        boolean hasEggs = products.contains("Яйца");
        boolean hasCoffee = products.contains("Кофе");

        System.out.println("Из имеющихся продуктов можно приготовить: ");

        if (hasMilk && hasEggs) {
            System.out.println("Омлет");
        }
        if (hasEggs) {
            System.out.println("Яичница");
        }
        if (hasCoffee && hasMilk) {
            System.out.println("Кофе с молоком");
        }
        if (hasCoffee) {
            System.out.println("Кофе");
        }
    }
}
