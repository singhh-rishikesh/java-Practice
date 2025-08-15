public class ArraysCC1{
    public static int LinearSearch(int number[],int key){
        for (int i = 0; i < number.length; i++) {
            if (number[i] == key) {
                return i; // Return the index if found
            }
        }
        return -1; // Return -1 if not found
    }
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        int key = 90;
        int index = LinearSearch(numbers, key);
        
        if (index == -1) {
            System.out.println("Not found.");
        } else {
            System.out.println("Key is at index: " + index);
        }
    }
}