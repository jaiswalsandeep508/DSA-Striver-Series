public class BasicArrayQuestionByJava {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        sumOfArray(arr);
    }

    public static void sumOfArray(int[] arr) {
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }
}
