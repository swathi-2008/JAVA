public class Searching {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int target = 40;
        int foundIndex = -1;
        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] == target) {
                foundIndex = index;
                break;
            }
        }
        if (foundIndex != -1) {
            System.out.println("Element found at index " + foundIndex);
        } else {
            System.out.println("Element not found");
        }
    }
}
