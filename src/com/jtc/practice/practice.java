package com.jtc.practice;

import java.util.Arrays;

public class practice {

	public static void main(String[] args) {
	
		int nums[] = {1,2,3,4,5,6,7};
				
		int k = 3;
		int n=nums.length;
		
		int newarr[]=new int[nums.length];
		
		
		
		for(int i=0;i<=nums.length-1;i++) {
			newarr[(i+k) % n]=nums[i];
		}
		
		System.out.println(Arrays.toString(newarr));
		

	}

}
