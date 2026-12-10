public class task1 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int len = arr.length;
        int[] prefixSum = new int[len];
        prefixSum[0] = arr[0];
        for(int i = 1; i < len; i++){
            prefixSum[i] = prefixSum[i - 1] + arr[i];
        }
        for(int i = 0; i < len; i++){
            System.out.println(prefixSum[i] + " ");
        }
    }
}
