package h2;

public class H2_main {
	public static void main(String[] args) {
		
	int n = 4567677; 
	int digits=0;
	int[] a = {0,0,0,0,0,0,0,0,0};

	if (n==0)
	{digits=1;}
	else { 
		int tempo = n;
		while (tempo>0) {
			tempo/=10;
			digits++;
		}
	}
	
	int ind=8;
	int tempo =n;
	
	while (tempo>0) 
	{a[ind]=tempo%10;
	tempo/=10;
	ind--;
	}
	
	System.out.println("Anzahl der Ziffern: " + digits);
	System.out.print("Array-Inhalt: ");
	for (int value : a) {
	System.out.print(value + " ");
	}

}
}
