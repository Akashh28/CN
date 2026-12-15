import java.util.Scanner;

public class SlidingWindow {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int windowSize, framesCount;
        int[] frames = new int[50];

        System.out.print("Enter window size: ");
        windowSize = sc.nextInt();

        System.out.print("Enter number of frames to transmit: ");
        framesCount = sc.nextInt();

        System.out.print("Enter " + framesCount + " frames: ");

        for (int i = 0; i < framesCount; i++) {
            frames[i] = sc.nextInt();
        }

        System.out.println("\nWith Sliding Window Protocol,");
        System.out.println("the frames will be sent as follows:");

        for (int i = 0; i < framesCount; i++) {

            System.out.print(frames[i] + " ");

            if ((i + 1) % windowSize == 0) {
                System.out.println();
                System.out.println(
                    "Acknowledgement received for the above frames."
                );
            }
        }

        // Acknowledgement for remaining frames
        if (framesCount % windowSize != 0) {
            System.out.println();
            System.out.println(
                "Acknowledgement received for the above frames."
            );
        }

        sc.close();
    }
}