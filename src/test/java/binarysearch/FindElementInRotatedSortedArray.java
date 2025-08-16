package binarysearch;

public class FindElementInRotatedSortedArray {
	
	public static int minimumElementIndex(int[] arr) {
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
		return 0;
	}
	
	public static int leftSideArraySearch(int[] arr, int k) {
		int minEleIndex = minimumElementIndex(arr);
		int start = 0;
		int end = minEleIndex-1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(k<arr[mid]) {
				end = mid-1;
			}else if(k>arr[mid]) {
				start = mid+1;
			}else {
				return mid;
			}
		}
		
		return -1;
	}
	
	
	public static int rightSideArraySearch(int[] arr, int k) {
		int minEleIndex = minimumElementIndex(arr);
		int start = minEleIndex;
		int end = arr.length-1;
		
		while(start<=end) {
			int mid = start+(end-start)/2;
			
			if(k<arr[mid]) {
				end = mid-1;
			}else if(k>arr[mid]) {
				start = mid+1;
			}else {
				return mid;
			}
		}
		
		return -1;
	}
	
	public static int findElementInRotatedSortedArray(int[] arr,int k) {
		
			if(rightSideArraySearch(arr, k)>-1) {
				return rightSideArraySearch(arr, k);
			}else if(leftSideArraySearch(arr, k)>-1) {
				return leftSideArraySearch(arr, k);
			}
			return -1;
		}
		

	public static void main(String[] args) {
		
		int[] arr = {6, 1, 2, 3, 4, 5};
		int k = 4;
		
		System.out.println(findElementInRotatedSortedArray(arr, k));

	}

}
