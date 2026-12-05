package ArraysElc;

public class ODD_Even {

	private static String[] even;
	private static String[] odd;

	public static void main(String[] args) {

		int size = Integer.parseInt(IO.readln("Enter size: "));

		int arr[] = new int[size];
		for (int i = 0; i < arr.length; i++) {
			arr[i] = Integer.parseInt(IO.readln("Enter Value:"));
		}
		
		ODD_Even.even(arr);
		ODD_Even.odd(arr);

	}

	public static void even(int arr[]) {
		IO.print("Even elements are : ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				IO.print(arr[i] + " ");
			}

		}
	}

	public static void odd(int arr[]) {
		IO.print("\nOdd Elements are: ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				IO.print(arr[i] + " ");
			}

		}
	}

}
