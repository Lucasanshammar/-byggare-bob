package spel;
public class Spel {
    public static void main(String[] args) {
    int vinst = 0;
    int plats = 0;
        while(plats <= 100){
        int tärning = (int)(Math.random() * 6 + 1);
            System.out.println("tärning " + " = " + tärning); 
     plats = plats + tärning;
        System.out.println("du står nu på ruta " + plats);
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
       }  
        System.out.println("du van");
}
}