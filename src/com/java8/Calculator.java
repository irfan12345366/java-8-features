package com.java8;

public class Calculator {
	
	static void calculate(AO ao) {
		ao.calculate(100, 20);
	}	
	public static void main(String[] args) {
		
		//Functional orinanted programming
		//Lambda Experssion
//		Calculator.calculate((int a,int b)-> {
//			System.out.println("Addition is : "+(a+b));
//		});
//		Calculator.calculate((int a, int b)-> {
//			System.out.println("substration  :"+(a-b));
//		});
//		Calculator.calculate((int a,int b)-> {
//			System.out.println("multipy :"+(a*b));
//		});
//		Calculator.calculate((int a,int b)-> {
//			System.out.println("division :"+(a/b));
//		});
		Calculator.calculate(( a,b)->System.out.println("Addition is : "+(a+b))); 
		Calculator.calculate((a, b)->System.out.println("substration  :"+(a-b))); 
		Calculator.calculate(( a,b)->System.out.println("multipy :"+(a*b))); 
		Calculator.calculate(( a,b)->System.out.println("division :"+(a/b))); 
		
			
	
		
	
		
		
			
	
		
		
		
//		Calculator.calculate(new Addition());
//		Calculator.calculate(new Substraction());
	}
}
