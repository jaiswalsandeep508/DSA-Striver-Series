public class SortingAlgorithms {

    public static void main(String[] args) {
        
        int[] arr = new int[] {3,6,2,5,1,4};
        // 1. Selection Sort
        // selectionSort(arr);

        // 2. Bubble Sort
        // bubbleSort(arr);

        // 3. Insertion Sorting
        insertionSort(arr);
    }

    public static void insertionSort(int[] arr){

        for(int i =1; i<arr.length;i++){
            int temp = arr[i];
            int j = i-1;

            while(j>=0 && arr[j]>temp){
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = temp;
        }

        for (int i : arr) {
            System.out.print(i);
        }
    }

    public static void bubbleSort(int[] arr){

        for(int i=0;i<arr.length;i++){
            for(int j=1;j<arr.length-i;j++){
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }

        for (int i : arr) {
            System.out.print(i);
        }
    }

    public static void selectionSort(int[] arr){

        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int mini = i;
            for(int j=i+1;j<n;j++){
                
                if(arr[j]<arr[mini]) {
                    mini = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[mini];
            arr[mini] = temp;
        }

        for (int i : arr) {
            System.out.print(i +" ");
        }
        
    }
}