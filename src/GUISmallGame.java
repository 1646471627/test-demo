import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.Random;

public class GUISmallGame extends JFrame implements ActionListener, MouseMotionListener {
    Random random = new Random();
    BGPanel bgPanel = new BGPanel(); 

    // 游戏组件
    JButton kaishi_btn = new JButton("游戏开始");
    JButton jieshu_btn = new JButton("游戏结束");
    JLabel niao_jlb = new JLabel();
    ImageIcon bird_img = new ImageIcon("lib\\img\\小鸟.png");

    //菜单组件
    JMenuBar cdt = new JMenuBar();
    JMenu wenjian = new JMenu("文件");
    JMenu bianji = new JMenu("编辑");
    JMenu gamecontrol = new JMenu("游戏控制");

    JMenuItem kaishi_item = new JMenuItem("开始游戏");
    JMenuItem jieshu_item = new JMenuItem("结束游戏");
    JPopupMenu popupMenu = new JPopupMenu();
    JMenuItem popupKaishi = new JMenuItem("开始游戏");
    JMenuItem popupJieshu = new JMenuItem("结束游戏");
    
    GUISmallGame() {
        this.setSize(1800, 1000);
        this.setLocationRelativeTo(null);
        this.setTitle("你逮不着我!");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());
        
        //组装下拉菜单并放入窗口
        cdt.add(gamecontrol);
        gamecontrol.add(kaishi_item);
        gamecontrol.add(jieshu_item);
        cdt.add(wenjian);
        cdt.add(bianji);
        cdt.add(gamecontrol);
        this.setJMenuBar(cdt);
        
        //组装弹出式菜单(快捷菜单)
        popupMenu.add(popupKaishi);
        popupMenu.add(popupJieshu);

        //窗口中添加组件
        this.add(bgPanel);
        bgPanel.setLayout(null);
        // 小鸟图片自适应 100x100
        Image scaledImg = bird_img.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        niao_jlb.setIcon(new ImageIcon(scaledImg));

        // 添加组件
        bgPanel.add(kaishi_btn);
        bgPanel.add(jieshu_btn);
        bgPanel.add(niao_jlb);

        // 位置
        kaishi_btn.setBounds(300, 880, 100, 40);
        jieshu_btn.setBounds(1350, 880, 100, 40);
        niao_jlb.setBounds(750, 100, 100, 100);

        // 监听
        bgPanel.setComponentPopupMenu(popupMenu); // 绑定右键菜单
        kaishi_btn.addActionListener(this);
        jieshu_btn.addActionListener(this);
        kaishi_item.addActionListener(this);
        jieshu_item.addActionListener(this);
        popupKaishi.addActionListener(this);
        popupJieshu.addActionListener(this);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == kaishi_btn || e.getSource() == kaishi_item || e.getSource() == popupKaishi) {
            kaishi_btn.setForeground(Color.RED);
            jieshu_btn.setForeground(Color.BLACK);
            niao_jlb.addMouseMotionListener(this);
            JOptionPane.showMessageDialog(this, "游戏开始！抓小鸟啦～");
        } else if (e.getSource() == jieshu_btn || e.getSource() == jieshu_item || e.getSource() == popupJieshu) {
            jieshu_btn.setForeground(Color.BLUE);
            kaishi_btn.setForeground(Color.BLACK);
            niao_jlb.removeMouseMotionListener(this);
            JOptionPane.showMessageDialog(this, "游戏结束！");
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        int maxX = bgPanel.getWidth() - 100;
        int maxY = bgPanel.getHeight() - 100;

        int newX = random.nextInt(maxX > 0 ? maxX : 1);
        int newY = random.nextInt(maxY > 0 ? maxY : 1);

        niao_jlb.setLocation(newX, newY);
    }

    @Override
    public void mouseDragged(MouseEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GUISmallGame();
        });
    }
}
