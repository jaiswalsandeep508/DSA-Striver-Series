import java.util.*;

public class BasicHashingQuestionByJava {
    
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 3, 3};
        // heighestOccurrenceElement(arr);
        // secondHighestOccurrenceElement(arr);
        sumOfHeightestAndLowestOccurrenceElement(arr);
    }

    public static void sumOfHeightestAndLowestOccurrenceElement(int[] arr) {
        int highestOccurence = 0;
        int lowestOccurence = Integer.MAX_VALUE;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            highestOccurence = Math.max(highestOccurence, map.get(num));
        }
        for (int num : arr) {
            if (map.get(num) < lowestOccurence) {
                lowestOccurence = map.get(num);
            }
        }
        int smallestElementWithHighestOccurrence = Integer.MAX_VALUE;
        int smallestElementWithLowestOccurrence = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == highestOccurence) {
                smallestElementWithHighestOccurrence = Math.min(smallestElementWithHighestOccurrence, entry.getKey());
            } else if (entry.getValue() == lowestOccurence) {
                smallestElementWithLowestOccurrence = Math.min(smallestElementWithLowestOccurrence, entry.getKey());
            }
        }
        int sum = smallestElementWithHighestOccurrence + smallestElementWithLowestOccurrence;
        System.out.println("Sum of elements with highest and lowest occurrence: " + sum);
    }


    public static void secondHighestOccurrenceElement(int[] arr) {
        int highestOccurence = 0;
        int secondHighestOccurence = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            highestOccurence = Math.max(highestOccurence, map.get(num));
        }
        for (int num : arr) {
            if (map.get(num) < highestOccurence && map.get(num) > secondHighestOccurence) {
                secondHighestOccurence = map.get(num);
            }
        }
        int smallestElement = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() == secondHighestOccurence) {
                smallestElement = Math.min(smallestElement, entry.getKey());
            }
        }
        System.out.println("Element with second highest occurrence: " + smallestElement);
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
