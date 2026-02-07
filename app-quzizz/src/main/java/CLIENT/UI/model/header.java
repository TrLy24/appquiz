package CLIENT.UI.model;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class header extends JPanel {
    private int height, width;

    public header(int w, int h) {
        width = w;
        height = h;
        init();
    }

    public void init() {
        setLayout(null);
        setSize(width, height);
        setBackground(new Color(173, 216, 230));

        // =============================
        //  Resize icon task.png
        // =============================
        ImageIcon icon = new ImageIcon("./src/main/java/CLIENT/UI/img/task.png");
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(36, 36, Image.SCALE_SMOOTH);
        ImageIcon resizedIcon = new ImageIcon(scaledImg);

        JLabel logo = new JLabel(resizedIcon);
        logo.setBounds(20, (height - 36) / 2, 35, 35); // Căn giữa theo chiều cao

        // =============================
        //  Title
        // =============================
        JLabel name = new JLabel("QUẢN LÝ ĐỀ THI");
        name.setFont(new Font("Segoe UI", Font.BOLD, 20));
        name.setForeground(Color.WHITE);
        name.setBounds(70, 0, 300, height); // Căn giữa theo chiều dọc

        add(logo);
        add(name);
    }
}
