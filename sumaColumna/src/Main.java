import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int[][] myList = new int[n][m];
        for (int i = 0; i < myList.length; i++) {
            for (int j = 0; j < myList[i].length; j++) {
                myList[i][j] = scanner.nextInt();
            }
        }

       int[] suma = new int[m];
     for (int j=0;j<m;j++){
        for (int i=0;i< myList.length;i++){
                suma[j] += myList[i][j];
            }
          System.out.print(suma[j] + " " );
        }

    }
}