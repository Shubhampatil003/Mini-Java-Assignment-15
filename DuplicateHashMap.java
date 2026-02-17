import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DuplicateHashMap {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter String :");
		String str=sc.next();
		
		HashMap<Character, Integer> hm=new HashMap<Character, Integer>();
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			
			if(hm.containsKey(ch)) {
				hm.put(ch, hm.get(ch)+1);
			}else
				hm.put(ch, 1);
		}
		
		System.out.println("Duplicate Characters are :");
		
		for (Map.Entry<Character, Integer> entry : hm.entrySet()) {
			if(entry.getValue() > 1)
			System.out.println(entry.getKey() + "=" + entry.getValue());
			
		}
				
	}

}
