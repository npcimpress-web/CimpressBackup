package Array;

import java.util.Arrays;

public class Prog10 {

	public static void main(String[] args) {
		int[] arr = { 58, 24, 13, 15, 63, 9, 8, 81, 1, 87 };

		Arrays.sort(arr);

		for (int i = 0; i < arr.length; i++) {
			//System.out.print(arr[i]);
		}

		int maxDiff = 0;

		maxDiff = arr[arr.length - 1] - arr[0];

		System.out.println(maxDiff);

		int minDiff = 0;

		minDiff = arr[1] - arr[0];

		System.out.println(minDiff);


	}

}
