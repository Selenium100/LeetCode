package practice10thAug;

public class FindElementInRotatedSortedArray {

	public static int IndexOfMinElement(int[] arr) {
		int size = arr.length;
		int start = 0;
		int end = size - 1;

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

	public static int findInLeftSortedArray(int[] arr, int k) {
		int minEleIndex = IndexOfMinElement(arr);
		int start = 0;
		int end = minEleIndex - 1;

		while (start <= end) {
			int mid = start + (end - start) / 2;

			if (k < arr[mid]) {
				end = mid - 1;
			} else if (k > arr[mid]) {
				start = mid + 1;
			} else {
				return mid;
			}
		}
		return -1;
	}

	public static int findInRightSortedArray(int[] arr, int k) {
		int size = arr.length;
		int minEleIndex = IndexOfMinElement(arr);
		int start = minEleIndex;
		int end = size - 1;

		while (start <= end) {
			int mid = start + (end - start) / 2;

			if (k < arr[mid]) {
				end = mid - 1;
			} else if (k > arr[mid]) {
				start = mid + 1;
			} else {
				return mid;
			}
		}
		return -1;

	}

	public static int findElementInRotatedSortedArray(int[] arr, int k) {

		if (findInRightSortedArray(arr, k) > -1) {
			return findInRightSortedArray(arr, k);
		} else if (findInLeftSortedArray(arr, k) > -1) {
			return findInLeftSortedArray(arr, k);
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = {6, 1, 2, 3, 4, 5};
		int k = 6;
		
		System.out.println(findElementInRotatedSortedArray(arr, k));

	}

}
