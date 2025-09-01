import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

class DrawingPanel extends JPanel {
    private int r = 0;
    private int g = 0;
    private int b = 0;


    // 슬라이더에서 호출하여 색상 값을 업데이트하는 메소드
    public void setColors(int r, int g, int b) {
        this.r = r;
        this.g = g;
        this.b = b;
        repaint(); // 화면을 다시 그리도록 요청
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        // 창의 현재 너비와 높이를 가져옴
        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // 창 크기의 절반으로 네모 크기를 계산
        int boxWidth = panelWidth / 2;
        int boxHeight = panelHeight / 2;

        Color rgb = new Color(r, g, b);
        graphics.setColor(rgb);

        // 계산된 크기로 네모를 그림
        graphics.fillRect(50, 20, boxWidth + 100, boxHeight);
    }
}
