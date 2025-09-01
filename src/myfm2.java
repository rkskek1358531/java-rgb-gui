import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class myfm2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Swing 색상 조절 예제");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);

        int width = frame.getWidth();
        int height = frame.getHeight();

        DrawingPanel drawingPanel = new DrawingPanel();

        // 프레임의 레이아웃을 BorderLayout으로 설정
        frame.setLayout(new BorderLayout());

        ControlPanel controlPanel = new ControlPanel(drawingPanel);

        // 프레임에 패널 추가
        frame.add(controlPanel, BorderLayout.NORTH); // 슬라이더 패널을 위에
        frame.add(drawingPanel, BorderLayout.CENTER); // 사각형 패널을 가운데에

        frame.setVisible(true);

    }
}


