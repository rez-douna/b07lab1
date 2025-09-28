import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class Polynomial{
	public double [] coefs;
	public int [] exp;
	
	public Polynomial(){
		coefs = new double[1];
		exp = new int[1];
		}
	
	public Polynomial(double [] coefficient, int [] exponent){
		this.coefs = coefficient;
		this.exp = exponent;
	}
	
	public Polynomial(File poly_file) {
		try {
			BufferedReader reader = new BufferedReader(new FileReader(poly_file));
			String line = reader.readLine();
			String new_line = new String();
			
			for(int i=0; i<line.length(); i++) {
				if (line.charAt(i) == '+' || line.charAt(i) == '-') {
					new_line += " " + line.charAt(i);
					
				}
				else {
					new_line += line.charAt(i);
				}
				
				
				
			}
			
			String [] split_s = new_line.split(" ");
			int k = 0;
			this.coefs = new double[split_s.length];
			this.exp = new int[split_s.length];
			for (String x:split_s) {
				if(x.length() > 1) {
					String [] split_x = x.split("x");
					if(split_x[0] == "") {
						this.coefs[k] = 1;
					}
					else {
						this.coefs[k] = Double.parseDouble(split_x[0]);
					}
					this.exp[k] = Integer.parseInt(split_x[1]);
				}
				else {
					this.coefs[k] = Double.parseDouble(x);
					this.exp[k] = 0;
				}
				k++;
			}
			
			
			
			
			reader.close();
		}
		catch (IOException e) {
	        e.printStackTrace(); 
	    }
			
	}

	public int search(int [] arr, int j, int k) {
		for(int i=0; i<k; i++) {
			if (arr[i] == j)
				return i;
		}
		return(-1);
	}
	public Polynomial add(Polynomial ToAdd) {
		Polynomial result = new Polynomial();
		result.coefs = new double[this.coefs.length + ToAdd.coefs.length];
		result.exp = new int[this.exp.length + ToAdd.coefs.length];
		
		for(int i=0; i<this.coefs.length; i++) {
			result.coefs[i] = this.coefs[i];
			result.exp[i] = this.exp[i];
		}
		
		int k = 0;
		for(int j=0; j<ToAdd.coefs.length; j++) {
			if(search(result.exp, ToAdd.exp[j], k) == -1) {
				result.exp[this.exp.length + k] = ToAdd.exp[j];
				result.coefs[this.exp.length + k] = ToAdd.coefs[j];
				k++;
			}
			else {
				result.coefs[search(result.exp, ToAdd.exp[j], result.exp.length)] += ToAdd.coefs[j];
				
			}
		}
		
		
		return(result);
	}
	public double evaluate(double x) {
		double eval = 0;
		for (int i=0; i<coefs.length; i++) {
			eval = eval + (Math.pow(x, exp[i]))*coefs[i];
		}
		return(eval);
	}
	public boolean hasRoot(double x) {
		if(evaluate(x) == 0) {
			return(true);
		}
		return(false);
	}
	
	public Polynomial multiply(Polynomial ToMult) {
		Polynomial product = new Polynomial();
		product.coefs = new double[this.coefs.length * ToMult.coefs.length];
		product.exp = new int[this.exp.length * ToMult.exp.length];
		
		int k = 0;
		
		for(int i=0; i<this.coefs.length; i++) {
			for(int j=0; j<ToMult.coefs.length; j++) {
				int power = search(product.exp, this.exp[i]+ToMult.exp[j], k);
				if(power == -1) {
					product.exp[k] = this.exp[i]+ToMult.exp[j];
					product.coefs[k] = this.coefs[i]*ToMult.coefs[j];
					k++;
				}
				else {
					product.coefs[power] += this.coefs[i]*ToMult.coefs[j];
				}
			}
		}
		return(product);
	}
	
	public void saveToFile(String fileName) {
        String content = new String();
        
        for (int i=0; i<this.coefs.length; i++) {
        	if (exp[i] == 0) {
        		content += coefs[i];
        	}
        	else if(coefs[i] > 0) {
        		content += "+" + coefs[i] + "x" + exp[i];
        	}
		else {
			content += coefs[i] + "x" + exp[i];
		}
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write(content);
        } 
        catch (IOException e) {
        	e.printStackTrace();
        }	
		
		
		
	}
	
}