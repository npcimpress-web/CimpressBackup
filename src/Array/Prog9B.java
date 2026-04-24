package Array;

public class Prog9B {

	public static void main(String[] args) {
		int[] arr = { 58, 24, 13, 15, 63, 9, 8, 81, 1, 87 };

		int arr1[] = new int[5];

		int arr2[] = new int[5];

		for (int i = 0; i < arr1.length; i++) {

			arr1[i] = arr[i];

		}

		int count = 0;
		for (int j = 5; j < arr.length; j++) {

			arr2[count] = arr[j];
			count++;

		}

		System.out.print("The first half of array elements are stored in arr1 :");

//		for (int n : arr1) {
//			System.out.println(n);
//		}

		for (int i = 0; i < arr1.length; i++) {
			System.out.print(arr1[i] + " ");
		}

		System.out.println();
		System.out.print("The second half of array elements are stored in arr2 :");

		for (int n : arr2) {
			System.out.print(n + " ");
		}
	}

}
