import java.util.Scanner;

public class FunctionsSintax {
    public static void main(String[] Args){
        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Input 3 numbers to detect the higher: ");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();

        int higher = max(a, b, c);

        showResult(higher);

        sc.close();
    }

    public static int max(int x, int y, int z){
        int aux;
        if(x > y && x > z){
            aux = x;
        }
        else if (y > z){
            aux = y;
        }
        else{
            aux = z;
        }

        return aux;
    }

    public static void showResult(int value){
        System.out.println("Higher: " + value);
    }
}
