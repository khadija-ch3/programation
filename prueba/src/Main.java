import java.util.Scanner; //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
//        int a = scanner.nextInt();
//        int b = scanner.nextInt();
//        int c = scanner.nextInt();
        for (int i =1; i<=3;i++){
            System.out.println(i + ".titulo");
            for (int j =1 ;j<=3 ;j++){
                System.out.println( " " + i + "." + j + " subtitulo");
                for (int k = 1; k<= 3; k++){
                    System.out.println(" "+" "+ i+"."+j +"."+ k +" " +  "parràfo");
                }
            }
        }
    }
}