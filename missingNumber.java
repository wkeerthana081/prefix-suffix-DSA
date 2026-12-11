public class missingNumber {
    public static void main(String[] args){
        int[] arr = {3, 4, -1, 1};
        int num = 1;

        while (true) {
            boolean found = false;

            for(int i = 0; i < arr.length; i++){
                if(arr[i] == num){
                    found = true;
                    break;
                }
            }
            if(found == false){
                System.out.println(num);
                break;
            }
            num++;
        }
    }
}
