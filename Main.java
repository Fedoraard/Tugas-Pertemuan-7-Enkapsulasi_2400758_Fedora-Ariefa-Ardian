import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        LinearEquation le = new LinearEquation();

        System.out.print("Masukkan a: ");
        le.setA(input.nextDouble());
        System.out.print("Masukkan b: ");
        le.setB(input.nextDouble());
        System.out.print("Masukkan c: ");
        le.setC(input.nextDouble());
        System.out.print("Masukkan d: ");
        le.setD(input.nextDouble());
        System.out.print("Masukkan e: ");
        le.setE(input.nextDouble());
        System.out.print("Masukkan f: ");
        le.setF(input.nextDouble());
        
        if (le.isSolvable()) {
            System.out.println("Nilai x = " + le.getX());
            System.out.println("Nilai y = " + le.getY());
        } else {
            System.out.println("Persamaan tidak memiliki solusi");
        }

        input.close();
    }
}