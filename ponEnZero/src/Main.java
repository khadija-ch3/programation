import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //crear un matrice y pon 0 a la primera linea y columna y a las dos diagonales
        int n = scanner.nextInt();
        int[][] carre = new int[n][n];

        for (int i=0; i< carre.length;i++){
            for (int j= 0;j< carre[i].length;j++){
                carre[i][j] = scanner.nextInt();
            }
        }
        for (int i=0; i< carre.length;i++) {
            for (int j = 0; j < carre[i].length; j++) {
                if (j == 0 || i == 0 || i == j || j == carre.length-1-i) {
                    carre[i][j] = 0;
                }
            }
        }
        for (int i=0; i< carre.length;i++) {
            for (int j = 0; j < carre[i].length; j++) {
                System.out.print(carre[i][j] + " " );
            }
            System.out.println();
        }
    }
}