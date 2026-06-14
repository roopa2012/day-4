public class CountEven {
    public static void main(String[] args) {
        int[] arr = {44,30,20,41,33};

        int count = 0;

        for(int i = 0; i < arr.length; i++) {
            if(arr[i] % 2 == 0) {
                count++;
            }
        }

        System.out.println("Even numbers: " + count);
    }
}
