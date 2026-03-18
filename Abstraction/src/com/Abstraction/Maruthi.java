package com.Abstraction;

	class Maruthi extends Vehicle{
	
	void speed() {
		System.out.println("maruthi high speed upto 80");
	}
	
	public static void main(String[]args) {
	
	Vehicle m = new Maruthi();
	m.speed();
	m.color();
	
	Innova i = new Innova();
	i.speed();
	i.color();
	
	Car c = new Car();
	c.fuel();
	c.speed();
	
	
	}
}
