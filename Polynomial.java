class Polynomial{
	double [] coefs = new double[20];
	
	public Polynomial(){
		for(int i=0;i<20;i++){
			coefs[i] = 0;
		}
	}
	public Polynomial(double [] coefficient){
		for (int i=0; i<coefficient.length; i++) {
			coefs[i] = coefficient[i];
		}
		for (int i=coefficient.length; i<20; i++) {
			coefs[i] = 0;
		}
	}
	public Polynomial add(Polynomial ToAdd) {
		Polynomial result = new Polynomial();
		for (int i=0; i<20; i++) {
			result.coefs[i] = coefs[i] + ToAdd.coefs[i];
		}
	return(result);
	}
	public double evaluate(double x) {
		double eval = 0;
		for (int i=0; i<20; i++) {
			eval = eval + (Math.pow(x, i))*coefs[i];
		}
		return(eval);
	}
	public boolean hasRoot(double x) {
		if(evaluate(x) == 0) {
			return(true);
		}
		return(false);
	}
		
}