import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Podaj temperature: ");
        int temp = scanner.nextInt();

        if (temp < 0) {
            System.out.println("Jest mróz.");
        }
        else if (temp < 19){
            System.out.println("Jest chłodno.");
        }
        else if (temp < 29){
            System.out.println("Jest ciepło.");
        }
        else{
            System.out.println("Jest Gorąco!");
        }


    }

}