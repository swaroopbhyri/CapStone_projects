package Exceptionhandling;

import java.util.*;

public class list_add_group {
public static void main(String[] args) {
	List<Integer> li=new ArrayList<>(List.of(10,38,44,55));
	int a=55;
	int[]b = new int[li.size()];
	Iterator<Integer> itrs=li.iterator();
	while(itrs.hasNext()) {
		if(itrs.next()==a) {
			System.out.println("Found");
		}
		
		
}
	// arraylist to array
	for (int i = 0; i < li.size(); i++) {
	    b[i] = li.get(i);
	  
}
	for (int i : b) {
        System.out.println(i);
    }
	
	
	// merging
	List<Integer> l2=new ArrayList<>(List.of(10,32,54,80,65,38,44,55));
	for (Integer num : l2) {
        if (!li.contains(num)) {
            li.add(num);
        }
    }

System.out.println(li);
      }

}
