package spel;
public class Spel {
    public static void main(String[] args) {
    int vinst = 0;
    int plats = 0;
    int plats2 = 0;
        while(plats <= 100 && plats2 <= 100){
        int tärning = (int)(Math.random() * 6 + 1);
            System.out.println("tärning " + " = " + tärning); 
     plats = plats + tärning;
        System.out.println("spelar 1 står nu på ruta " + plats);
       
        tärning = (int)(Math.random() * 6 + 1);
            System.out.println("tärning " + " = " + tärning); 
     plats2 = plats2 + tärning;
     
        System.out.println("spelar 2 står nu på ruta " + plats2);
            if (plats>=100) 
            {
                break;
            } 
            if (plats == 60) 
            {
                System.out.println("du måste gå bak 20 steg");
              plats=plats-20;
            } 
            if (plats == 30) 
            {
                System.out.println("dufår gå fram 15 steg");
                plats=plats+15;
            }
             if (plats2>=100) 
            {
                break;
            } 
            if (plats2 == 60) 
            {
                System.out.println("du måste gå bak 20 steg");
              plats2=plats2-20;
            } 
            if (plats2 == 30) 
            {
                System.out.println("dufår gå fram 15 steg");
                plats2=plats2+15;
            }
       }  
        System.out.println("du van");
}
}