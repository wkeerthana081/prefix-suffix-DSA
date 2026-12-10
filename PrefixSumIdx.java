import java.util.Scanner;

public class PrefixSumIdx {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter index K:");
        int k = sc.nextInt();
        
        int sum = 0;
        for (int i = 0; i <= k; i++) {
            sum = sum + arr[i];
        }
        System.out.println("Prefix Sum from index 0 to " + k + " is: " + sum);
        sc.close();
    }
}