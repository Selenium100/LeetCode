package practice10thAug;

public class FindNumberOrderNotKnown {
	
	public static int findNumber(int[] arr, int k) {
		int size = arr.length;
		int start = 0;
		int end = size-1;
		
		if(arr[0]<arr[1]) {
			while (start <= end) {
				int mid = start + (end - start) / 2;

				if (k < arr[mid]) {
					end = mid - 1;
				} else if (k > arr[mid]) {
					start = mid + 1;
				} else {
					return mid;
				}
			}
		}else {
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
		}
		return -1;
	}

	public static void main(String[] args) {
		
		int[] arr = {8,7,6,5,4,3,2,1};
		int k = 7;
		int index = findNumber(arr, k);
		System.out.println(index);

	}

}
