package practice10thAug;

public class FindNumberAccendingSortedArray {

	public static int findNumber(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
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

	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7,8};
		int k = 2;
		
		int index = findNumber(arr, k);
		System.out.println(index);
		
	}

}
