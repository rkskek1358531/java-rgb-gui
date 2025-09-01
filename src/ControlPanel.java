import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

class ControlPanel extends JPanel {
    public ControlPanel(DrawingPanel drawingPanel) { // DrawingPanel 인스턴스를 받음
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        final JLabel redLabel = new JLabel("red(0): ");
        JSlider redSl = new JSlider(0, 255, 0);

        final JLabel greenLabel = new JLabel("green(0): ");
        JSlider greenSl = new JSlider(0, 255, 0);

        final JLabel blueLabel = new JLabel("blue(0): ");
        JSlider blueSl = new JSlider(0, 255, 0);

        redSl.addChangeListener(e -> {
            int redValue = redSl.getValue();
            redLabel.setText("red(" + redValue + "): ");
            drawingPanel.setColors(redValue, greenSl.getValue(), blueSl.getValue());
        });

        greenSl.addChangeListener(e -> {
            int greenValue = greenSl.getValue();
            greenLabel.setText("green(" + greenValue + "): ");
            drawingPanel.setColors(redSl.getValue(), greenValue, blueSl.getValue());
        });

        blueSl.addChangeListener(e -> {
            int blueValue = blueSl.getValue();
            blueLabel.setText("blue(" + blueValue + "): ");
            drawingPanel.setColors(redSl.getValue(), greenSl.getValue(), blueValue);
        });

        add(redLabel);
        add(redSl);
        add(greenLabel);
        add(greenSl);
        add(blueLabel);
        add(blueSl);
    }
}
