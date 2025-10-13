import java.util.Scanner;

public class index {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.print("Введите x: ");
        double x = scanner.nextDouble();

        System.out.print("Введите a: ");
        double a = scanner.nextDouble();

        System.out.print("Введите b: ");
        double b = scanner.nextDouble();

        double f;

        if (x > 0 && x <= 1) {
            
            f = Math.min((x - a) / x, Math.min(Math.sqrt(a) + x, Math.sin(x)));
            
        } else if (x > 1) {
            
            f = Math.max( Math.sqrt(x), a * x);
            
        } else {
            f = (a * x) + b;
        }

        System.out.println("x = " + x);
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("Результат f = " + f);
        
        scanner.close();
    }
}
