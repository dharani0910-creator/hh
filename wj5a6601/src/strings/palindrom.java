package strings;

public class palindrom {
	public static void main(String[]args) {
		String str="madam";
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev=rev+str.charAt(i);
			}
		if(str.equals(rev)) {
			System.out.println("palindroms");
		}
		else {
			System.out.println("not palindroms");
			
		}
	}

}
