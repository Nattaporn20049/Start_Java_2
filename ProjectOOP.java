import java.util.*;

public class ProjectOOP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String again = "y";
        do {
            int numStudent = 0;
            String name = "";

            try {
                System.out.println("ระบุจำนวนนักเรียน ");
                numStudent = sc.nextInt();

            } catch (InputMismatchException e) {
                System.out.println("กรุณาใส่ตัวเลขเท่านั้น!");
                sc.next();
            }

            Student[] students = new Student[numStudent];

            for (int i = 0; i < numStudent; i++) {
                int score = -1;
                System.out.println("ชื่อ ");
                name = sc.next();
                while (score < 0 || score > 100) {
                    System.out.println("คะแนน ");
                    score = sc.nextInt();

                    if (score < 0 || score > 100) {
                        System.out.println("คะแนนต้องอยู่ระหว่าง 0-100 โปรดใส่คะแนนใหม่!");
                    }
                }

                students[i] = new Student(name, score);
                students[i].introduce();

            }
            System.out.println("ทำซ้ำไหม? y/n");
            again = sc.next();
        } while (again.equals("y"));

    }

}