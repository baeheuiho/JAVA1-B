import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Input {
    public static int readData(String msg) throws IOException {   // Method 정의
        Scanner keyboard = new Scanner(System.in);
        int radius;

        while (true) {
            try {
                System.out.printf("%s 입력 : ", msg);
                radius = keyboard.nextInt();

                if (radius <= 0) {
                    System.err.print("ERROR : 양수 이어야지");
                    System.in.read();
                } else {
                    break;
                }
            } catch (InputMismatchException e) {
                keyboard.nextLine();
                System.err.print("ERROR : 숫자가 아니네");
                System.in.read();
            }
        }
        return radius;
    }
}
