package day19;

//Cat ct = (Cat) an;
/* 
  let Cat=A, ct=b, (Cat)=c, an=d
*/

class Animal{}

class Dog extends Animal{}	
class Cat extends Animal{}

public class TypeCastingObjects2 {
	
	public static void main(String[] args) {
		
		//Rule 1: conversion is valid or not
		// the type of 'C' and 'd' must have relationship(either parent to child or child to parent)
		
//		Animal an = new Dog();
//		Cat ct = (Cat) an;  // valid as per rule 1. c and d are derived from same parent Animal
		
		/*
		Dog dg =new Dog();
		Cat ct =(Cat) dg;  // invalid as per rule 1 because c and d are not in any relationship.
		*/
		
		
		// Rule 2: assignment is valid or not
		// 'C' must be either same or child of 'A'
		
//		Animal an =new Animal();
//		Cat ct = (Cat) an;  // valid as per rule 2 because A and C are same. 

//		Animal an =new Dog();
//		Cat ct = (Dog) an;  // invalid as per rule 2 because A and C are not same or child of A
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
