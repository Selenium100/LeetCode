package practice1stAug;

public class FindNumberInRotatedSortedArray {
	
	public static int minNumberIndex(int[] arr) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			int next = (mid+1)%size;
			int prev = (mid+size-1)%size;
			
			if(arr[mid]<=arr[next] && arr[mid]<=arr[prev]) {
				return mid;
			}else {
				if(arr[start]<=arr[mid]) {
					start = mid+1;
				}else if(arr[mid]<arr[end]) {
					end = mid-1;
				}
			}
		}
		return -1;
	}
	
	public static int findNumberInLeft(int[] arr, int k) {
		int pivot = minNumberIndex(arr); 
		int start = 0;
		int end = pivot-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(k < arr[mid]) {
				end = mid-1;
			}else if(k> arr[mid]) {
				start = mid+1;
			}else {
				return mid;
			}
					
		}
		return -1;
	}
	
	public static int findNumberInRight(int[] arr, int k) {
		int pivot = minNumberIndex(arr); 
		int size = arr.length;
		int start = pivot;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(k < arr[mid]) {
				end = mid-1;
			}else if(k> arr[mid]) {
				start = mid+1;
			}else {
				return mid;
			}
					
		}
		return -1;
	}
	
	public static int findNumberInRotatedSortedArray(int[] arr, int k) {
		if(findNumberInLeft(arr, k) > -1) {
			return findNumberInLeft(arr, k);
		}else if(findNumberInRight(arr, k) > -1) {
			return findNumberInRight(arr, k);
		}else {
			return -1;
		}
	}


	public static void main(String[] args) {
		
		int[] arr = {6, 1, 2, 3, 4, 5};
		int k = 4;
		
		int num = findNumberInRotatedSortedArray(arr, k);
		System.out.println(num);

	}

}
