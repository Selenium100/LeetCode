package practice10thAug;

public class NumberOfTimesSortedArrayRotated {

	public static int numberOfTimesSortedArayRotated(int[] arr) {

		int size = arr.length;
		int start = 0;
		int end = size - 1;

		if (arr == null || size == 0) {
			return -1; // Invalid input
		}

		while (start <= end) {
			int mid = start + (end - start) / 2;
			int next = (mid + 1) % size;
			int prev = (mid + size - 1) % size;

			if (arr[mid] <= arr[next] && arr[mid] <= arr[prev]) {
				return mid;
			} else {
				if (arr[start] <= arr[mid]) {
					start = mid + 1;
				} else if (arr[mid] <= arr[end]) {
					end = mid - 1;
				}
			}

		}
		return 0;

	}

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 4, 5,6 }; // Rotated Sorted Array 1,
		int num = numberOfTimesSortedArayRotated(arr);
		System.out.println(num);

	}

}
