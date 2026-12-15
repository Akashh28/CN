
import java.util.Scanner;

public class crc_gen {

    static String generator = "10001000000100001";

    static String divide(String dividend) {
        char[] rem = dividend.toCharArray();

        for (int i = 0; i <= rem.length - 17; i++) {
            if (rem[i] == '1') {
                for (int j = 0; j < 17; j++) {
                    rem[i + j] =
                        rem[i + j] == generator.charAt(j) ? '0' : '1';
                }
            }
        }

        return new String(rem, rem.length - 16, 16);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of data bits:");
        int n = sc.nextInt();

        System.out.println("Enter data bits:");
        String data = sc.next();

        if (data.length() != n || !data.matches("[01]+")) {
            System.out.println("Invalid data bits");
            sc.close();
            return;
        }

        String dividend = data + "0000000000000000";

        System.out.println("Dividend: " + dividend);

        String crc = divide(dividend);
        String codeword = data + crc;

        System.out.println("CRC code:");
        System.out.println(codeword);

        System.out.println("Enter received CRC code:");
        String received = sc.next();

        if (received.length() != n + 16 ||
            !received.matches("[01]+")) {
            System.out.println("Invalid CRC code");
        } else {
            String remainder = divide(received);

            if (remainder.contains("1"))
                System.out.println("Error");
            else
                System.out.println("No Error");
        }

        System.out.println("THANK YOU.... :)");
        sc.close();
    }
}
