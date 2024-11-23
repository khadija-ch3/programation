import java.util.Scanner; //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        int n = scanner.nextInt();
        int[] matrice= new int[n];
        // rellenar el array
        for (int i=1 ;i< n;i++) {
            matrice[i] = scanner.nextInt();
        }
        boolean habiaTotal = true;
        for (int i=1 ;i< n;i++) {
            boolean noHabia = true;
            if (matrice[i] == 5){
                noHabia = false;

            }
            if (noHabia){
                System.out.println(habiaTotal = false);
                break;
            }
        }

    }
}