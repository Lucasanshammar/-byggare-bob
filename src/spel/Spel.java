package spel;

import java.util.Scanner;

public class Spel {
    public static void main(String[] args) {
      
        Scanner input = new Scanner(System.in);
    int vinst = 0;
    int plats = 0;
    int plats2 = 0;
        System.out.println("vad heter spelare 1?");
        String namn = input.nextLine();
        System.out.println("vad heter spelare 2?");
        String namn2 = input.nextLine();
    
    
        while(plats <= 100 && plats2 <= 100){
        int tärning = (int)(Math.random() * 6 + 1);
            System.out.println("tärning " + " = " + tärning); 
     plats = plats + tärning;
        System.out.println("spelar 1 står nu på ruta " + plats);
       
        tärning = (int)(Math.random() * 6 + 1);
            System.out.println("tärning " + " = " + tärning); 
     plats2 = plats2 + tärning;
     
        System.out.println(namn + " står nu på ruta " + plats2);
            if (plats>=100) 
            {
                break;
            } 
            if (plats == 60) 
            {
                System.out.println(namn + " måste gå bak 20 steg");
              plats=plats-20;
            } 
            if (plats == 30) 
            {
                System.out.println(namn +" får gå fram 15 steg");
                plats=plats+15;
            }
            if (plats2>=100) 
            {
                break;
            } 
            if (plats2 == 60) 
            {
                System.out.println(namn2 + " måste gå bak 20 steg");
              plats2=plats2-20;
            } 
            if (plats2 == 30) 
            {
                System.out.println(namn2 +" får gå fram 15 steg");
                plats2=plats2+15;
            }
            if (plats >= 100) 
            {
                System.out.println(namn + " van");
            }
            else
            {
                System.out.println(namn2 + " van");
            }
        }
}
}