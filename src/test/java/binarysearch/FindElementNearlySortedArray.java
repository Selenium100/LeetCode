package binarysearch;

public class FindElementNearlySortedArray {
	
	public static int findElement(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == k) {
				return mid;
			}else {
				if(mid-1>=start && arr[mid-1] == k) {
					return mid-1;
				}else if(mid+1<=end && arr[mid+1] == k) {
					return mid+1;
				}
			}
			
			if(k < arr[mid]) {
				end = mid-2;
			}else  {
				start = mid+2;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		int[] arr = {10, 3, 40, 20, 50, 80, 70};
	    int k = 40;
	    int result = findElement(arr, k);
	    System.out.println("Element found at index: " + result);

	}

}
