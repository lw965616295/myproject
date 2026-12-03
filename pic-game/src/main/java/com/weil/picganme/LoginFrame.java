package com.weil.picganme;

import javax.swing.*;

/**
 * @Name: LoginFrame
 * @Description:
 * @Author: weil
 * @Date: 2026-08-12 14:53
 * @Version: 1.0
 */
public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Login");
        // 设置框体宽600px，高800px
        setSize(600, 800);
        // 默认显示在居中
        setLocationRelativeTo(null);
        // 关闭窗口时，程序退出
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // 显示窗口
        setVisible(true);
    }
}
