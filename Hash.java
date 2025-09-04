import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class Hash {


    public static BigInteger SHA256(BigInteger M) {
        try {
                // Create a MessageDigest instance for SHA-256
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            String input = M.toString(16);
                // Perform the hash computation
            byte[] encodedhash = digest.digest(input.getBytes());
    
                // Convert byte array into a hexadecimal string
            StringBuilder hexString = new StringBuilder();
            for (byte b : encodedhash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) {
                    hexString.append('0');
                }
                hexString.append(hex);
            }

            BigInteger out = new BigInteger(hexString.toString(), 16); // transform hex string into a string and then into a BigIntegers
            return out;
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
}
