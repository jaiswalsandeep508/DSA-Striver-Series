public class Patterns {

    public static void main(String[] args) {
        // pattern1(5);
        // pattern2(5);
        // pattern3(5);
        // pattern4(5);
        // pattern5(5);
        // pattern6(5);
        // pattern7(5);
        // pattern8(5);
        // pattern9(5);
        // pattern10(5);
        // pattern11(5);
        // pattern12(5);
        // pattern13(5);
        // pattern14(5);
        // pattern15(5);
        // pattern16(5);
        // pattern17(5);
        // pattern18(5);
        // pattern19(5);
        // pattern20(5);
        // pattern21(5);
        pattern22(5);
    }

    public static void pattern1(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }

    public static void pattern2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern3(int n) {
        for (int i = 1; i <= n; i++) {
           for(int j=1;j<=i;j++){
                System.out.print(j);
           } 
           System.out.println();
        }
    }


    public static void pattern4(int n) {
        for (int i = 1; i<= n; i++) {
            for (int j = 1; j<= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void pattern5(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=n-i+1;j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern6(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1; j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println();
        } 
    }

    public static void pattern7(int n) {
        for(int i=1;i<=n;i++) {
           for(int j=1;j<=n-i;j++){
                System.out.print(" ");
           }

           for(int k=1;k<=2*i-1;k++){
                System.out.print("*");
           }
           System.out.println();
        }
    }

    public static void pattern8(int n) {
        for(int i=1;i<=n;i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= 2 * (n - i) + 1; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void pattern9(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            for(int j =1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n-1;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            for(int j =1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern10(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        } 
        
        for(int i=1;i<=n-1;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern11(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++){
                if((i+j)%2==0){
                    System.out.print("1 ");
                } else {
                    System.out.print("0 ");  
                }
            }
            System.out.println();
        }
    }

    public static void pattern12(int n) {
        for(int i=1;i<=n;i++) {
            
            for(int j=1;j<=i;j++) {
                System.out.print(j);
            }

            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }

            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void pattern13(int n) {

        int count = 1;
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }

    public static void pattern14(int n) {
        for(int i=1;i<=n;i++) {
            char ch = 'A';
            for(int j=1;j<=i;j++) {
                System.out.print(ch + " ");
                ch++;
            }
            System.out.println();
        }
    }

    public static void pattern15(int n) {
        for(int i=1;i<=n;i++) {
            char ch = 'A';
            for(int j=1;j<=n-i+1;j++){
                System.out.print(ch + " ");
                ch++;
            }

           
            System.out.println();
        }
    }

    public static void pattern16(int n) {

        char ch = 'A';
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=i;j++){
                System.out.print(ch +" ");
            }
            ch++;
            System.out.println();
        }
    }

    public static void pattern17(int n) {
        for(int i=1;i<=n;i++) {
            char ch = 'A';
            for(int j=1;j<=n-i;j++){
                System.out.print("  ");
            }
            for(int j=1;j<=2*i-1;j++){
                System.out.print(ch+ " ");
                if(j<i){
                    ch++;
                } else {
                    ch--;
                }
            }
            System.out.println();
        }
    }

    public static void pattern18(int n) {
        for(int i=1;i<=n;i++) {
            char ch = (char)('A'+n-i);
            for(int j=1;j<=i;j++){
                System.out.print(ch+" ");
                ch++;
            }
            System.out.println();
        }
    }

    public static void pattern19(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }

            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }

            System.out.println();
        }

        for(int i=n;i>=1;i--) {
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            for(int j=1;j<=i-1;j++){
                System.out.print("  ");
            }

            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void pattern20(int n) {
       for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        for (int i = n-1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }

    public static void pattern21(int n) {
        for(int i=1;i<=n;i++) {
            for(int j=1;j<=n;j++){
                if(j==1 || j==n || i==1 || i==n){
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void pattern22(int n) {
    for(int i = 0; i < 2*n-1; i++) {
      for(int j = 0; j < 2*n-1; j++) {
        int top = i;
        int left = j;
        int right = (2*n-2) - j;
        int bottom = (2*n-2) - i;
        System.out.print(n - Math.min(Math.min(top, left),Math.min(bottom, right)) + " ");
      }
      System.out.println();
    }
  }
}