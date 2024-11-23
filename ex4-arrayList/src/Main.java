import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //4. Crea un programa que pida veinte números enteros por teclado, los almacene en un array y luego
        // muestre por separado la suma de todos los valores positivos y negativos.
        int[] numeros = new int[20];
        int sumaP = 0;
        int sumaN = 0;
        for (int i = 0; i < 20; i++) {
            numeros[i] = scanner.nextInt();
            if (numeros[i] % 2 == 0) {
                sumaP += numeros[i];
            }
            if (numeros[i] % 2 != 0) {
                sumaN += numeros[i];
            }
        }
        if (sumaP != 0) {
            System.out.println("la suma de los numeros positivos es: " + sumaP);
        } else {
            System.out.println("la suma de los numeros positivos es : " + 0);
        }
            if (sumaN != 0) {
                System.out.println("la suma de los numeros negativo es: " + sumaN);
            } else {
                System.out.println("la suma de los numeros negativo es : " + 0);
            }

        }
    }