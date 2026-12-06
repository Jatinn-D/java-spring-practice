package firstProj;

import java.util.HashSet;

import java.util.ArrayList;

public class RemoveDuplicateFromAnArray {

	public static void main(String[] args) {
		
		HashSet<Integer> res = new HashSet<>();
		
		int[] arr = {1,3,2,55,55,2,8,9,2};
		
		ArrayList<Integer> arr2 = new ArrayList<>();
		
		ArrayList<Integer> repeated = new ArrayList<>();
		
		for (int l=0; l<arr.length; l++) {
			
			if (arr2.contains(arr[l])) {
				
				if (!repeated.contains(arr[l])) {
					
					repeated.add(arr[l]);
					
				}
				
			} else {
				
				arr2.add(arr[l]);
				
			}
			
		}
		
		System.out.println("Repeated integers are:" + repeated);
		
		for (int i=0; i< arr.length; i++) {
			
			res.add(arr[i]);
			
		}
		
		System.out.println(res);

	}

}
