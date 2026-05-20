import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class BGPanel extends JPanel{
    Image background_img;
    BGPanel() { // 完成图像的初始化
        setOpaque(false);
        try {
            background_img = ImageIO.read(new File("lib\\img\\beijingtu.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void paintComponent(Graphics g){ //往面板上绘制图像的方法
        super.paintComponent(g);
        g.drawImage(background_img,100,100,this.getWidth()-200,this.getHeight()-200, null);
        g.setColor(Color.red);
        g.setFont(new Font("隶书",Font.BOLD,40));
        g.drawString("小鸟来啦", 470,140);
        g.setColor(Color.ORANGE);
        g.fillOval(1560, 60, 80, 80);
    }
}
