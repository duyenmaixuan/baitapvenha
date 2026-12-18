package Bai3.bai2;

public class Mypolynomial {
    private double[] coeffs;
    public Mypolynomial(double... coeffs){
        this.coeffs = coeffs;
    }
    public int getDegree(){
        return  coeffs.length - 1;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = coeffs.length - 1; i >= 0; i--){
            if (i < coeffs.length -1){
                sb.append(coeffs[i] >= 0 ? "+" : "");
            }
            if (i == 0){
                sb.append(coeffs[i]);
            }
            else if (i == 1){
                sb.append(coeffs[i]).append("x");
            }
            else{
                sb.append(coeffs[i]).append("x^").append(i);
            }
        }
        return sb.toString();
    }
    public double evaluate(double x){
        double result = 0.0;
        double xPower = 1.0;
        for (int i = 0; i < coeffs.length; i++){
            result += coeffs[i] * xPower;
            xPower *= x;
        }
        return result;
    }
    public Mypolynomial add(Mypolynomial right){
        int maxLen = Math.max(this.coeffs.length, right.coeffs.length);
        double[] newCoeffs = new double[maxLen];
        for (int i = 0; i < maxLen; i++){
            double a = (i < this.coeffs.length) ? this.coeffs[i] : 0.0;
            double b = (i < right.coeffs.length) ? right.coeffs[i] : 0.0;
            newCoeffs[i] = a + b;
        }
        this.coeffs = newCoeffs;
        return this;
    }
    public Mypolynomial multiply(Mypolynomial right){
        int newLen = this.coeffs.length + right.coeffs.length -1;
        double[] newCoeffs = new double[newLen];
        for (int i = 0; i < this.coeffs.length; i++){
            for (int j = 0; j < right.coeffs.length; j++){
                newCoeffs[i + j] += this.coeffs[i] * right.coeffs[j];
            }
        }
        this.coeffs = newCoeffs;
        return  this;
    }
}
