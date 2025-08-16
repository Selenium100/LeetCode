package practice10thAug;

public class CountOfAnElementInSortedArray {

	public static int startPoint(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size - 1;
		int res = -1;

		while (start <= end) {
			int mid = start + (end - start) / 2;
			if (k == arr[mid]) {
				res = mid;
				end = mid - 1;
			} else if (k < arr[mid]) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return res;
	}

	public static int endPoint(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size - 1;
		int res = -1;

		while (start <= end) {
			int mid = start + (end - start) / 2;

			if (k == arr[mid]) {
				res = mid;
				start = mid + 1;
			} else if (k < arr[mid]) {
				end = mid - 1;
			} else {
				start = mid + 1;
			}
		}
		return res;
	}

	public static int countOfElement(int[] arr, int k) {
		int startPoint = startPoint(arr, k);
		int endPoint = endPoint(arr, k);

		if (startPoint == -1 || endPoint == -1) {
			return -1;
		}

		return endPoint - startPoint + 1;
	}

	public static void main(String[] args) {

		int[] arr = {1,2,3,4,4,4,4,4,6,7};
		int k = 4;
		int index = countOfElement(arr, k);
		System.out.println(index);
	}

}
