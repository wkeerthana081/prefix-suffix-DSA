import java.util.Scanner;
public class suffixSumIdx {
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

        for (int i = k; i < n; i++) {
            sum = sum + arr[i];
        }

        System.out.println("Suffix Sum from index " + k + " is: " + sum);

        sc.close();
    }
}
