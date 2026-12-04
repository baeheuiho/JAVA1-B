import java.io.IOException;
import java.util.Scanner;

public class Input {
    private Scanner keyboard = new Scanner(System.in);

    protected void readData(int classRoom, String[][] students, int[][] data) throws IOException {

        System.out.printf(">>>>>>> %d반 성적 입력 <<<<<<< \n", classRoom);
        for (int i = 0; i < students.length; i++) {
            int j = Macro.Subject.KOR.ordinal();
            do {
                System.out.printf("%s 학생 %s과목 성적 입력 : ",
                        students[i][Macro.Student.NAME.ordinal()], Macro.Subject.values()[j].getName());
                data[i][Macro.Subject.values()[j].ordinal()] = keyboard.nextInt();

                if (data[i][Macro.Subject.values()[j].ordinal()] >= Macro.Subject.values()[j].getMin()
                        &&
                        data[i][Macro.Subject.values()[j].ordinal()] <= Macro.Subject.values()[j].getMax())
                    j++;
                else {
                    System.err.printf("ERROR : %d ~ %d",Macro.Subject.values()[j].getMin(),
                            Macro.Subject.values()[j].getMax());
                    System.in.read();
                }
            } while (j <= Macro.Subject.MATH.ordinal());
            System.out.println();
        }
    }
}
