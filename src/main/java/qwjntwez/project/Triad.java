package qwjntwez.project;

import java.util.Scanner;

public class Triad {
    private int a;
    private int b;
    private int c;

    public Triad(){}

    public Triad(int a, int b, int c) {
        init(a,b,c);
    }

    public Triad(Triad triad) {
        init(triad.getA(), triad.getB(), triad.getC());
    }

    public void init(int a, int b, int c){
        setA(a);
        setB(b);
        setC(c);
    }

    public void read(Scanner input){
        System.out.println("Enter a: ");
        this.a = input.nextInt();

        System.out.println("Enter b: ");
        this.b = input.nextInt();

        System.out.println("Enter c: ");
        this.c = input.nextInt();
    }

    public void display() {
        System.out.println(toString());
    }

    public void incrementA() {
        this.a++;
    }

    public void incrementB() {
        this.b++;
    }

    public void incrementC() {
        this.c++;
    }

    public void incrementAll() {
        this.a++;
        this.b++;
        this.c++;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    @Override
    public String toString() {
        return "TriadImpl{" +
                "a=" + a +
                ", b=" + b +
                ", c=" + c +
                '}';
    }
}