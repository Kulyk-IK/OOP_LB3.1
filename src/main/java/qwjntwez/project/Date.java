package qwjntwez.project;

import java.util.Scanner;

public class Date extends Triad {
    private static final int DAYS_IN_MONTH = 31;
    private static final int MONTHS_IN_YEAR = 12;

    public Date(){
    }

    public Date(int d, int m, int y) {
        super(normalizeD(d,m), normalizeM(d,m,y), normalizeY(d,m,y));
    }

    public Date(Date date) {
        this(date.getA(), date.getB(), date.getC());
    }

    private static int normalizeD(int d, int m) {
        m += (d - 1) / DAYS_IN_MONTH;
        d  = (d - 1) % DAYS_IN_MONTH + 1;
        return d;
    }

    private static int normalizeM(int d, int m, int y) {
        m += (d - 1) / DAYS_IN_MONTH;
        m  = (m - 1) % MONTHS_IN_YEAR + 1;
        return m;
    }

    private static int normalizeY(int d, int m, int y) {
        m += (d - 1) / DAYS_IN_MONTH;
        y += (m - 1) / MONTHS_IN_YEAR;
        return y;
    }

    @Override
    public void init(int d, int m, int y) {
        setA(normalizeD(d, m));
        setB(normalizeM(d, m, y));
        setC(normalizeY(d, m, y));
    }

    public void read(Scanner input) {
        System.out.println("Enter day: ");
        int d = input.nextInt();
        System.out.println("Enter month: ");
        int m = input.nextInt();
        System.out.println("Enter year: ");
        int y = input.nextInt();

        init(d, m, y);
    }

    public void display() {
        System.out.println(toString());
    }

    public void incrementDay() {
        incrementNDays(1);
    }

    public void incrementMonth() {
        init(super.getA(), super.getB() + 1, super.getC());
    }

    public void incrementYear() {
        init(super.getA(), super.getB(), super.getC() + 1);
    }

    public void incrementNDays(int n) {
        init(super.getA() + n, super.getB(), super.getC());
    }

    @Override
    public String toString() {
        return String.format("%02d.%02d.%d", super.getA(), super.getB(), super.getC());
    }

    public int getDAYS_IN_MONTH() {
        return DAYS_IN_MONTH;
    }

    public int getMONTHS_IN_YEAR() {
        return MONTHS_IN_YEAR;
    }
}