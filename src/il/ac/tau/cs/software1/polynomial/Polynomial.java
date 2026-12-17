package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double [] polynomial_arr;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.polynomial_arr = new double [1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.polynomial_arr = new double [coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.polynomial_arr[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = polynomial_arr.length - 1; i >= 0; i--) {
			if (polynomial_arr[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= polynomial_arr.length) {
			return 0.0;
		}
		return polynomial_arr[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n>= this.polynomial_arr.length){
			double [] new_polynomial_arr = new double [n+1];
			for (int i = 0 ; i<this.polynomial_arr.length; i++){
				new_polynomial_arr[i] = this.polynomial_arr[i];
			}
			this.polynomial_arr = new_polynomial_arr;
			
		}
		this.polynomial_arr[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int n = this.polynomial_arr.length;
		int m = polynomial.polynomial_arr.length;
		Polynomial bigger;
		if (n>=m){
			bigger = this;
		} else{
			bigger = polynomial;
		}
		double [] add = new double [bigger.polynomial_arr.length];
		for (int i = 0; i<Math.min(n,m) ; i++){
			add[i] = this.polynomial_arr[i] + polynomial.polynomial_arr[i];
		} 
		for (int i = Math.min(m,n); i<bigger.polynomial_arr.length;i++){
			add[i] = bigger.polynomial_arr[i];
		}
		Polynomial add_polynomial = new Polynomial(add);
		return add_polynomial;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double [] multiply = new double [this.polynomial_arr.length];
		for (int i = 0; i<this.polynomial_arr.length ; i++){
			multiply[i] = this.polynomial_arr[i]*a;
		} 
		Polynomial multiply_polynomial = new Polynomial(multiply);
		return multiply_polynomial;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for (int i = 0;i<this.polynomial_arr.length;i++){
			result += this.polynomial_arr[i]*(Math.pow(x,i));
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.polynomial_arr.length == 1){
			return new Polynomial();
		}
		double [] derivative = new double [this.polynomial_arr.length -1];
		for(int i = 1; i<this.polynomial_arr.length;i++){
			derivative[i-1] = this.polynomial_arr[i]*i;
		}
		Polynomial polynomial_derivative = new Polynomial(derivative);
		return polynomial_derivative;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		return (this.getFirstDerivation().computePolynomial(x) == 0) && (this.getFirstDerivation().getFirstDerivation().computePolynomial(x) !=0);
	}
}
