import java.util.Scanner;
public class CinemaWithScanner13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row, col, menu;
        String name, choice;
        String[][] audience = new String[4][2];
        while (true) {
            System.out.println("\n=== CINEMA MENU ===");
            System.out.println("1. Enter audience data");
            System.out.println("2. Show the audience list");
            System.out.println("3. Exit");
            System.out.print("Choose menu (1-3): ");
            menu = sc.nextInt();
            sc.nextLine();
            switch (menu) {
                case 1:
                while (true) {
                    System.out.print("Enter name: ");
                    name = sc.nextLine();
                    while (true) {
                        System.out.print("Enter row: ");
                        row = sc.nextInt();
                        System.out.print("Enter column: ");
                        col = sc.nextInt();
                        sc.nextLine();
                        if (row < 1 || row > audience.length || col < 1 || col > audience[row - 1].length) {
                            System.out.println("Row or column number is not available! Please enter again.");
                        } else if (audience[row - 1][col - 1] != null) {
                            System.out.println("Warning: Seat is already taken by another audience member! Please enter row and column again.");
                        } else {
                            break;
                        }
                    }
                    audience[row - 1][col - 1] = name;
                    System.out.print("Add another audience member? (y/n): ");
                    choice = sc.nextLine();
                    if (choice.equalsIgnoreCase("n")) {
                        break;
                    }
                }
                break;
                case 2:
                System.out.println("\nAudience List:");
                for (int i = 0; i < audience.length; i++) {
                    System.out.print("Row " + (i + 1) + ": ");
                    for (int j = 0; j < audience[i].length; j++) {
                        String seat = (audience[i][j] == null) ? "***" : audience[i][j];
                        System.out.print(seat + (j < audience[i].length - 1 ? "\t" : ""));
                    }
                    System.out.println();
                }
                break;
                case 3:
                System.out.println("Exiting program...");
                return;
                default:
                System.out.println("Invalid menu option!");
            }
        }
    }
}
