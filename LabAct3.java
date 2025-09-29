/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package brian;
import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Student
 */
public class LabAct3 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //problem 1
        Scanner input = new Scanner(System.in);
        System.out.println("Input an Angle in Degrees");
        int degrees = input.nextInt();
        double radians = Math.toRadians(degrees);

        System.out.println("Choose a Function");
        System.out.println("1:Sine");
        System.out.println("2:Cosine");
        System.out.println("3:Tangent");
        System.out.println("4:All function");
        int A = input.nextInt();

        switch (A) {
            case 1:
                System.out.println(Math.sin(radians));
                break;
            case 2:
                System.out.println(Math.cos(radians));
                break;
            case 3:
                System.out.println(Math.tan(radians));
                break;
            case 4:
                System.out.println(Math.sin(radians));
                System.out.println(Math.cos(radians));
                System.out.println(Math.tan(radians));
                break;
            default:
                System.out.println("Invalid Selection. Please choose 1, 2, 3, and 4");
        }
           //Why do we need to convert angles from degrees to radians?
            //We convert degrees to radians because Java’s trigonometric methods require radians as input.
            //What makes tangent undefined at certain angles?
            //Tangent is undefined at angles where cosine equals zero, since division by zero is not possible.
            //How could you modify this program to also calculate reciprocal functions (cosecant, secant, cotangent)?
            //The program can be modified to calculate reciprocal functions by adding options for cosecant, secant, and cotangent, which are defined as the reciprocals of sine, cosine, and tangent, with checks for division by zero.

        //problem 2 
        System.out.println("Input an Angle in Degrees");
        int angle = input.nextInt();
        String y = "sine";
        String x = "cosine";
        String z = "tangent";

        angle %= 360;
        int quadrant = 0;
        if (angle > 0 && angle < 90) {
            quadrant = 1;
        } else if (angle > 90 && angle < 180) {
            quadrant = 2;
        } else if (angle > 180 && angle < 270) {
            quadrant = 3;
        } else if (angle > 270 && angle < 360) {
            quadrant = 4;
        }
        switch (angle) {
            case 0:
            case 360:
                System.out.println("Positive axis");
                break;
            case 90:
                System.out.println("On the positive y-axis (90°), +, 0, undefined");
                break;
            case 180:
                System.out.println("On the negative x-axis (180°), 0, -, 0");
                break;
            case 270:
                System.out.println("On the negative y-axis (270°), -, 0, undefined");
                break;

        }
        switch (quadrant) {
            case 1:
                System.out.println("location: Quadrant 1");
                System.out.println(x + ":+");
                System.out.println(y + ":+");
                System.out.println(z + ":+");
                break;
            case 2:
                System.out.println("location: Quadrant 2");
                System.out.println(x + ":-");
                System.out.println(y + ":+");
                System.out.println(z + ":-");
                break;
            case 3:
                System.out.println("location: Quadrant 3");
                System.out.println(x + ":-");
                System.out.println(y + ":-");
                System.out.println(z + ":-");
                break;
            case 4:
                System.out.println("Location: Quadrant 4");
                System.out.println(x + ":+");
                System.out.println(y + ":-");
                System.out.println(z + ":-");
                break;
        }
            //Why is it to normalize angles before determining their quadrant?
            //It is important to normalize angles before determining their quadrant.
            //How does the sign of trigonometric functions change across different quadrants?
            //Sine, cosine, tangent change sign depending on the quadrant sine is positive in I and II, cosine in i and IV and tangent in I and III.
            //What would happen if a user entered values that dont form a valid right triangle?
            //On the axes, some function are zero while others are undefined due to division by zero.

        //problem 3   
        System.out.println("Which element do you know?");
        System.out.println("1:two sides");
        System.out.println("2:one side and one angle");
        int choice = input.nextInt();
        switch (choice) {
            case 1:
                System.out.println("what are the sides?");
                System.out.println("side a:");
                double a = input.nextDouble();
                System.out.println("side b:");
                double b = input.nextDouble();
                if (a <= 0 || b <= 0) {
                    System.out.println("Error: Side lengths must be positive!");
                    return;
                }
                double c = Math.sqrt(a * a + b * b);
                double angleA = Math.toDegrees(Math.atan(a / b));
                double angleB = Math.toDegrees(Math.atan(b / a));
                double area = 0.5 * a * b;

                System.out.println("triangle information");
                System.out.println("side a:" + a);
                System.out.println("side b:" + b);
                System.out.println("side c:" + c);
                System.out.println("Angle A:" + angleA);
                System.out.println("Angle B:" + angleB);
                System.out.println("area:" + area);
            case 2:
                System.out.println("Enter the known side:");
                double a1 = input.nextDouble();
                if (a1 <= 0) {
                    System.out.println("Error: Side must be positive!");
                    return;
            
                }

                System.out.println("Enter known angle:");
                double Angle = input.nextDouble();
                if (Angle <= 0 || Angle >= 90) {
                    System.out.println("Error: Angle must be between 0 and 90 degrees.");
                    return;
                }
                double B = 90 - Angle;
                double C = 90;
                double c1 = a1 / Math.sin(Math.toRadians(Angle));
                double b1 = c1 / Math.sin(Math.toRadians(B));
                double area1 = 0.5 * a1 * b1;

                System.out.println("triangle information");
                System.out.println("side a:" + a1);
                System.out.println("side b:" + b1);
                System.out.println("side c:" + c1);
                System.out.println("Angle A:" + Angle);
                System.out.println("Angle B:" + B);
                System.out.println("Angle C:" + C);
                System.out.println("area:" + area1);
                break;

        }
          //Why must we validate that angles in a right triangle are less than 90°?
            //We must validate that angles in a right triangle are less than 90° because, by definition, a right triangle has exactly one 90° angle and the other two must each be acute (less than 90°).
            //How does your program handle the different cases of known values?
            //The program handles different cases of known values by checking the user’s input (such as two sides or one side and one angle) and applying the appropriate trigonometric formulas to compute the missing sides and angles.
            //What would happen if a user entered values that don't form a valid right triangle?
            //If a user entered values that don’t form a valid right triangle, the program would either produce incorrect results or run into mathematical errors (like square roots of negative numbers or division by zero), so input validation is needed to catch such cases.

        //Problem 4
        System.out.println("Enter an angle in degree");
        double angleDeg = input.nextDouble();
        double angleRad = Math.toRadians(angleDeg);

        double sin = Math.sin(angleRad);
        double cos = Math.cos(angleRad);
        double tan = Math.tan(angleRad);
        double sec = 1 / cos;
        double sin2 = Math.sin(2 * angleRad);
        double tolerance = 1e-6;
        //Identity 1
        double lhs = Math.pow(sin, 2) + Math.pow(cos, 2);
        double rhs = 1.0;
        //Identity 2
        double lhs2 = 1 + Math.pow(tan, 2);
        double rhs2 = Math.pow(sec, 2);
        //Identity 3
        double lhs3 = sin2;
        double rhs3 = 2 * sin * cos;
        System.out.println("\nChoose identity to verify:");
        System.out.println("1 - sin²θ + cos²θ = 1");
        System.out.println("2 - 1 + tan²θ = sec²θ");
        System.out.println("3 - sin(2θ) = 2sinθcosθ");

        int choice1 = input.nextInt();

        switch (choice1) {
            case 1:
                if (Math.abs(lhs - rhs) < tolerance) {
                    System.out.println("The identity sin²θ + cos²θ = 1 holds true.");
                } else {
                    System.out.println("The identity sin²θ + cos²θ = 1 does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs - rhs));
                }
                System.out.println("lhs = " + lhs + " rhs = " + rhs);
                break;

            case 2:
                if (Math.abs(lhs2 - rhs2) < tolerance) {
                    System.out.println("The identity 1 + tan²θ = sec²θ holds true.");
                } else {
                    System.out.println("The identity 1 + tan²θ = sec²θ does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs2 - rhs2));
                }
                System.out.println("lhs = " + lhs2 + " rhs = " + rhs2);
                break;

            case 3:
                if (Math.abs(lhs3 - rhs3) < tolerance) {
                    System.out.println("The identity sin(2θ) = 2sinθcosθ holds true.");
                } else {
                    System.out.println("The identity sin(2θ) = 2sinθcosθ does NOT hold true.");
                    System.out.println("Difference: " + Math.abs(lhs3 - rhs3));
                }
                System.out.println("lhs = " + lhs3 + " rhs = " + rhs3);
                break;

            default:
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
        }
        //Why do we need a tolerance when comparing floating-point values?
        //We need a tolerance when comparing floating-point values because small rounding errors can cause two numbers that should be equal to appear slightly different.
        //Which identity might be most susceptible to floating-point precision issues and why?
        //Identities involving subtraction, such as sin²θ + cos²θ = 1, are most susceptible to floating-point precision issues because small errors in sine and cosine can make the result deviate from 1.
        //How could you extend this program to verify more complex identities?
        //The program could be extended to verify more complex identities by adding more trigonometric formulas, like double-angle or sum-to-product identities, and checking them with a tolerance for equality.

        //Problem 5
        System.out.println("Enter amplitude:");
        double amp = input.nextDouble();
        System.out.println("Enter frequency(Hz):");
        double Hz = input.nextDouble();
        System.out.println("Enter phase shift(degree):");
        double psD = input.nextDouble();
        System.out.println("Enter time(seconds):");
        double time = input.nextDouble();

        double psR = Math.toRadians(psD);
        double omega = 2 * Math.PI * Hz;
        double Y = amp * Math.sin(omega * time + psR);

        System.out.printf("%nInstantaneous value at t=%.4fs: %.4f%n", time, Y);
        double Angle = (omega * time + psR) % (2 * Math.PI);

        if (Angle < 0) {
            Angle += 2 * Math.PI;
        }

        int waveState;
        if (Math.abs(Math.sin(Angle) - 1.0) < tolerance) {
            waveState = 1;
        } else if (Math.abs(Math.sin(Angle) + 1.0) < tolerance) {
            waveState = 2;
        } else if (Math.abs(Math.sin(Angle)) < tolerance) {
            waveState = 3;
        } else {
            waveState = 4;
        }

        switch (waveState) {
            case 1:
                System.out.println("The wave is at a PEAK.");
                break;
            case 2:
                System.out.println("The wave is at a TROUGH.");
                break;
            case 3:
                System.out.println("The wave is at a ZERO-CROSSING.");
                break;
            case 4:
                System.out.println("The wave is at a general position (not exactly peak/trough/zero).");
                break;
            default:
                System.out.println("Unknown wave state.");
                break;
        //How did you determine if the wave is at a peak or trough?
        //A peak or trough is found where the slope is zero and checked as a maximum or minimum.
        //What mathematical approach did you use to find the next peak?
        //The next peak is found by adding one full period to the current peak.
        //How would you modify this program to handle non-sinusoidal waves?
        //Non-sinusoildal waves need their own formulas or numerical methods to find peak.
        }
    }

}

