public class prfixSum{
    public static void main(String[] args){
        int[] arr = {2, 4, 6, 8, 10};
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