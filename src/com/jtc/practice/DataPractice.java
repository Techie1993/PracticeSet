package com.jtc.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DataPractice {

	public static void main(String[] args) {
	
		String name="Akshay";
		
		
		for(int i=0;i<=name.length()-1;i++) {
			
			char ch=name.charAt(i);
			
			System.out.println(ch);
			
		}
		
		System.out.println("\n");
		
		int Data[]= {1,2,3,4,5};
		
		
	ArrayList<Integer>Res=Arrays.stream(Data)
			.boxed().collect(Collectors.toCollection(ArrayList::new));
	
	
	int sec=Res.stream().sorted((a,b)->b.compareTo(a)).skip(1).findFirst().get();
	
	System.out.println(sec);
	
	System.out.println("Removal\n");
	
	int Digits[]= {14,15,25,24,23,17};
	
	int tar=23;
	
	int newarr[]=new int[Digits.length-1];
	int j=0;
	
	for(int i=0;i<=Digits.length-1;i++) {
		if(Digits[i]!=tar) {
			newarr[j]=Digits[i];
			j++;
		}
	}
	
	System.out.println(Arrays.toString(newarr));
	
	System.out.println("toUppercase\n");
	
	
	String user="akshay";
	
	String res=user.toUpperCase();
	System.out.println(res);
	
	System.out.println("Even Numbers\n");
	
	int nums[]= {14,17,13,19,21,24};
	
	for(int i=0;i<=nums.length-1;i++) {
		if(nums[i]%2==0) {
			System.out.println(nums[i]);
		}
	}
	
	
	System.out.println("Consecutive\n");
	
	int digits[]= {1,6,2,4,3,5};
	
	ArrayList<Integer>Ress=Arrays.stream(digits).boxed()
			.collect(Collectors.toCollection(ArrayList::new));
	
	
	List<Integer>result=Ress.stream().sorted((a,b)->a.compareTo(b)).toList();
	
	System.out.println(result);
	
	
	
	}
}
