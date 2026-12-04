public class Process {

    protected void total(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                for (int k = Macro.Subject.KOR.ordinal(); k <= Macro.Subject.MATH.ordinal(); k++) {
                    result[i][j][Macro.Item.SUM.ordinal()] += score[i][j][k];
                }
            }
        }
    }

    protected void classRanking(int[][][] score, int[][][] result) {
      /*  for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length - 1; j++) {
                for (int k = j + 1; k < score[i].length; k++) {
                    if (result[j][k][Macro.Item.SUM.ordinal()] > result[j][k + 1][Macro.Item.SUM.ordinal()]) {// 인접한 2개를 비교했을 때 처음 위치값이 크다면 자리 교환
                        String[] temp = grade[j][k];
                        grade[j][k] = grade[j][k + 1];
                        grade[j][k + 1] = temp;

                        int[] test = score[j][k];
                        score[j][k] = score[j][k + 1];
                        score[j][k + 1] = test;

                        test = result[j][k];
                        result[j][k] = result[j][k + 1];
                        result[j][k + 1] = test;
                    }
                }
            }
        }
        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length - 1; j++) {
                 result[i][j][Macro.Item.CLASSRANK.ordinal()] = j + 1;
            }
        }

        for (int i = 0; i < grade.length; i++) {
            for (int j = 0; j < grade[i].length - 1; j++) {
                if (score[i][j + 1][Macro.Item.SUM.ordinal()] == score[i][j][Macro.Item.SUM.ordinal()]) {
                    result[i][j +1][Macro.Item.CLASSRANK.ordinal()] =
                            result[i][j][Macro.Item.CLASSRANK.ordinal()];
                }
            }
        }

       */

        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.CLASSRANK.ordinal()] = 1;
                for (int k = 0; k < score[i].length; k++) {
                    if (result[i][j][Macro.Item.SUM.ordinal()] < result[i][k][Macro.Item.SUM.ordinal()]) {
                        result[i][j][Macro.Item.CLASSRANK.ordinal()]++;
                    }
                }
            }
        }
    }

    public void gradeRanking(int[][][] score, int[][][] result) {
        for (int i = 0; i < score.length; i++) {
            for (int j = 0; j < score[i].length; j++) {
                result[i][j][Macro.Item.GRADERANK.ordinal()] = 1;
                for (int k = 0; k < score.length; k++) {
                    for (int l = 0; l < score[k].length; l++) {
                        if (result[i][j][Macro.Item.SUM.ordinal()] < result[i][k][Macro.Item.SUM.ordinal()]) {
                            result[i][j][Macro.Item.GRADERANK.ordinal()]++;
                        }
                    }
                }
            }
        }

    }
}

