package week4.day1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class FindIntersection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
List<Integer> num1=Arrays.asList(3,2,11,4,6,7);
List<Integer> num2=Arrays.asList(1,2,8,4,9,7);
//Sorting 2 list of integers
Collections.sort(num1);
Collections.sort(num2);
//initialising two for loops to check each elementwith other element in two list 
for(int i=0;i<num1.size();i++) {
	for(int j=0;j<num2.size();j++) {
		//condition to check the repeating numbers in the list
		if(num1.get(i)==num2.get(j)) {
			System.out.println(num1.get(i));
		}
	}
}
	}

}
