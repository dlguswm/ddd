package teamprj;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExamManager {

    private ArrayList<Exam> exams = new ArrayList<>();
    //exmas는 시험 객체들을 저장하는 ArrayList. 여러 시험 정보를 관리하기 위해 사용\
    //같은 강의라도 날짜가 다르면 시험을 여러개등록할 수 있어 중복을 허용해야 하고, 사용자가 입력한 인덱스 번호로
    //바로 접근하기 편함.

    private CourseManager courseManager;
    private final Scanner scanner;

    public ExamManager(CourseManager courseManager, Scanner scanner) {
        this.courseManager = courseManager;
        this.scanner = scanner;
    }

    public void addExam() {
        courseManager.showCourses();
        int choice = Input.readInt(scanner,"시험을 등록할 강의 번호 : ");
        Course course = courseManager.getCourseByIndex(choice - 1);

        if (course == null) {
            System.out.println("강의 번호를 다시 확인해 주세요.");
            return;
        }
        int[] date = Input.readDate(scanner, "시험 날짜를 입력하세요 : (ex.11/01)   ");
        int examMonth = date[0];
        int examDay = date[1];

        for(Exam e : exams){
            if(e.getCourse() == course && e.getExamMonth()== examMonth && e.getExamDay() == examDay){
                System.out.println("이미 같은 날짜의 시험이 등록되어 있습니다.");
                return;
            }
        }
        Exam exam = new Exam(course, examMonth, examDay);
        exams.add(exam);
    }//새로운 시험 등록하는 기능 수행
     //코스매니저의 쇼코스 메서드를 호출하여 등록된 강의 목록을 출력하고
     //사용자로부터 시험을 등록할 강의 번호 입력받음
     //입력받은 번호를 통해 getCourseByIndex 메서드로 해당 강의 객체를 가져온다.
     //만약 존재 안 하면 오류메시지. 종료
     //있으면 인풋클래스의 readDate메서드를 이용해 시험날짜 입력받고
     //그다음 기존 시험 목록을 포이치구문으로 같은 게 등록되어 있는지 검사
     //통과해야 새로운 Exam객체를 생성한 후 exmas리스트에 추가.

    public void showExams(int todayMonth, int todayDay) {
        if (exams.isEmpty()) {
            System.out.println("등록된 시험이 없습니다.");
            return;
        } else {
            System.out.println("------ 시험 목록 ------");
            int num = 1;
            for (Exam exam : exams) {
                int dday = exam.getDday(todayMonth, todayDay);
                String status = (dday <= 0) ? " [응시완료]" : " [예정]";
                System.out.println(num + "." + exam + DdayCalculate.Dday(dday) + status);
                num++;
            }
        }
    }//등록된 시험 목록을 출력
     //exams리스트가 비어있는지 확인하고
    //
     //존재하면 이제 포이치구문으로 각 시험의 번호와 정보를 출력한다.
     //시험날짜가 지났으면 응시완료를 표시하고 아니면 예정을 붙여서 출력


    public Exam deleteExam(int todayMonth, int todayDay) {
        if (exams.isEmpty()) {
            System.out.println("등록된 시험이 없습니다.");
            return null;
        }
        showExams(todayMonth, todayDay);
        int choice = Input.readInt(scanner,"삭제할 시험 번호 : ",1,exams.size());
        return exams.remove(choice-1);
    }//시험존재하면 현재 시험 목록 보여죽
    //remove 메서드를 이용하여 선택한 시험을 리스트에서 삭제하고
    //삭제된 Exam객체 반환

    public void updateExam(int todayMonth, int todayDay) {
        if (exams.isEmpty()) {
            System.out.println("등록된 시험이 없습니다.");
            return;
        }
        showExams(todayMonth, todayDay);
        int choice = Input.readInt(scanner, "수정할 시험 번호 : ", 1, exams.size());
        Exam exam = exams.get(choice - 1);

        System.out.println("현재 정보 : " + exam);
        int[] date = Input.readDate(scanner, "새 시험 날짜 : (ex.11/01)   ");

        for (Exam e : exams) {
            if (e != exam && e.getCourse() == exam.getCourse()
                    && e.getExamMonth() == date[0] && e.getExamDay() == date[1]) {
                System.out.println("이미 같은 날짜의 시험이 등록되어 있습니다.");
                return;
            }
        }
        exam.setExamMonth(date[0]);
        exam.setExamDay(date[1]);
        System.out.println("시험 날짜가 수정되었습니다.");
    }


    public List<Exam> removeByCourse(Course course) {
        List<Exam> removed = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getCourse() == course) {
                removed.add(e);
            }
        }
        exams.removeAll(removed);
        return removed;
    }//특정 강의가 삭제되었을 때 해당 강의에 등록된 시험들도 함꼐 삭제

     //먼저 삭제된 시험들을 저장할 별도의 리스트인 removed 생성
    //포이치구문으로 exams에 저장된 시험들을 확인하고 전달받은 Course객체와 동일한 강의를
     //참조하는 시험들을 removed에 추가한다
     //그 다음 removeAll을 이용하여 exams에서 해당 시험들을 모두 제거

    public Exam getExamByIndex(int index) {
        if (index < 0 || index >= exams.size()) {
            return null;
        }
        return exams.get(index);
    }

    public List<Exam> getPastExams(int todayMonth, int todayDay) {   // 이미 본 시험 모으기
        List<Exam> pastExams = new ArrayList<>();
        for (Exam e : exams) {
            if (e.getDday(todayMonth, todayDay) <= 0) {
                pastExams.add(e);
            }
        }
        return pastExams;
    }
//시험날짜가 지난 시험들을 pastExams 리스트에 저장하여 반환
//나중에 성적 입력할 때 사용

    public ArrayList<Exam> getExams() {
        return exams;
    }
}