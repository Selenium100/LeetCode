package practice;

public class NumberOfTimesSortedArrayRotated {
	
	public static int numberOfTimesSortedArrayRotated(int[] arr) {
		// number of times sorted array rotated  =  index of smallest element in array
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			int next = (mid+1)%size;
			int prev = (mid+size-1)%size;
			
			if(arr[mid]<=arr[prev] && arr[mid]<=arr[next]) {
				return mid;
			}else {
				if(arr[start]<=arr[mid]) {
					start = mid+1;
				}else if(arr[mid]<=arr[end]) {
					end = mid-1;
				}
			}
			
			
		}
		return 0;
	}

	public static void main(String[] args) {
		int[] arr = {6, 1, 2, 3, 4, 5}; //Rotated Sorted Array
		int num = numberOfTimesSortedArrayRotated(arr);
		System.out.println(num);

	}

}
