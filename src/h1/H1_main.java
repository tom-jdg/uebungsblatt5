package h1;

public class H1_main {
	public static void main(String[] args) {
		int[] myArray = {1,2,3,4,5,6,7,8};
		
		for (int i=0; i< myArray.length/2; i+=1) {
			int temp = myArray[i];
			myArray[i] = myArray[myArray.length - i - 1];
			myArray[myArray.length - i - 1] = temp;
		}
	}
}
