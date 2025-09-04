//import java.math.BigInteger;

import java.math.BigInteger;
import java.util.ArrayList;

public class Signature {
    
    static ArrayList<BigInteger> sign(BigInteger M, BigInteger k, BigInteger x){
        /*M : Message to be signed
         *k : permessage secret number
          x : private key
         */
        BigInteger r = ((parameters.g).modPow(k, parameters.p)).mod(parameters.q);
        BigInteger hash_M = Hash.SHA256(M); // the message M is hashed
        // min(N = 160, number of bits of 256 = 256) = 160
        BigInteger z = (hash_M).shiftRight(160);
        BigInteger s = (k.modInverse(parameters.q).multiply((z.add(x.multiply(r))))).mod(parameters.q);

        ArrayList<BigInteger> out = new ArrayList<BigInteger>();

        out.add(M);
        out.add(r);
        out.add(s);

        return out;

        
    }

    static String verification(BigInteger M, BigInteger r, BigInteger s, BigInteger y){
        /*M , r, s are received from a person who signed
         * y : is the private key
         */

        if(r.compareTo(parameters.q) >= 0 || s.compareTo(parameters.q) >= 0){ // check that 0<r<q and 0<s<q
            return "Reject";
        }
        
        BigInteger w = s.modInverse(parameters.q);
        BigInteger hash_M =  Hash.SHA256(M);
        BigInteger z = hash_M.shiftRight(160);
        BigInteger u1 = (w.multiply(z)).mod(parameters.q); // u1 = z*w mod q
        BigInteger u2 = (w.multiply(r)).mod(parameters.q); // u2 = r*w mod q
        BigInteger v = (((parameters.g.modPow(u1, parameters.p)).multiply(y.modPow(u2, parameters.p))).mod(parameters.p)).mod(parameters.q); // ((g^u1 * y^u2) mod p) mod q
        
        if(v.equals(r)){
            return "Verified";
        }
        
        return "Reject";
    }



}
