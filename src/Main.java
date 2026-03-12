import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int d1=(int) (Math.random()*(6-1)+1)+1, d2=(int) (Math.random()*(6-1)+1)+1, i, min=1, max=6, sum1=0,sum2=0;
        while(d1 != d2){
        d1=(int) (Math.random()*(max-min)+1)+min;
        d2=(int) (Math.random()*(6-1)+1)+1;
        System.out.println("dado 1: " + d1 + "dado 2: " +d2);
        sum1= sum1+d1;
        sum2= sum2+d2;
        }
        if(d1==d2){
            System.out.println("la suma de la cantidad obtenidad de cada dado es: " + " d1: " + sum1 + " d2: " + sum2);
        }
        if(sum1>sum2){
                System.out.println("Dado 1 gana");
            }
            if(sum1<sum2){
                System.out.println("Dado 2 gana");
        }

}}