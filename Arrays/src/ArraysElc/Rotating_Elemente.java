package ArraysElc;

public class Rotating_Elemente {

    public static void main(String[] args) {

        int arr[] = {15, 88, 65, 93, 87};

        rotatingArrays(arr);

        for (int element : arr) {
            IO.print(element + " ");
        }
    }

    public static void rotatingArrays(int arr[]) {

        int temp = arr[0];

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = temp;
    }
}
