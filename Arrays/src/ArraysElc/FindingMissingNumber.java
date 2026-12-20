package ArraysElc;

public class FindingMissingNumber {

    public static void main(String[] args) {

        IO.println("Enter the value of N:");
        int size = Integer.parseInt(IO.readln());

        int arr[] = new int[size - 1];

        IO.println("Enter " + (size - 1) + " array elements:");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = Integer.parseInt(IO.readln());
        }

        int result = missingnumber(arr, size);

        IO.println("Missing Number: " + result);
    }

    public static int missingnumber(int arr[], int n) {

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        int expectedSum = n * (n + 1) / 2;

        int missingNumber = expectedSum - sum;

        return missingNumber;
    }
}
