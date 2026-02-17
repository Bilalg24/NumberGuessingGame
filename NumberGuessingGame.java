//1 ile 100 arasından rastgele bir sayıyı bulmaya çalışıyoruz.
package sayıtahminoyunu;
import java.util.Random;
import java.util.Scanner;

public class SayıTahminOyunu {

    
    public static void main(String[] args) {
        
        Random ran= new Random();
        Scanner sn = new Scanner(System.in);
        
        System.out.print("Please estimate the answer on a scale of 1 to 100.:");
        int tahmin=0;
        int random = ran.nextInt(100) +1;
       
        while(tahmin!=random)
        {
            tahmin=sn.nextInt();
            
            if(tahmin<random)
                System.out.println("uwww, cold. Give a higher value.");
            
            if(tahmin>random)
                System.out.println("lan,lan,lan,lan! I'm burning up! Quick, give a lower value!");
        }
        System.out.println("YEHHUUU(Super  Mario ses efekti)  CONGRATULATIONS. Correct prediction.");
        
        
        
        
    }
    
}
