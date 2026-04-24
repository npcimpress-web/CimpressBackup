package HackerRank;

public class LeftRightSumDiff {

	public static void main(String[] args) {

		int arr[] = { 10, 4, 8, 3 };

		int n[] = new int[arr.length];

		for (int i = 0; i < arr.length; i++) {
			int ls = 0;
			int rs = 0;

			for (int j = i - 1; j >= 0; j--) {
				ls = ls + arr[j];
			}

			for (int k = i + 1; k < arr.length; k++) {

				rs = rs + arr[k];
			}

			n[i] = Math.abs(ls - rs);
		}

		for (int l = 0; l < n.length; l++) {
			System.out.println(n[l] + " ");
		}

	}

}
