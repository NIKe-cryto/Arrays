
package ArraysElc;

public class MaximumProductSubarray {

    public static void main(String[] args) {

        System.out.println("Enter array size:");
        int size = Integer.parseInt(IO.readln().trim());

        int arr[] = new int[size];

        System.out.println("Enter array elements:");

        for (int i = 0; i < size; i++) {
            System.out.println("Enter element " + (i + 1) + ":");
            arr[i] = Integer.parseInt(IO.readln().trim());
        }

        int maxProduct = arr[0];
        int minProduct = arr[0];
        int result = arr[0];

        for (int i = 1; i < size; i++) {

            int current = arr[i];

            if (current < 0) {
                int temp = maxProduct;
                maxProduct = minProduct;
                minProduct = temp;
            }

            maxProduct = Math.max(current, maxProduct * current);

            minProduct = Math.min(current, minProduct * current);

            result = Math.max(result, maxProduct);
        }

        System.out.println("Maximum Product Subarray: " + result);
    }
}
