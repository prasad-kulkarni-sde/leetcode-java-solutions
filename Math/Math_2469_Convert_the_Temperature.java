package Math;

/*
*
* You are given a non-negative floating point number rounded to two decimal places celsius, that denotes the temperature in Celsius.

You should convert Celsius into Kelvin and Fahrenheit and return it as an array ans = [kelvin, fahrenheit].

Return the array ans. Answers within 10-5 of the actual answer will be accepted.
*
* I did it on my own*/

class Solution2469{
    public double[] convertTemperature(double celsius) {
        double[] new_double= new double[2];
        new_double[0]= celsius + 273.15;
        new_double[1]= celsius * 1.80 + 32.00;
        return new_double;
    }
}
public class Math_2469_Convert_the_Temperature {
    public static void main(String[] args) {
     double celsius = 36.50;
     Solution2469 sol= new Solution2469();
        double []abc= sol.convertTemperature(celsius);
        for (double d: abc){
            System.out.print(d+" ");
        }
    }
}
