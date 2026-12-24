package il.ac.tau.cs.software1.polynomial;

public class Polynomial {

	private double[] polynomial;

	public Polynomial() {
		this.polynomial = new double[0];
	}

	public Polynomial(double[] coefficients) {
		this.polynomial = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++) {
			this.polynomial[i] = coefficients[i];
		}
	}

	public int getDegree() {
		if (this.polynomial.length != 0) {
			for (int i = this.polynomial.length - 1; i >= 0; i--) {
				if (this.polynomial[i] != 0) {
					return i;
				}
			}
		}
		return 0;
	}

	public double getCoefficient(int n) {
		if (n < this.polynomial.length) {
			return this.polynomial[n];
		}
		return 0.0;
	}

	public void setCoefficient(int n, double c) {
		if (n >= this.polynomial.length){
			double[] larger = java.util.Arrays.copyOf(this.polynomial, n+1);
			larger[n] = c;
			this.polynomial = larger;
		}
		else{
			this.polynomial[n] = c;
		}
	}

	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(polynomial.getDegree(), this.getDegree());
		double[] resultdouble = new double[maxDegree+1];
		for (int i = 0; i <= maxDegree; i++){
			resultdouble[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial newPolynomial = new Polynomial(resultdouble);
		return newPolynomial;
	}

	public Polynomial multiply(double a) {
		int degree = this.getDegree();
		double[] resultdouble = new double[degree+1];
		for (int i = 0; i <= degree; i++){
			resultdouble[i] = this.getCoefficient(i)*a;
		}
		Polynomial newPolynomial = new Polynomial(resultdouble);
		return newPolynomial;
	}

	public double computePolynomial(double x) {
		int degree = this.getDegree();
		double result =  0;
		for (int i = 0; i <= degree; i++){
			result += this.getCoefficient(i) * Math.pow(x, i);
		}
		return result;
	}

	public Polynomial getFirstDerivation() {
		int degree = this.getDegree();
		double[] result =  new double[degree];
		for (int i = 0; i < degree; i++){
			result[i] = (i+1)*this.getCoefficient(i+1);
		}
		if (degree == 0){
			return new Polynomial();
		}
		Polynomial firstDerivation = new Polynomial(result);
		return firstDerivation;
	}

	public boolean isExtrema(double x) {
		Polynomial firstDerivation = this.getFirstDerivation();
		Polynomial secondDerivation = firstDerivation.getFirstDerivation();
		if ((firstDerivation.computePolynomial(x) == 0) && (secondDerivation.computePolynomial(x) != 0)){
			return true;
		}
		return false;
	}
}
