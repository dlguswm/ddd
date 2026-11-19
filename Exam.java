package teamprj;

public class Exam {
    private Course course;
    private int examMonth;
    private int examDay;
    //시험이 어떤 강의에 해당하는지 나타내기 위해 코스 객체를 선언합니다.

    public Exam(Course course, int examMonth, int examDay) {
        this.course = course;
        this.examMonth = examMonth;
        this.examDay = examDay;
    }//생성자는 코스객체와 시험 월, 일을 맥변수로 전달받아 필드에 저장

    public Course getCourse() {
        return course;
    }
    public int getExamMonth() {
        return examMonth;
    }
    public int getExamDay() {
        return examDay;
    }

    //게ㅌㅓㅁ매서드입니다. 각각 저장된 강의 객체와 시험 월, 일 반환
    //이를 통해 다른 클래스에서도 시험 정보를 가져와 활용 가능

    public int getDday(int todayMonth, int todayDay) {
        return DdayCalculate.calcDday(examMonth, examDay,todayMonth, todayDay);
    }
    //DdayCalulate클래스 - 시험날짜와 오늘날짜를 전달받아 디데이를 게산하는 메서드

    public String getCourseName() {
        return this.course.getCourseName();
    }

    public int getCredit(){
        return this.course.getCredit();
    }

    public int getGrade() {
        return this.course.getGrade();
    }
    public int getSemester() {
        return this.course.getSemester();
    }
    //이그잼객체가 가지고 있는 코스 객체를 통해 강의명, 학점, 학년, 학기를 가져오는 역할
     //시험객체에 강의정보를 직접 중복 저장하지 않고 연결된 코스 개개체에서 필요한 정볼ㄹ 가져와 활용


    public void setCourse(Course course) {
        this.course = course;
    }
    public void setExamMonth(int examMonth) {
        this.examMonth = examMonth;
    }
    public void setExamDay(int examDay) {
        this.examDay = examDay;
    }
    //시험에 연결된 강의나 시험 날짜를 변경할 수 있도록 세터
    
    @Override
    public String toString() {
        return "["+course.getCourseName()+"] | "+course.getGrade()+"학년 "+course.getSemester()+
                "학기 | "+examMonth+"/"+examDay+" | ";

    }

}