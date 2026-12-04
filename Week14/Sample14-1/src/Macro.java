public class Macro {
    enum Student {
        ID, NAME
    }

    enum Subject {
        KOR("국어", 20, 100), ENG("영어", 40, 100), MATH("수학", 0, 100);
        private String name;
        private int min;
        private int max;

        Subject(String name, int min, int max) {
            this.name = name;
            this.min = min;
            this.max = max;
        }

        public String getName() {
            return name;
        }

        public int getMin() {
            return min;
        }

        public int getMax() {
            return max;
        }
    }

    enum Item {
        SUM, CLASSRANK, GRADERANK
    }
}
