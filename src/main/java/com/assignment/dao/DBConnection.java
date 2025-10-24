package com.assignment.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // 🔧 Thông tin kết nối MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/assignment_nft"; // tên DB bạn vừa tạo
    private static final String USER = "root"; // tài khoản phpMyAdmin
    private static final String PASSWORD = ""; // mật khẩu (để trống nếu không đặt)

    // 🧠 Hàm tạo kết nối
    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Nạp driver MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Tạo kết nối
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Kết nối MySQL thành công!");
        } catch (ClassNotFoundException e) {
            System.out.println("❌ Không tìm thấy Driver MySQL!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("❌ Lỗi khi kết nối MySQL!");
            e.printStackTrace();
        }
        return conn;
    }
}
