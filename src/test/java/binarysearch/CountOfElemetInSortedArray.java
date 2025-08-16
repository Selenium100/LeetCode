package binarysearch;

public class CountOfElemetInSortedArray {
	
	public static int firstOccurance(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		int res = -1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == k) {
				res = mid;
				end = mid-1;
			}else if(k < arr[mid]) {
				end = mid-1;
			}else {
				start = mid+1;
			}
		}
		return res;	
	}
	
	public static int lastOccurance(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		int res = -1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == k) {
				res = mid;
				start = mid+1;
			}else if(k < arr[mid]) {
				end = mid-1;
			}else {
				start = mid+1;
			}
		}
		return res;	
	}
	
	public static int countOfElement(int[] arr, int k) {
		int first = firstOccurance(arr, k);
		if(first == -1) {
			return 0;
		}
		int last = lastOccurance(arr, k);
		if(last == -1) {
			return 0;
		}
		int count = last-first+1;
		return count;
	}

	public static void main(String[] args) {
		
		int [] arr = {2,3,3,4,4,4,5,6,7};
		int k = 3;
		
		int res = countOfElement(arr, k);
		System.out.println(res);

	}

}
