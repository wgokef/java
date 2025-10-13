import java.util.Scanner;

public class index {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.print("Введите x: ");
        double x = scanner.nextDouble();

        System.out.print("Введите y: ");
        double y = scanner.nextDouble();

        double f = 0.5 + (1.0/2.0) * Math.cos(1 - Math.sin(x * Math.pow(y, 2)) / 1 + Math.pow(Math.sin(x * y), 2));

        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("Результат f = " + f);
        
        scanner.close();
    }
}
