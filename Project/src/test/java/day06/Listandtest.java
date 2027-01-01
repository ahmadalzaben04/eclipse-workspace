package day06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Listandtest {

	public static void main(String[] args) {
		
		//Array way01
//		String [] name =new String[5];
//		name[0]="Ahmad";
//		name[1]="Mohammad";
//		name[2]="Ali";
//		name[3]="Noha";
//		name[4]="Israa";
//
//		for (int i=0; i<name.length; i++) {
//			System.out.println(name[i]);
//		}
//		Arrays.sort(name);
//		//array way02
//		int [] arr= {0, 10, 1000, 100 };
/*
		int []number=new int[5];
		number[0]=3;
		number[1]=5;
		number[2]=90;
		number[3]=65;
		number[4]=70;
		Arrays.sort(number);

		for (int i=0; i<number.length; i++) {
			System.out.println(numbeSTRING
		}
*/
		
/*
		//list
		List <String> ls=new ArrayList<String>();
		
		ls.add("Ahmad");
		ls.add("Ghadeer");
		ls.add("Ayman");
		ls.add("mohammad");
		//sort order
		 Collections.sort(ls);
		//FOR EACH
		for (String e:ls) {
			System.out.println(e);
		}
	   System.out.println(ls.get(1));
	   System.out.println(ls.size());
	   ls.remove("Ahmad");
	   System.out.println(ls.contains("Ghadeer"));
*/
		Set <Integer> num=new HashSet<Integer>();
		
		num.add(987);
		num.add(9);
		num.add(200);
		num.add(231);
		
		for (int w : num) {
			System.out.println(w);
		}
		
		List <Integer> num2=new ArrayList<Integer>(num);
		System.out.println(num2.get(1));


	   




	
				

	}

}
