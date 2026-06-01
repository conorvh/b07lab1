import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Polynomial 
{
    private double[] coefficients;
    private int[] exponents;

    public Polynomial()
    {
        coefficients = new double[0];
        exponents = new int[0];
    }

    public Polynomial(double[] input_coefficients)
    {
        int number_of_nonzero_terms = 0;

        for (int i = 0; i < input_coefficients.length; i++) {
            if (input_coefficients[i] != 0.0) {
                number_of_nonzero_terms++;
            }
        }

        coefficients = new double[number_of_nonzero_terms];
        exponents = new int[number_of_nonzero_terms];

        int next_index = 0;

        for (int i = 0; i < input_coefficients.length; i++) {
            if (input_coefficients[i] != 0.0) {
                coefficients[next_index] = input_coefficients[i];
                exponents[next_index] = i;
                next_index++;
            }
        }
    }

    public Polynomial(File input_file) throws FileNotFoundException
    {
        Scanner input = new Scanner(input_file);
        String line = input.nextLine();
        input.close();

        line = line.replace("-", "+-");
        String[] terms = line.split("\\+");

        double[] term_coefficients = new double[terms.length];
        int[] term_exponents = new int[terms.length];

        int number_of_terms = 0;
        int greatest_exponent = 0;

        for (int i = 0; i < terms.length; i++) {
            if (terms[i].length() != 0) {
                String term = terms[i];

                double coefficient;
                int exponent;

                if (term.contains("x")) {
                    String[] pieces = term.split("x");

              
                    if (pieces[0].equals("") || pieces[0].equals("+")) {
                        coefficient = 1.0;
                    }
                    else if (pieces[0].equals("-")) {
                        coefficient = -1.0;
                    }
                    else {
                        coefficient = Double.parseDouble(pieces[0]);
                    }

                    if (pieces.length == 1 || pieces[1].equals("")) {
                        exponent = 1;
                    }
                    else {
                        exponent = Integer.parseInt(pieces[1]);
                    }
                }
                else {
                    coefficient = Double.parseDouble(term);
                    exponent = 0;
                }

                term_coefficients[number_of_terms] = coefficient;
                term_exponents[number_of_terms] = exponent;
                number_of_terms++;

                if (exponent > greatest_exponent) {
                    greatest_exponent = exponent;
                }
            }
        }

        double[] dense_coefficients = new double[greatest_exponent + 1];

        for (int i = 0; i < number_of_terms; i++) {
            dense_coefficients[term_exponents[i]] += term_coefficients[i];
        }

        int number_of_nonzero_terms = 0;

        for (int i = 0; i < dense_coefficients.length; i++) {
            if (dense_coefficients[i] != 0.0) {
                number_of_nonzero_terms++;
            }
        }

        coefficients = new double[number_of_nonzero_terms];
        exponents = new int[number_of_nonzero_terms];

        int next_index = 0;

        for (int i = 0; i < dense_coefficients.length; i++) {
            if (dense_coefficients[i] != 0.0) {
                coefficients[next_index] = dense_coefficients[i];
                exponents[next_index] = i;
                next_index++;
            }
        }
    }
    
    public Polynomial add(Polynomial p2)
    {
        int greatest_exponent = Math.max(this.greatestExponent(), 
                                         p2.greatestExponent());

        double[] new_coefficients = new double[greatest_exponent + 1];

        for (int i = 0; i < this.coefficients.length; i++) {
            new_coefficients[this.exponents[i]] += this.coefficients[i];
        }

        for (int i = 0; i < p2.coefficients.length; i++) {
            new_coefficients[p2.exponents[i]] += p2.coefficients[i];
        }

        return new Polynomial(new_coefficients);
    }

    public Polynomial multiply(Polynomial p2)
    {
        int greatest_exponent = this.greatestExponent() 
                              + p2.greatestExponent();

        double[] new_coefficients = new double[greatest_exponent + 1];

        for (int i = 0; i < this.coefficients.length; i++) {
            for (int j = 0; j < p2.coefficients.length; j++) {
                int new_exponent = this.exponents[i] + p2.exponents[j];

                new_coefficients[new_exponent] += 
                    this.coefficients[i] * p2.coefficients[j];
            }
        }

        return new Polynomial(new_coefficients);
    }

    public double evaluate(double x)
    {
        double sum = 0.0;

        for (int i = 0; i < this.coefficients.length; i++) {
            sum = sum + Math.pow(x, this.exponents[i]) 
                      * this.coefficients[i];
        }

        return sum;
    }

    public boolean hasRoot(double x)
    {
        return this.evaluate(x) == 0.0;
    }

    public void saveToFile(String file_name) throws FileNotFoundException
    {
        PrintWriter output = new PrintWriter(file_name);

        if (this.coefficients.length == 0) {
            output.println("0");
        }
        else {
            for (int i = 0; i < this.coefficients.length; i++) {
                if (i > 0 && this.coefficients[i] > 0) {
                    output.print("+");
                }

                output.print(formatCoefficient(this.coefficients[i]));

                if (this.exponents[i] != 0) {
                    output.print("x");
                    output.print(this.exponents[i]);
                }
            }

            output.println();
        }

        output.close();
    }

    private int greatestExponent()
    {
        if (this.exponents.length == 0) {
            return 0;
        }

        return this.exponents[this.exponents.length - 1];
    }

    private String formatCoefficient(double coefficient)
    {
        if (coefficient == (long) coefficient) {
            return Long.toString((long) coefficient);
        }

        return Double.toString(coefficient);
    }
}

