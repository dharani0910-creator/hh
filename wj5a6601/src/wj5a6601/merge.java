package wj5a6601;

public class merge {
public static void merge(int a[],int b[]) {
	int c[]=new int[0];
	int index=a.length;
	for(int i=0;i<=a.length-1;i++) {
		c[i]=a[i];
		}
	for(int j=0;j<=b.length-1;j++) {
		c[index]=b[j];
		index++;
		for(int i=0;i<=c.length-1;i++) {
			System.out.println(c[i]);
		}
	}
	
}
}
