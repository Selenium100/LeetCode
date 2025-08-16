package practice1stAug;

public class FindANumberInAcendingSortedArray {
	
	public static int findANumber(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			
			if(k < arr[mid]) {
				end = mid-1;
			}else if(k>arr[mid]) {
				start = mid+1;
			}else {
				return mid;
			}
		}
		return -1;
	}

	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5,6,7};
		int k = 3;
		int num = findANumber(arr, k);
		System.out.println(num);

	}

}
