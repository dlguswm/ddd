package teamprj;

public class Score {
    private Course course;
    private float score;

    public Score(Course course, float score) {
        this.course = course;
        this.score = score;
    }

    public Course getCourse() { return course; }
    public int getCredit() { return course.getCredit(); }
    public int getGrade() { return course.getGrade(); }
    public int getSemester() { return course.getSemester(); }
//코스 갹채의 매서드를 호출하여 각각 가져온더ㅏ.

    public float getScore() {
        return score;
    } //실제로 입력된 성적을 반환하는 역할을 한다.

    public void setScore(float score) {
        this.score = score;
    } //기존에 등록된 성적을 역할....

    @Override
    public String toString() {
        return "[" + course.getCourseName() + "] | " + course.getGrade() + "학년 " + course.getSemester() + "학기 | "
                + course.getCredit() + "학점 | 받은 성적 : " + score;
    }

}