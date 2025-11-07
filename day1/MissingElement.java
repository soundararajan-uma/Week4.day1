package week4.day1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

import java.util.List;
import java.util.stream.Collectors;

public class MissingElement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
List<Integer> num=Arrays.asList(1,2,3,4,10,6,8);
//sorting and printing the numbers
Collections.sort(num);
System.out.println("The sorted list:" + num);

//creating a list to store the missed numbers
List<Integer> missing=new ArrayList<Integer>();

//initialising for loop to travel through the numbers in the list
for(int i=0;i<num.size()-1;i++) {
	
	int current=num.get(i);
    int next=num.get(i+1);
    //initialising for loop to check the current value +1 is less than next value
	for (int j=current+1;j<next;j++) {
		//adding the value to missing list
		missing.add(j);
	}	
}
System.out.println("The missed numbers: "+missing);
	}
	}

		
