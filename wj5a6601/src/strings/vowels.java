package strings;

public class vowels {
	public static void main(String []args) {
		String str="java programming";
		int count=0;
			for(int i=0;i<str.length();i++) {
				char ch=str.charAt(i);
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					count++;
				}
		
			}
			System.out.println("number of vowels:"+count);
	}

}
