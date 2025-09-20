package utility;

import java.util.Scanner;

public class ClearScreen {

    public static void clearScreen() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\nMoving to next page.\n");
        System.out.print("press enter to continue...");
        sc.nextLine();
        for (int i = 0; i < 8; i++) {
            System.out.println();
        }
    }
}
