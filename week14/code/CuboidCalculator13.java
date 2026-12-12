import java.util.Scanner;
public class CuboidCalculator13 {
    static int calculateArea(int length, int width) {
        int area = length * width;
        return area;
    }
    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }
    static int calculateCuboidSurfaceArea(int length, int width, int height) {
        int surfaceArea = 2 * (calculateArea(length, width) + calculateArea(length, height) + calculateArea(width, height));
        return surfaceArea;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        for (int i = 1; i <= 3; i++) {
            System.out.println("=== Cuboid " + i + " ===");
            System.out.print("Enter the length: ");
            int length = input.nextInt();
            System.out.print("Enter the width: ");
            int width = input.nextInt();
            System.out.print("Enter the height: ");
            int height = input.nextInt();
            int surfaceArea = calculateCuboidSurfaceArea(length, width, height);
            int volume = calculateVolume(height, length, width);
            System.out.println("The surface area of cuboid " + i + " is " + surfaceArea);
            System.out.println("The volume of cuboid " + i + " is " + volume);
            System.out.println();
        }
        input.close();
    }
}
