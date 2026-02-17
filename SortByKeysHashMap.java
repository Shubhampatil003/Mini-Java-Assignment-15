import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class SortByKeysHashMap {

	public static void main(String[] args) {
		
			
			Scanner sc=new Scanner(System.in);
			
			HashMap<Integer, Integer> hm=new HashMap<Integer, Integer>();
			
			System.out.println("Enter N:");
			int n=sc.nextInt();
			
			System.out.println("Enter Data :");
			
			for(int i=0;i<n;i++) {
				int key=sc.nextInt();
				int val=sc.nextInt();
				
				hm.put(key, val);	
			}
			
			TreeMap<Integer, Integer> tree=new TreeMap<Integer, Integer>(hm);
			
			System.out.println("After Sorting By Keys : ");
			
			for (Map.Entry<Integer, Integer> entry : tree.entrySet()) {
				Integer key = entry.getKey();
				Integer val = entry.getValue();
				
				System.out.println(key + "=" + val);
			}

		}

	

}
