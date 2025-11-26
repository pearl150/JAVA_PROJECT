package com.ncu;
import java.util.Scanner;
public class Complex {
    int real;
    int imag;
    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }
    Complex add(Complex c) {
        return new Complex(this.real + c.real, this.imag + c.imag);
    }
    Complex subtract(Complex c) {
        return new Complex(this.real - c.real, this.imag - c.imag);
    }
    Complex multiply(Complex c) {
        int realPart = (this.real * c.real) - (this.imag * c.imag);
        int imagPart = (this.real * c.imag) + (this.imag * c.real);
        return new Complex(realPart, imagPart);
    }
    void display() {
        if (imag >= 0)
            System.out.println(real + " + " + imag + "i");
        else
            System.out.println(real + " - " + (-imag) + "i");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter real part of first complex number: ");
        int r1 = scanner.nextInt();
        System.out.print("Enter imaginary part of first complex number: ");
        int i1 = scanner.nextInt();
        System.out.print("Enter real part of second complex number: ");
        int r2 = scanner.nextInt();
        System.out.print("Enter imaginary part of second complex number: ");
        int i2 = scanner.nextInt();
        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);
        Complex sum = c1.add(c2);
        Complex diff = c1.subtract(c2);
        Complex prod = c1.multiply(c2);
        System.out.print("Sum: ");
        sum.display();
        System.out.print("Difference: ");
        diff.display();
        System.out.print("Product: ");
        prod.display();
        scanner.close();
    }
}