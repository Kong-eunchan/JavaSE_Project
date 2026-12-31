package mylab.student.exception;

//Exception 클래스를 상속받아 학년 오류에 대한 사용자 정의 예외 클래스를 만드는 것
public class InvalidGradeException extends Exception {
	//예외 메시지를 전달 받는 생성자
	public InvalidGradeException(String message) {
		//부모 클래스인 Exception의 생성자 전달
		super(message);
	}

}
