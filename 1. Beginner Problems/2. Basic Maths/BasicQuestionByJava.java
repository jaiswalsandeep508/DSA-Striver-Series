public class BasicQuestionByJava {
    public static void main(String[] args) {
        noOfDigits(0);
    }

    public static void noOfDigits(int n) {
        int count = 0;
        n = Math.abs(n);
        if(n == 0) {
            count = 1;
        }
        while(n >0) {
            count++;
            n = n/10;
        }
        System.out.println(count);
    }
}
