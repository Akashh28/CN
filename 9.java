
import java.util.Scanner;
import java.math.BigInteger;

public class RSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BigInteger p = BigInteger.valueOf(61);
        BigInteger q = BigInteger.valueOf(53);

        BigInteger n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE)
                .multiply(q.subtract(BigInteger.ONE));

        BigInteger e = BigInteger.valueOf(17);
        BigInteger d = e.modInverse(phi);

        System.out.println("RSA Encryption and Decryption");

        System.out.print("Enter a sentence: ");
        String message = sc.nextLine();

        // Encryption
        StringBuilder encrypted = new StringBuilder();

        for (char ch : message.toCharArray()) {
            BigInteger m = BigInteger.valueOf((int) ch);
            BigInteger c = m.modPow(e, n);
            encrypted.append(c).append(" ");
        }

        System.out.println("Encrypted message: " + encrypted.toString().trim());

        // Decryption
        StringBuilder decrypted = new StringBuilder();

        String[] parts = encrypted.toString().trim().isEmpty()
                ? new String[0]
                : encrypted.toString().trim().split("\\s+");

        for (String part : parts) {
            BigInteger c = new BigInteger(part);
            BigInteger m = c.modPow(d, n);
            decrypted.append((char) m.intValue());
        }

        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }
}
