package BinarySearch;

public class BinarySearch {

	public static void main(String[] args) {
		
		int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90, 100};
		
		int element = 20;
		
		int li = 0;
		int hi = arr.length-1;
		
		while(li<=hi) {
			int mid = (li+hi)/2;
			
			if(arr[mid] == element){
				System.out.println("Element found at "+mid+" index position");
				break;
			}
			if(element>arr[mid]) {
				li = mid+1;
			}
			else {
				hi = mid-1;
			}
		}

	}

}