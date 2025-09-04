import java.math.BigInteger;

public class parameters { // class of the public parameters that ensure 80 bits of security
    static BigInteger q = ((BigInteger.valueOf(2)).pow(160)).add(BigInteger.valueOf(7));
    static BigInteger p = (BigInteger.valueOf(1)).add(q.multiply((BigInteger.valueOf(2).pow(864)).add(BigInteger.valueOf(218)))); 
    static BigInteger g = BigInteger.valueOf(2).modPow((p.subtract(BigInteger.ONE)).divide(q), p);
    static BigInteger L = BigInteger.valueOf(1024);
    static BigInteger N = BigInteger.valueOf(160);

}
