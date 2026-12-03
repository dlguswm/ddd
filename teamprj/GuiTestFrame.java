package teamprj;

import javax.swing.*;
import java.time.LocalDate;
import java.util.Scanner;

/** 내 탭 3개만 확인하는 테스트용 프레임 (통합 시 MainFrame의 JTabbedPane에 패널만 추가하면 됨) */
public class GuiTestFrame {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Scanner sc = new Scanner(System.in);   // GUI에서는 안 쓰지만 생성자 때문에 필요
            CourseManager cm = new CourseManager(sc);
            AssignmentManager am = new AssignmentManager(cm, sc);
            ExamManager em = new ExamManager(cm, sc);
            ScoreManager sm = new ScoreManager(em, sc);
            new DataManager().loadData(cm, am, em, sm);

            LocalDate now = LocalDate.now();
            int[] today = {now.getMonthValue(), now.getDayOfMonth()}; // 실제로는 "오늘 날짜" 입력값 공유

            StatsPanel[] stats = new StatsPanel[1];
            ScorePanel[] score = new ScorePanel[1];
            ExamPanel exam = new ExamPanel(cm, em, today[0], today[1], () -> {
                score[0].refresh();
                stats[0].refresh();
            });
            score[0] = new ScorePanel(sm, today[0], today[1], () -> stats[0].refresh());
            stats[0] = new StatsPanel(sm);

            JTabbedPane tabs = new JTabbedPane();
            tabs.addTab("시험 관리", exam);
            tabs.addTab("학점 관리", score[0]);
            tabs.addTab("통계", stats[0]);
            tabs.addChangeListener(e -> {          // 탭 이동 시 최신 데이터로 갱신
                exam.refresh(); score[0].refresh(); stats[0].refresh();
            });

            JFrame f = new JFrame("7조 학업 관리 - 시험/학점/통계");
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.add(tabs);
            f.setSize(820, 520);
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });
    }
}
