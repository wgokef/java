import java.util.Scanner;

public class index {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.print("Введите a: ");
        double a = scanner.nextDouble();
        
        System.out.print("Введите b: ");
        double b = scanner.nextDouble();
        
        System.out.print("Введите c: ");
        double c = scanner.nextDouble();

        double m_a = mediana(a, b, c);
        double m_b = mediana(b, a, c);
        double m_c = mediana(c, a, b); 

        System.out.println("m_a: " + m_a);
        System.out.println("m_b: " + m_b);
        System.out.println("m_c: " + m_c);
        
        scanner.close();
    }
    public static double mediana(double A, double B, double C) {
        return 0.5 * Math.sqrt(2 * Math.pow(B, 2) + 2 * Math.pow(C, 2) - Math.pow(A, 2));
    }
}
