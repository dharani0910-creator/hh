package wj5a6601;

public class duplicates {
public static void  dupl(int a[]) {
	for(int i=0;i<=a.length-1; i++) {
		for(int j=i+1;j<=a.length-1; j++)
		{
			if(a[i]== a[j]) 
			{
				System.out.println(a[j]);
			}
		}
	}
}
public static void main(String[] args) {
	int a[]= {2,3,2,3,3};
	dupl(a);
			}
}
