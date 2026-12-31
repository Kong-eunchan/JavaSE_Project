package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {

    public static void main(String[] args) {

        try {
            // 학생 객체 생성(내 이름으로)
            Student student = new Student("22100041", "공은찬", "기계제어공학부", 4);

            // 학생 정보 출력
            System.out.println(student.getName() + " / "
                    + student.getMajor() + " / "
                    + student.getGrade() + "학년");

            // 학년 변경
            System.out.println("5학년으로 변경");
            student.setGrade(5);

        } catch (InvalidGradeException e) {
            System.out.println(e.getMessage());
        }
    }
}