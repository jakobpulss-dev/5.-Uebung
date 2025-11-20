package h1;

public class H1_main {
	public static void main(String[] args) {
		int [] myArray = {7,9,6,8,5};
		
		for (int i = 0; i < myArray.length / 2; i++) {
		    int temp = myArray[i];
		    myArray[i] = myArray[myArray.length - 1 - i];
		    myArray[myArray.length - 1 - i] = temp;
		}
		
		for (int value : myArray) {
		    System.out.print(value + " ");
		}
	}
}
