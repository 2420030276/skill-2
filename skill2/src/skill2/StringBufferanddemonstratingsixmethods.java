package skill2;

public class StringBufferanddemonstratingsixmethods {

	public static void main(String[] args) {
	 StringBuffer sb = new StringBuffer("Hello");
	
	 System.out.println("Original StringBuffer: " + sb);

	 
	 sb.append(" World");
	 System.out.println("After append(): " + sb);
	 
	 
	 sb.insert(5, ",");
	 System.out.println("After insert(): " +sb);
	 
	 
	 sb.replace(6,11, "Java");
	 System.out.println("After replace(): " + sb);
	 
	 
	 sb.delete(5, 10);
	 System.out.println("After delete(): " + sb);
	 
	 
	 sb.reverse();
	 System.out.println("After reverse(): " + sb);
	 
	 
	 System.out.println("Current capacity: " + sb.capacity());
	}
}