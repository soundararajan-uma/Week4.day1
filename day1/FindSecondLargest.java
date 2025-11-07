package week4.day1;


import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class FindSecondLargest {

	public static void main(String[] args) {
// TODO Auto-generated method stub
//declaring the list of integers
		int[] num= {3,2,11,4,6,7};
List<Integer> second=Arrays.stream(num).boxed().collect(Collectors.toList());
//printing the list of integers
System.out.println(second);
//sorting the integers in list
Collections.sort(second);
//finding the size of the list
int s = second.size();
System.out.println("The size of the list is :" + s);
//printing the second largest number in the list of integers
System.out.println("The Second largest number is:" +second.get(s-2));
}
	}


