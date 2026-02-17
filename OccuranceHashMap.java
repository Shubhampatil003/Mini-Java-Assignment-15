import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class OccuranceHashMap {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		HashMap<String, Integer> hm=new HashMap<String, Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Words :");
		for(int i=0;i<n;i++) {
			String word=sc.next();
			
			if(hm.containsKey(word)) {
				int count=hm.get(word);
				hm.put(word, count+1);
			}else
				hm.put(word, 1);
				
		}
		
		System.out.println("Occurence of Words :");
		
		for (Map.Entry<String, Integer> entry : hm.entrySet()) {
			String key = entry.getKey();
			Integer val = entry.getValue();
			
			System.out.println(key + " = " + val);
		}
	}
	

}
