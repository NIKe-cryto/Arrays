package ArraysElc;
public class SecongLargestNumber {
    void main() {

        int arr[] = {90, 60, 20, 80, 40, 10, 20, 8};

        int max = Integer.MIN_VALUE;
        int secmax = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > max) {
                secmax = max;
                max = arr[i];
            }
            else if (arr[i] > secmax && arr[i] != max) {
                secmax = arr[i];
            }
        }

        if (secmax == Integer.MIN_VALUE) {
            IO.println("Second largest does not exist");
        } else {
            IO.println("Second Largest: " + secmax);
        }
    }
}