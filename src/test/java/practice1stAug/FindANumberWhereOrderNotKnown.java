package practice1stAug;

public class FindANumberWhereOrderNotKnown {
	
	public static int findNumberForAccendingOrder(int[] arr,int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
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
	
	public static int findNumberForDecendingOrder(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(k<arr[mid]) {
				start = mid+1;
			}else if(k>arr[mid]) {
				end = mid-1;
			}else {
				return mid;
			}
		}
		return -1;
	}
	
	public static int findNumberOrderNotGiven(int[] arr, int k) {
		if(arr[0]<arr[1]) {
			return findNumberForAccendingOrder(arr, k);
		}else if(arr[0]>arr[1]) {
			return findNumberForDecendingOrder(arr, k);
		}
		return -1;
	}

	public static void main(String[] args) {
		
		int[] arr = {8,7,6,5,4,3,2,1};
		int k = 1;
		int num = findNumberOrderNotGiven(arr, k);
		System.out.println(num);
		

	}

}
