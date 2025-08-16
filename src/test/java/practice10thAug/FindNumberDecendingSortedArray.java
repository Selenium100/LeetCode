package practice10thAug;

public class FindNumberDecendingSortedArray {
	
	public static int findNumber(int[] arr, int k) {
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

	public static void main(String[] args) {
		int[] arr = {9,8,7,6,5,4,3,2,1};
		int k = 3;
		int index = findNumber(arr, k);
		System.out.println(index);

	}

}
