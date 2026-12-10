import java.util.Scanner;

public class EqualZeroOne {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter 0s and 1s:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int maxLength = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;

            for (int j = i; j < n; j++) {

                if (arr[j] == 0) {
                    sum += -1;
                } else {
                    sum += 1;
                }

                if (sum == 0) {
                    int length = j - i + 1;

                    if (length > maxLength) {
                        maxLength = length;
                    }
                }
            }
        }

        System.out.println("Longest Subarray Length: " + maxLength);
    }
}