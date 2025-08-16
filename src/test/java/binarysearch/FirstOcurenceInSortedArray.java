package binarysearch;

public class FirstOcurenceInSortedArray {
	
	public static int firstOccuranceInSortedArray(int[] arr,int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		int res = -1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(arr[mid] == k) {
				res = mid;
				end = mid -1;
			}else if(k < arr[mid]) {
				end = mid -1;
			}else {
				start = mid+1;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		
		int [] arr = {2,3,4,4,4,5,6,7};
		int k = 4;
		
		int res = firstOccuranceInSortedArray(arr, k);
		System.out.println(res);

	}

}
