public class VirtualPet{
	
	//instance variable (attributes,fields)
	
	private int hunger, happiness;
	private String name;
	
	//constructors
	
	public VirtualPet(String a) { 
		hunger = 5;
		happiness = 5;
	}
	
	public VirtualPet(String a, int b, int c) { 
		name = a;
		hunger = b;
		happiness = c;
	}
	
	public String getName(){
		return name;
	}
	
	public int getHunger(){
		if (hunger <= 0) return 0;
		if (hunger >= 10) return 10;
		return hunger;
	}
	
	public int getHappiness(){
		if (happiness <= 0) return 0;
		if (happiness >= 10) return 10;
		return happiness;
	}
	
	public String toString(){
		return name+" (hunger " +hunger+", happiness "+happiness+")";
	}
	
	public void feed(){
		hunger -= 3;
		if (hunger <= 0) hunger = 0;
		if (hunger >= 10) hunger = 10;
	}
	
	public void play(){
		hunger += 1;
		if (hunger <= 0) hunger = 0;
		if (hunger >= 10) hunger = 10;
		happiness += 2;
		if (happiness <= 0) happiness = 0;
		if (happiness >= 10) happiness = 10;
	}
}
