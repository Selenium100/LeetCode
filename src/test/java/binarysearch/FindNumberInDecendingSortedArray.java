package binarysearch;

public class FindNumberInDecendingSortedArray {
	
	public static int findNumber(int[] arr, int k) {
		int start = 0;
		int end = arr.length -1;
		
		while(start<=end) {
			int mid = start+ (end-start)/2;
			
			if(k < arr[mid]) {
				start = mid+1;
			}else if(k > arr[mid]) {
				end = mid-1;
			}else {
				return mid;
			}
		}
		return -1;
		
	}

	public static void main(String[] args) {
		
		int[] arr = {20,19,28,10,9,6,5};
		int k = 20;
		
		int num = findNumber(arr, k);
		System.out.println(num);

	}

}
