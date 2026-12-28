import java.util.*;

public class BasicHashingQuestionByJava {
    
    public static void main(String[] args) {
        int[] arr = {2,4,6,2,4,2,6,6,6,4,4};
        heighestOccurrenceElement(arr);
    }

    public static void heighestOccurrenceElement(int[] arr) {
        int heigestOccurence = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            heigestOccurence = Math.max(heigestOccurence, map.get(num));
        }
        int smallestElement = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == heigestOccurence) {
                smallestElement = Math.min(smallestElement, entry.getKey());
            }
        }
        System.out.println("Element with highest occurrence: " + smallestElement);
    }
}
