package assignments.saritha;

public class Assignment1 {
	public static void main(String[] args) {
		int[] arr = { 5,3,1,4,2 };
		SortedArray(arr);
		for(int i=0; i<arr.length; i++) {
			System.out.print(arr[i] + " ");
		}
	}
	public static void SortedArray(int[] testArray){
		for (int i = 0; i < testArray.length; i++) {
			for (int j = i + 1; j < testArray.length; j++) {
				int temp = 0;
                if (testArray[j] < testArray[i]) {
                    temp = testArray[i];
                    testArray[i] = testArray[j];
                    testArray[j] = temp;
                }
	        }
		}
	}
}
