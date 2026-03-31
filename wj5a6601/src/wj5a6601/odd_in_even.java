package wj5a6601;

public class odd_in_even {
	public static void main(String[]args) {
		int a[]= {2,2,3,4,5,7};
		for(int i=1;i<=a.length-1;i++) {
			if(a[i]%2==0) {
				if(i%2!=0) {
					System.out.println(a[i]);
				}
				
			}
		}
	}

}
