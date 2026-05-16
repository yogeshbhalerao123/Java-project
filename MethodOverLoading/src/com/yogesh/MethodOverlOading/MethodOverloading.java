package com.yogesh.MethodOverlOading;


public class MethodOverloading 
{
public void sum(int n1,int n2)
{
	System.out.println("sum of "+n1+","+n2+" ::" +(n1+n2));   
}
public void sum(int n1,int n2,int n3)
{
	System.out.println("sum of "+n1+","+n2+","+n3+" ::" +(n1+n2+n3));   
}
public void sum(double n1,double n2)
{
	System.out.println("sum of "+n1+","+n2+" ::" +(n1+n2));   
}
public void sum(int n1,double n2)
{
	System.out.println("sum of "+n1+","+n2+" ::" +(n1+n2));   
}
public void sum(double n1,int n2)
{
	System.out.println("sum of "+n1+","+n2+" ::" +(n1+n2));   
}
}

