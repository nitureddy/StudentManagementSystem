package com.studentapp;

public class reverseOnlynumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String ip="Java is 2016 a programming language 2033";
		
		String str[]=ip.split(" ");
		
		for (String s:str) {
			
			if(isnumber(s)) {
				
				String rev=Getrev(s);
				ip=ip.replace(s, rev);
			}
		}
		System.out.println(ip);
	}

	private static String Getrev(String s) {
		
		StringBuilder sb=new StringBuilder(s);
		String rev=sb.reverse().toString();
		return rev;
	}
	
	

	private static boolean isnumber(String s) {
		boolean flag=true;
		
		try {
			int n=Integer.parseInt(s);
		}catch(Exception e) {
			flag=false;
				
		}
		return flag;
	}

}
