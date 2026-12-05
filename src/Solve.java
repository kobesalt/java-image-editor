import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

// Code for the editing panel and its sliders/interactive components
class solve extends JFrame implements ChangeListener {

    // frame
    static JFrame f;

    // slider
    public static JSlider satSlider;
    public static JSlider hueSlider;
    public static JSlider brightSlider;

    // labels
    public static JLabel saturation;
    public static JLabel hue;
    public static JLabel brightness;


    public void setFrame() {
        // create a new frame
        f = new JFrame("frame");

        // create an object
        solve s = new solve();
        solve h = new solve();
        solve br = new solve();

        // create label
        saturation = new JLabel();
        hue = new JLabel();
        brightness = new JLabel();

        // create a panel
        JPanel p = new JPanel();

        // create a slider
        satSlider = new JSlider(-100, 100, 0);
        hueSlider = new JSlider(-100, 100, 0);
        brightSlider = new JSlider(-100, 100, 0);

        // setChangeListener
        satSlider.addChangeListener(s);
        hueSlider.addChangeListener(h);
        brightSlider.addChangeListener(br);

        // add slider to panel
        p.add(satSlider);
        p.add(saturation);
        p.add(hueSlider);
        p.add(hue);
        p.add(brightSlider);
        p.add(brightness);


        f.add(p);

        // set the text of label
        saturation.setText("Level of saturation: " + satSlider.getValue());
        hue.setText("Level of hue: " + hueSlider.getValue());
        brightness.setText("Level of brightness: " + brightSlider.getValue());

        // set the size of frame
        f.setSize(300, 300);

        f.show();

    }

    // if JSlider value is changed
    public void stateChanged(ChangeEvent e) {
        saturation.setText("Level of saturation: " + satSlider.getValue());
        hue.setText("Level of hue: " + hueSlider.getValue());
        brightness.setText("Level of brightness: " + brightSlider.getValue());
    }

    // return saturation level
    public int getSaturation(){
        return satSlider.getValue();
    }

    // return brightness level
    public int getBrightness(){
        return brightSlider.getValue();
    }

    // return hue level
    public int getHue(){
        return hueSlider.getValue();
    }
}