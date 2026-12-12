import java.util.Scanner;
public class CylinderCone13 {
    static double circleArea(double r) {
        return Math.PI * r * r;
    }
    static double cylinderVolume(double r, double h) {
        return circleArea(r) * h;
    }
    static double cylinderSurfaceArea(double r, double h) {
        return (2 * circleArea(r)) + (2 * Math.PI * r * h);
    }
    static double coneVolume(double r, double h) {
        return cylinderVolume(r, h) / 3.0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n===== CYLINDER & CONE CALCULATOR =====");
            System.out.println("1. Circle Area");
            System.out.println("2. Cylinder Volume");
            System.out.println("3. Cylinder Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Choose an option (0-4): ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.printf("Circle Area = %.2f%n", circleArea(r));
            } else if (choice == 2) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cylinder Volume = %.2f%n", cylinderVolume(r, h));
            } else if (choice == 3) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cylinder Surface Area = %.2f%n", cylinderSurfaceArea(r, h));
            } else if (choice == 4) {
                System.out.print("Enter radius (r): ");
                double r = sc.nextDouble();
                System.out.print("Enter height (h): ");
                double h = sc.nextDouble();
                System.out.printf("Cone Volume = %.2f%n", coneVolume(r, h));
            } else if (choice == 0) {
                System.out.println("Program terminated.");
            } else {
                System.out.println("Invalid choice. Please enter 0-4.");
            }
        } while (choice != 0);
        sc.close();
    }
}
