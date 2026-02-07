package com.java8;

public class main {
	public static void main(String[] args) {
		Test t=(int[]arr)->{
			for(int x:arr) {
				System.out.println(x);
			}
		};
		int num[]= {1,2,3,4,5,6,7};
		t.fun(num);
		
		
		
//	
//	Test t=()->{
//		System.out.println("Add method");
//	};
//	t.add();
//		
//		Test t=(int a,int b)->{
//			System.out.println("addition :"+(a+b));
//		};
//		t.add(12, 44);
//		Test t=()->{
//			return 100;
//		};
//		int x =t.add();
////		System.out.println(x);
//		Test t=()->1000;
//		System.out.println(t.add());
		
//		Test t=(name)->{
//			return name.toUpperCase();
//		};
//		System.out.println(t.getName("Ram"));
//		System.out.println(t.getName("irfan"));
//		main m = new main();
//		int num[]= {1,2,3,4,5,6,7};
//		m.fun(num);
//		
//}
//
//	@Override
//	public void fun(int[] arr) {
//		// TODO Auto-generated method stub
//		for(int x:arr) {
//			System.out.println(x);
//		}
	}
}