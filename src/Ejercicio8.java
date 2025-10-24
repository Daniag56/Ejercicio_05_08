import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Introduce un numero por teclado: ");
            int numero = sc.nextInt();
            int multiplicacion;
            for (int i = 1; i < 11; i++) {
                multiplicacion = numero * i;
                System.out.printf("%d x %d = %d \n",numero,i,multiplicacion);
            }
            sc.close();
        }
    }
}
