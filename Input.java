package teamprj;

import java.util.Scanner;

public class Input {
//프로그램에서 반복적으로 많이 사용되는 입력 기능을 메서드로 분리하여
//다른 클래스에서 입력 처리 코드를 간결하게 작성할 수 있게하였음!

    public static int readInt(Scanner scanner, String prompt){
        while(true){
            System.out.print(prompt);
            try{
                return Integer.parseInt(scanner.nextLine().trim());
            }catch(NumberFormatException e){
                System.out.println("잘못된 입력입니다.");
            }
        }
    } //while문을 사용하여 올바른 값이 입력될 때까지 반복.
      //만약 숫자가 아닌 값을 입력하면 저 예외 발생하고 catch문에서 오류 메시지를 출력한 뒤
      //다시 prompt를 띄우고 다시 입력받기


    public static int readInt(Scanner scanner, String prompt, int min, int max){
        while(true){
            int value = readInt(scanner, prompt);
            if(value >= min && value <= max){
                return value;
            }
            System.out.println(min+"~"+max+" 사이의 수를 입력해주세요.");
        }
    } //범위 있는 인트 입력받기
      //앞에서 만든 readInt 메서드를 호출하여 올바른 정수를 입력받은 다음, 입력값이 지정된 범위 사이에 있는지 확인
      //얘도 만약 범위에 벗어낫다 하면 오류 메시지 출력 후 다시 prompt 다시 입력받기

    public static float readFloat(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Float.parseFloat(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("잘못된 입력입니다.");
            }
        }
    }//실수 받기

    public static float readFloat(Scanner scanner, String prompt, float min, float max){
        while(true){
            float value = readFloat(scanner, prompt);
            if(value >= min && value <= max){
                return value;
            }
            System.out.println(min+"~"+max+" 사이의 수를 입력해주세요.");
        }
    }//범위 있는 실수 받기

    public static String readString(Scanner scanner, String prompt){
        while(true){
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if(!s.isEmpty()){
                return s;
            }
            System.out.println("빈 값은 입력할 수 없습니다.");
        }
    }//입력값의 앞뒤 공백을 trim으로 제거한 다음, isEmpty를 사용하여 입력값이 비어있는지 확인
     //만약 비었다면 오류 메시지 출력 prompt출력 다시 입력 받기

    public static boolean readYesNo(Scanner scanner, String prompt){
        while(true){
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            if(s.equalsIgnoreCase("y"))
                return true;
            if(s.equalsIgnoreCase("n"))
                return false;
            System.out.println("y 또는 n으로 입력해주세요.");
        }
    }//equalsIgnoreCase를 사용하여 대소문자 구분은 없앴고
     // 그 외의 값입력하면 오류프롬입력

    public static int[] readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String[] parts = scanner.nextLine().trim().split("/");
            if (parts.length != 2) {
                System.out.println("날짜 입력 형식이 잘못됐습니다. (ex.11/01)");
                continue;
            }
            try {
                int month = Integer.parseInt(parts[0].trim());
                int day = Integer.parseInt(parts[1].trim());
                if (DdayCalculate.ValidDate(month, day)) {
                    return new int[]{month, day};
                }
                System.out.println("존재하지 않는 날짜입니다.");
            } catch (NumberFormatException e) {
                System.out.println("날짜 입력 형식이 잘못됐습니다. (ex.11/01)");
            }
        }
    }//월과 일을 입력받아 날짜 형식과 유효성을 검사합니다.
     //먼저 입력받은 문자열은 슬래시 기준으로 나누고 두 개의 값이 입력되었는지 확인
     //그 다음 각각 월과 일에 저장하고 앞서 설명한 DdayCalculate클래스의 ValidDate메서드를
     //호출하여 실제로 존재하는 날짜인지 검사
     //모든 조건을 만족하면 월과 일을 int 배열에 담아 반환하고
     // 잘못된 형식이나 존재하지 않는 날짜면 오류메시지프롬입력.


}
