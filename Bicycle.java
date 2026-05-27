package exam;

public class Bicycle extends Vehicle {
	
	public int gear;
	public int speed=0;
	
	public Bicycle (String owner, int gear) {
		super(owner);
		this.gear=gear;
	}
	
	@Override
	public void accelerate(int deltaSpeed){
		
		if (deltaSpeed >= -speed) {
			speed += deltaSpeed;
	}}
	
	public void gearup() {
		if (gear<21) {
			gear = gear+1;
		}
	}
	
	public void geardown() {
		if (gear>1) {
			gear=gear+1;
		}
	}
	
}
