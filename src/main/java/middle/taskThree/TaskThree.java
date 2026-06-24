package middle.taskThree;

import java.util.Scanner;

public class TaskThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите длину первой стороны: ");
        int a = sc.nextInt();
        System.out.println("Введите длину второй стороны: ");
        int b = sc.nextInt();
        System.out.println("Введите длину третьей стороны: ");
        int c = sc.nextInt();

        if (a + b > c) {
            if (b + c > a) {
                System.out.println("YES");
            }  else if (a + c > b) {
                System.out.println("YES");
            }
        } else {
            System.out.println("NO");
        }
    }
}
