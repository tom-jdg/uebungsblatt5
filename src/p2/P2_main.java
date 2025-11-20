package p2;

public class P2_main {
	public static void main(String[] args) {
		int[] numbers = {1,-8000, 5};
		int max=1, minIndex=2;
		
		max=-1;
		minIndex=-1;
		
		for (int i=0; numbers[i]>max; i+=1) {
			max=i;
		}
		System.out.println(minIndex);
	}
}
