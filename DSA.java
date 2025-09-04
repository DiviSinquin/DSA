import java.math.BigInteger;
import java.util.Random;
import java.util.ArrayList;

public class DSA {
    public static void main(String[] args){
        
        Random rand = new Random();
        BigInteger M = new BigInteger(500, rand); // message
        BigInteger k = new BigInteger(500, rand); // secret number associated to M
        BigInteger x = new BigInteger(160, rand); // private key in [1, q -1]
        BigInteger y = (parameters.g).modPow(x, parameters.p); // y = g^x mod p

        ArrayList<BigInteger> out = Signature.sign(M, k, x);

        BigInteger M_received = out.get(0);
        BigInteger r_received = out.get(1);
        BigInteger s_received = out.get(2);

        String verif = Signature.verification(M_received, r_received, s_received, y);

        System.out.println(verif);

        // Example that doesn't work

        BigInteger M_rand = new BigInteger(500, rand);
        BigInteger r_rand = new BigInteger(500, rand); 
        BigInteger s_rand = new BigInteger(500, rand); 

        verif = Signature.verification(M_rand, r_rand, s_rand, y);

        System.out.println(verif);

        long startTime = System.currentTimeMillis(); // time in milliseconds
        for(int i =0; i<10000; i++){
            Signature.sign(M, k, x);
        }
        float Time = (System.currentTimeMillis() - startTime)/1000; // time in seconds
        System.out.println("Temps d'éxécution de 10 000 signatures : " + Time + "sec");

        long startTime2 = System.currentTimeMillis();
        for(int i =0; i<10000; i++){
            Signature.verification(M_received, r_received, s_received, y);
        }
        float Time2 = (System.currentTimeMillis() - startTime2)/1000;
        System.out.println("Temps d'éxécution de 10 000 verification : " + Time2 + "sec");

        
        

        
        


    }
}