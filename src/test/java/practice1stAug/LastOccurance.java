package practice1stAug;

public class LastOccurance {
	
	public static int lastOccurance(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		int res = -1;
		
		while(start<=end) {
			int mid = start + (end-start)/2;
			if(k == arr[mid]) {
				res = mid;
				start = mid+1;
			}else if(k<arr[mid]) {
				end = mid-1;
			}else {
				start = mid+1;
			}
		}
		return res;
	}

	public static void main(String[] args) {
		
		int[] arr = {3,4,5,5,5,6,7,8,9};
		int k = 5;
		int num = lastOccurance(arr, k);
		System.out.println(num);

	}

}
