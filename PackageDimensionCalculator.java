import java.util.Scanner;

public class PackageDimensionCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter item length (cm): ");
        double itemLength = sc.nextDouble();

        System.out.print("Enter item width (cm): ");
        double itemWidth = sc.nextDouble();

        System.out.print("Enter item height (cm): ");
        double itemHeight = sc.nextDouble();

        System.out.print("Enter quantity of items: ");
        int quantity = sc.nextInt();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        // Simple stacking logic (square arrangement)
        int cols = (int)Math.ceil(Math.sqrt(quantity));   // number of items per row
        int rows = (int)Math.ceil((double)quantity / cols);

        double packageLength = cols * itemLength;
        double packageWidth  = rows * itemWidth;
        double packageHeight = itemHeight; // all in one layer for simplicity

        System.out.printf("\nPackage dimensions: %.2f cm × %.2f cm × %.2f cm\n",
                packageLength, packageWidth, packageHeight);
    }
}
