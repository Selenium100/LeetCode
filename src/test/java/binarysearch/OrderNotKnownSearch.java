package binarysearch;

public class OrderNotKnownSearch {

	public static int findNumber(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size - 1;

		if (size == 1) {
			if(k == arr[0]) {
				return 0;
			}
		} else {
			if (arr[0] < arr[1]) {
				System.out.println("Acending Code is Executing");
				
				while(start<=end) {
					int mid = start + (end - start) / 2;

					if (k < arr[mid]) {
						end = mid - 1;
					} else if (k > arr[mid]) {
						start = mid + 1;
					} else {
						return mid;
					}
				}
				
			} else if (arr[0] > arr[1]) {
				System.out.println("Decending Code is Executing");
				while(start<=end) {
					int mid = start + (end - start) / 2;

					if (k < arr[mid]) {
						start = mid + 1;
					} else if (k > arr[mid]) {
						end = mid - 1;
					} else {
						return mid;
					}
				}
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = {10};
		int k = 10;
		int num = findNumber(arr, k);
		System.out.println(num);
		
		
	}

}
