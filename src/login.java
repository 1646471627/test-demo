import java.awt.Color;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

class login {
    public static void main(String[] args) {
        // 创建假数据
        String jiausername = "admin";
        String jiapassword = "123456";
        JFrame jfr = new JFrame();
        jfr.setTitle("登录页面");// 设置标题
        jfr.setLocationRelativeTo(null);// 设置窗口居中显示
        jfr.setSize(600, 300);// 设置窗口大小尺寸
        jfr.setResizable(false);////设置窗口不可缩放
        jfr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);// 设置关闭窗口时的操作
        // 创建提示标签
        JLabel tipTop = new JLabel("你好,请登录!");
        JLabel tipUserName = new JLabel("请输入用户名:");
        JLabel tipPassword = new JLabel("请输入密码:");
        // 创建输入框
        JTextField userText = new JTextField(22);
        JPasswordField passwordText = new JPasswordField(22);
        // 创建登录按钮
        JButton loginButton = new JButton("登录");
        loginButton.setBackground(Color.GREEN);
        JButton registerButton = new JButton("注册");
        registerButton.setBackground(Color.GREEN);
        
        // 添加组件到窗口
        jfr.add(tipTop);
        jfr.add(tipUserName);
        jfr.add(userText);
        jfr.add(tipPassword);
        jfr.add(passwordText);
        jfr.add(loginButton);
        jfr.add(registerButton);
        // 设置布局
        jfr.setLayout(null);
        // 设置组件属性
        tipTop.setBounds(230, 20, 400, 30);
        tipUserName.setBounds(100, 60, 100, 30);
        userText.setBounds(200, 60, 200, 30);
        tipPassword.setBounds(105, 100, 100, 30);
        passwordText.setBounds(200, 100, 200, 30);
        loginButton.setBounds(100, 150, 100, 30);
        registerButton.setBounds(220, 150, 100, 30);
        // 设置按钮事件
        loginButton.addActionListener(e -> {
            String userName = userText.getText();
            String password = new String(passwordText.getPassword());

            if(userName.isEmpty() || password.isEmpty()){
                JOptionPane.showMessageDialog(jfr, "用户名或密码不能为空!", "提示", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (userName.equals(jiausername)) {
                if (password.equals(jiapassword)) {
                    JOptionPane.showMessageDialog(jfr, "登录成功!", "提示", JOptionPane.INFORMATION_MESSAGE);
                    new GUISmallGame();
                    jfr.dispose(); 
                } else {
                    JOptionPane.showMessageDialog(jfr, "密码错误!", "提示", JOptionPane.ERROR_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(jfr, "用户名不存在!", "提示", JOptionPane.ERROR_MESSAGE);
            }
            
        });
        // 设置窗口可见
        jfr.setVisible(true);
    }
}