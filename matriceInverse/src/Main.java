import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
         int[][] matriz = new int[n][m];
        int[][] zirtam = new int[m][n];

         for (int i =0;i<matriz.length;i++){
             for (int j =0;j<matriz[i].length;j++){
                 matriz[i][j] = scanner.nextInt();
                 zirtam[j][i] = matriz[i][j];
             }

        }
        System.out.println("le matrice inverse sera: ");

        for (int i =0;i<zirtam.length;i++) {
            for (int j = 0; j < zirtam[i].length; j++) {
                System.out.print(zirtam[i][j] + " " );
            }
            System.out.println();
      }

   }
}