package firstProj;

public interface Interface {

	int num = 10;
	
	public int returnSomething();
}

class ImplementingInterface implements Interface{

	@Override
	public int returnSomething() {
		return 1;
		
	}
	
}