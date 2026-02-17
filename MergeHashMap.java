import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MergeHashMap {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		HashMap<Integer, Integer> hm=new HashMap<Integer, Integer>();
		
		System.out.println("Enter N:");
		int n=sc.nextInt();
		
		System.out.println("Enter Data For 1st Map:");
		for(int i=0;i<n;i++) {
			int key=sc.nextInt();
			int val=sc.nextInt();
			
			hm.put(key, val);
		}
		
		HashMap<Integer, Integer> map=new HashMap<Integer, Integer>();
		
		System.out.println("Enter N:");
		int m=sc.nextInt();
		
		System.out.println("Enter Data for 2nd Map:");
		for(int i=0;i<m;i++) {
			int key1=sc.nextInt();
			int val1=sc.nextInt();
			
			map.put(key1, val1);
		}
		
		hm.putAll(map);
		
		System.out.println("Merged Map is :");
		
		for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
			Integer key = entry.getKey();
			Integer val = entry.getValue();
			
			System.out.println(key + "=" + val);
			
		}
		
		

	}

}
