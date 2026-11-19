package teamprj;

public class DdayCalculate {

    private static final int[] Days ={31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    //Days 배열에는 1월부터 12월까지 각 월의 날짜 수를 저장했습니다.
    //이를 통해 입력한 날짜가 실제로 유효한 날짜인지 확인하거나(ex.1월 41일), 날짜를 게산할 때 활용합니다.

    public static boolean ValidDate(int month, int day){
        return month >=1 && month <=12 && day >=1 && day<= Days[month-1];
    } //이 메서드는 입력받은 월과 일이 올바른 날짜인지 검사하는 역할을 합니다.
      //월: 1부터 12인지 -> 해당 월의 일 : 1부터 해당월의 최대 날짜 수
      //두 조건을 모두 만족하면 true 반환

    private static int DayofYear(int month, int day){
        int total =0;
        for(int i=0; i<month-1; i++){
            total += Days[i];
        }
        return total+day;
    } //이 메서드는 입력받은 날짜를 1월 1일부터 며칠째 되는 날인지 나타내는 숫자로 변환합니다.
      //예를 들어 3월 5일이라면 1월과 2월의 날짜수 (31+28)를 모두 더하고 +5 =64 반환
      //이렇게 날짜를 하나의 숫자로 변환하면 두 날짜 사이의 차이를 쉽게 계산 가능하게 함.

    public static int calcDday(int targetMonth, int targetDay, int todayMonth, int todayDay ){
        return DayofYear(targetMonth, targetDay)- DayofYear(todayMonth,todayDay);
    }//목표날짜와 오늘날짜를 모두 DayofYear 메서드를 이용해 정수로 변환한 뒤 목표-오늘 해서 디데이 계산
     //따라서 결과가 양수이면 목표 날짜가 아직 남았다는 의미.

    public static String Dday(int dday) {
        if (dday == 0) return "D-Day";
        if (dday < 0) return "D+" + (-dday);
        if (dday == 1 ) return "D-1 **";
        return "D-" + dday;
    } // 디데이 출력하는 메서드
}


//문제점 : 윤년이나 연도를 넘어가는 디데이 계산은 정확하게 처리 못 함
