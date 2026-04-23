package org.example.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class LogUtil {

    // 这里改成你自己的数据库信息
    private static final String URL = "jdbc:mysql://localhost:3306/schooldelivery?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    public static void log(Long userId, String username, String type, String content) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);

            String sql = "INSERT INTO sys_log(user_id, username, type, content) VALUES(?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setLong(1, userId);
            pst.setString(2, username);
            pst.setString(3, type);
            pst.setString(4, content);

            pst.executeUpdate();
            pst.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}