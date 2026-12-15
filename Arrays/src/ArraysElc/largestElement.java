package ArraysElc;

public class largestElement {
    void main() {

        int arr[] = {10, 50, 90, 50, 40};

        int largestElement = arr[0];
        int position = 0;

        for (int i = 1; i < arr.length; i++) {

            if (largestElement < arr[i]) {
                largestElement = arr[i];
                position = i;
            }
        }

        IO.println("Largest Element: " + largestElement);
        IO.println("Position: " + position);
    }
}