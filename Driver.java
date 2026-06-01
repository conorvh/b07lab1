import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Driver {
	public static void main(String [] args) throws FileNotFoundException {
		

		Polynomial p = new Polynomial();
		System.out.println("Testing zero polynomial:");
		System.out.println("p(3) = " + p.evaluate(3));
		System.out.println();

	
		double [] c1 = {6, 0, 0, 5};
		Polynomial p1 = new Polynomial(c1);

		double [] c2 = {0, -2, 0, 0, -9};
		Polynomial p2 = new Polynomial(c2);

		System.out.println("Testing array constructor and evaluate:");
		System.out.println("p1(2) = " + p1.evaluate(2));
		System.out.println("p2(2) = " + p2.evaluate(2));
		System.out.println();

	
		Polynomial s = p1.add(p2);

		System.out.println("Testing add:");
		System.out.println("s(0.1) = " + s.evaluate(0.1));

		if (s.hasRoot(1))
			System.out.println("1 is a root of s");
		else
			System.out.println("1 is not a root of s");

		System.out.println();

	
		Polynomial product = p1.multiply(p2);

		System.out.println("Testing multiply:");
		System.out.println("product(2) = " + product.evaluate(2));
		System.out.println();

		PrintWriter inputFile = new PrintWriter("filePolynomial.txt");
		inputFile.println("5-3x2+7x8");
		inputFile.close();

	
		Polynomial fromFile = new Polynomial(new File("filePolynomial.txt"));

		System.out.println("Testing File constructor:");
		System.out.println("fromFile(1) = " + fromFile.evaluate(1));
		System.out.println("fromFile(2) = " + fromFile.evaluate(2));
		System.out.println();


		product.saveToFile("savedProduct.txt");
		fromFile.saveToFile("savedPolynomial.txt");

		System.out.println("Testing saveToFile:");
		System.out.println("product was saved to savedProduct.txt");
		System.out.println("fromFile was saved to savedPolynomial.txt");
	}
}