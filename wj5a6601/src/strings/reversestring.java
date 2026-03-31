package strings;

public class reversestring {
public static void main(String[] args) {
	String str="java";
	String rev="";
	for(int i=str.length()-1;i>=0;i--) {
		rev=rev+str.charAt(i);
		}
	System.out.println("orginal String:"+str);
	System.out.println("reversed String:"+rev);
	}
}

