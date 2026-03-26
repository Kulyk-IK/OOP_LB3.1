package qwjntwez.project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Triad triad = new Triad();
        Date date = new Date();

        while(true) {
            displayMenu();
            System.out.println("Make a choice: ");
            int menuChoice =  input.nextInt();

            switch (menuChoice){
                case 1: {
                    triad.read(input);
                    break;
                }
                case 2:{
                    System.out.println("""
                            1.Increase a.
                            2.Increase b.
                            3.Increase c.
                            4.Increase all.
                            """);
                    int case2Choice = input.nextInt();
                    switch (case2Choice) {
                        case 1: {
                            triad.incrementA();
                            break;
                        }
                        case 2:{
                            triad.incrementB();
                            break;
                        }
                        case 3:{
                            triad.incrementC();
                            break;
                        }
                        case 4:{
                            triad.incrementAll();
                            break;
                        }
                    }
                    break;
                }
                case 3:{
                    triad.display();
                    break;
                }
                case 4:{
                    date.read(input);
                    break;
                }
                case 5:{
                    System.out.println("""
                            1.Increase day.
                            2.Increase month.
                            3.Increase year.
                            4.Increase by n.
                            """);
                    int case5Choice = input.nextInt();
                    switch (case5Choice) {
                        case 1: {
                            date.incrementDay();
                            break;
                        }
                        case 2:{
                            date.incrementMonth();
                            break;
                        }
                        case 3:{
                            date.incrementYear();
                            break;
                        }
                        case 4:{
                            System.out.println("Enter 'n': ");
                            int n = input.nextInt();
                            date.incrementNDays(n);
                            break;
                        }
                    }
                    break;
                }
                case 6:{
                    date.display();
                    break;
                }
                case 0:{
                    return;
                }
            }
        }
    }

    public static void displayMenu(){
        System.out.println("""
                ======================
                1.Enter triad.
                2.Increase triad by 1.
                3.Display triad.
                4.Enter date.
                5.Increase date.
                6.Display date.
                0.Exit.
                ======================
                """);
    }
}