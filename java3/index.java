import java.util.Scanner;

public class index {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        double start = -3.0;  
        double end = 3.0;   
        double step = 0.25;

        System.out.println("Таблица:");
        for (double x = start; x <= end; x += step) {
            System.out.println("f(" + x + ") = " + f(x));;
        }
    scanner.close();
    }

    public static double f(double x) {
        if (x > 2) {
            return Math.exp(x);
        }
        if (-2 <= x && x <= 2) {
            return x + 4;
        }
        if (x < -2) {
            return 0;
        }
        return 0; 
    }
}