public class Student {
 String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getGrade() {
        if (score >= 80)
            return "A";
        else if (score >= 70)
            return "B";
        else if (score >= 60)
            return "C";
        else if (score >= 50)
            return "D";
        else
            return "F";
    }

    public void introduce() {
        System.out.println("ฉันชื่อ " + name + " คะแนน " + score + " เกรด " + getGrade());
    }
}
