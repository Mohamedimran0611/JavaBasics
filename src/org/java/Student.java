package org.java;

import java.awt.DisplayMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.jar.Attributes.Name;

public class Student {

	public static void studentMark(ArrayList<Integer>mark, int total) {
		for(int i=0;i<mark.size();i++) {
		System.out.print(mark.get(i));
		if(mark.get(i)>=50) {
			System.out.println("pass");
		}else {
			System.out.println("fail");
		}
		total= total+mark.get(i);
		}
		System.out.println(total);
		int average = total / mark.size();
		System.out.println(average);
	}public static void main(String[] args) {
		ArrayList<Integer> mark = new ArrayList<Integer>();
		mark.add(45);
		mark.add(67);
		mark.add(89);
		mark.add(32);
		mark.add(76);
		studentMark(mark, 0);
		int total = 0;
		
	}
	
}
