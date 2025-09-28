import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Driver {
	public static void main(String [] args) {
		Polynomial p = new Polynomial();
		System.out.println(p.evaluate(3));
		double [] c1 = {5, 6, 8};
		int [] e1 = {0, 3, 5};
		Polynomial p1 = new Polynomial(c1, e1);
		double [] c2 = {-2, 3, 1};
		int [] e2 = {1, 3, 4};
		Polynomial p2 = new Polynomial(c2, e2);
		Polynomial s = p1.add(p2);
		System.out.println("s(1) = " + s.evaluate(1));
		if(s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");
		
		Polynomial m = p1.multiply(p2);
		System.out.println("m(1) = " + m.evaluate(1));
		
		 try {
	            File myPoly = new File("myPoly.txt");
	            if (myPoly.createNewFile()) {
	                System.out.println("File created: " + myPoly.getName());
	            }	            
	            FileWriter writer = new FileWriter("myPoly.txt");
	            writer.write("5-3x2+7x8");
	            writer.close();
	            
	            Polynomial p3 = new Polynomial(myPoly);
	            
	            p3.saveToFile("myPoly2.txt");
	            
	            BufferedReader reader = new BufferedReader(new FileReader("myPoly2.txt"));
				String line = reader.readLine();
				System.out.println(line);
	        } 
		 
		 
		 
		 
		 catch (IOException e) {
	            e.printStackTrace();
	        }
		
	}
}