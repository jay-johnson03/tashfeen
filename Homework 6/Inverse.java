import java.math.BigInteger;

public class Inverse {
    
    public static void main(String[] args) {
        // The hash value to decode
        String hashString = "144644361721427313922062331675403123867343950242520475640707597283261643774925737501589409076350039814";
        BigInteger hashValue = new BigInteger(hashString);
        
        // Decode and print only the original string (no number)
        String original = inverseBase27(hashValue);
        System.out.println(original);
    }
    public static String inverseBase27(BigInteger hash) {
        BigInteger base = BigInteger.valueOf(27);
        BigInteger offset = BigInteger.valueOf('a' - 1);
        StringBuilder result = new StringBuilder();
        
        BigInteger current = hash;
        
        // Extract each base-27 digit by repeated division
        while (current.compareTo(BigInteger.ZERO) > 0) {
            BigInteger[] divMod = current.divideAndRemainder(base);
            BigInteger digit = divMod[1]; // remainder is the current digit
            current = divMod[0]; // quotient for next iteration
            
            // Convert digit back to character
            if (digit.equals(BigInteger.ZERO)) {
                result.append(' ');
            } else {
                // digit ranges from 1-26, corresponding to a-z
                char ch = (char) (digit.longValue() + offset.longValue());
                result.append(ch);
            }
        }
        
        // The string was built in reverse order (least significant first)
        return result.reverse().toString();
    }
}
