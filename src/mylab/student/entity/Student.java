package mylab.student.entity;
//import : 다른 패키지에 있는 클래스를 현재 코드에서 클래스 이름만으로 사용할 수 있도록 하는 것
//mylab.student.exception는 패키지. InvalidGradeException 클래스.
import mylab.student.exception.InvalidGradeException;

public class Student {
	//변수 선언
	private String studentId;
	private String name;
	private String major;
	private int grade;
	
	//생성자
	public Student(String studentId, String name, String major, int grade) 
		throws InvalidGradeException{
		this.studentId = studentId;
		this.name = name;
		this.major = major;
		//1학년에서 4학년 사이인지 검사 후 저장이라서
		setGrade(grade);
	}
	
	//Getter와 Setter 생성
	
	public String getStudentId() {
		return studentId;
	}
	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getMajor() {
		return major;
	}
	public void setMajor(String major) {
		this.major = major;
	}
	public int getGrade() {
		return grade;
	}
	//조건문, 1~4학년 사이가 아닐 때, throws 예외 발생할 수 있음 선언
	public void setGrade(int grade) throws InvalidGradeException {

	    if (grade < 1 || grade > 4) {
	    	//throw 실제로 예외 발생 시킴
	        throw new InvalidGradeException("학년은 1~4 사이의 값이어야 합니다.");
	    }

	    this.grade = grade;
	}
	
}


