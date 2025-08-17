package skill2;
import java.util.Scanner;
public class characterarray_stringobject {

	public static void main(String[] args) {
	char[] charArray = {'J','a','v','a'};
	Scanner sc = new Scanner(System.in);
System.out.print("Enter a string: ");
String inputString = sc.nextLine();
System.out.println("character Array as String:" + new String(charArray));
System.out.println("Input string: " + inputString);
String convertedString = new String(charArray);
System.out.println("Converted String from char array: " + convertedString);
	sc.close();
	}
}