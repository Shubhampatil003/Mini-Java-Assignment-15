import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class SortByValuesHashMap {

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
		
		List<Map.Entry<Integer, Integer>> list=new ArrayList<>(hm.entrySet());
		
		list.sort((a,b) -> a.getValue() - b.getValue());
		
		for (Map.Entry<Integer, Integer> entry : list) {
			Integer key = entry.getKey();
			Integer val = entry.getValue();
			System.out.println(key + "=" + val);
			
		}

	}

}
