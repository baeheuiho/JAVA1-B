public class Output {
    protected void display(String[][][] grade1, int[][][] score, int[][][] result) {

        for (int i = 0; i < grade1.length; i++) {
            System.out.printf(">>>>>>>> %d반 성적표 <<<<<<<\n", i + 1);
            line('*', 40);
            System.out.println(" 학번 이름 국어 영어 수학  합계  학급 석차  학년 석차");
            line('*', 40);
            for (int j = 0; j < grade1[i].length; j++) {
                System.out.printf(" %4s %3s %3d %3d %3d %3d %3d %3d\n",
                        grade1[i][j][Macro.Student.ID.ordinal()],
                        grade1[i][j][Macro.Student.NAME.ordinal()],
                        score[i][j][Macro.Subject.KOR.ordinal()],
                        score[i][j][Macro.Subject.ENG.ordinal()],
                        score[i][j][Macro.Subject.MATH.ordinal()],
                        result[i][j][Macro.Item.SUM.ordinal()],
                        result[i][j][Macro.Item.CLASSRANK.ordinal()],
                        result[i][j][Macro.Item.GRADERANK.ordinal()] );
            }
            line('*', 40);
            System.out.println();
        }
    }

    private void line(char ch, int count) {
        for (int i = 0; i < count; i++)
            System.out.print(ch);
        System.out.println();
    }
}
