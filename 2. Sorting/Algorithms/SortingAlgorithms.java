public class SortingAlgorithms {

    public static void main(String[] args) {
        
        int[] arr = new int[] {1,3,4,7,5};
        // 1. Selection Sort
        // selectionSort(arr);

        // 2. Bubble Sort
        // bubbleSort(arr);

        // 3. Insertion Sorting
        // insertionSort(arr);

        // 4. Merge Sorting
        // mergeSort(arr, 0, arr.length - 1);

        // 5. Quick Sorting
        // quickSort(arr,0,arr.length-1);

        // 6. Recursive Bubble Sort
        recusiveBubbleSort(arr,arr.length);

        System.out.println(java.util.Arrays.toString(arr));
    }

    public static void recusiveBubbleSort(int[] arr, int n) {

        // Base condition
        if (n == 1) {
            return;
        }

        // One complete pass
        for (int i = 0; i < n - 1; i++) {

            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        // Recursive call for remaining unsorted portion
        recusiveBubbleSort(arr, n - 1);
    }

    public static void quickSort(int[] arr, int low, int high){

        if(low<high) {
            int partionIndex = partition(arr,low,high);

            quickSort(arr, low, partionIndex-1);
            quickSort(arr, partionIndex+1, high);
        } 

    }

    public static int partition(int[] arr, int low, int high){

        int pivot = arr[low];
        int i = low+1;
        int j = high;

        while(i<j){
            while(i<=high && arr[i] <= pivot) {
                i++;
            }
            while(j>low && arr[j] > pivot) {
                j--;
            }

            if(i<j){
                swap(arr,i,j);
            }
        }

        swap(arr,low,j);

        return j;
    }

    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static  void mergeSort(int[] arr, int low, int high){

        if(low>=high) return;
        int mid = low + (high-low)/2;

        mergeSort(arr, low, mid);
        mergeSort(arr, mid+1, high);
        merge(arr, low, mid, high);
    }


    public static void merge(int[] arr, int low,int mid, int high){
        
        int[] temp = new int[arr.length];

        int left = low;
        int right = mid+1;
        int index = 0;

        while(left<=mid && right<=high){
            if(arr[left]<arr[right]){
                temp[index++] = arr[left];
                left++;
            } else {
                temp[index++] = arr[right];
                right++;
            }
        }

        while(left<=mid){
            temp[index++] = arr[left];
            left++;
        }

        while(right<=high){
            temp[index++] = arr[right];
            right++;
        }

        for(int i=0; i<index;i++){
            arr[low+i] = temp[i];
        }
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