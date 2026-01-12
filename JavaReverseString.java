
public class JavaReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String name = "i am java program";
		
		String input = name.replace(" ", "");
		
		String revString = "";
		
		for(int i= input.length()-1; i>=0;i--) {
			revString = revString + input.charAt(i);
		}
		System.out.println(revString);
	}

}
