package com.assignment.controller;

import com.assignment.dao.NFTDAO;
import com.assignment.model.NFT;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet("/add-nft") // URL truy cập form thêm NFT
public class AddNFTServlet extends HttpServlet {

    private NFTDAO nftDAO = new NFTDAO(); // kết nối database

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // SỬA: Thêm /nft/ vào đường dẫn để khớp với cấu trúc thư mục
        request.getRequestDispatcher("/WEB-INF/views/nft/add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Nhận dữ liệu từ form
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String imageUrl = request.getParameter("imageUrl");
        // Chú ý: Cần xử lý lỗi NumberFormatException nếu price không phải là số hợp lệ
        try {
            double price = Double.parseDouble(request.getParameter("price"));
            String creator = request.getParameter("creator");
            String categoryCode = request.getParameter("categoryCode");
            String walletAddress = request.getParameter("walletAddress");
            String status = request.getParameter("status");

            // Validate cơ bản
            if (name == null || name.length() < 5 || price <= 0 || creator == null || creator.isEmpty()) {
                request.setAttribute("error", "Vui lòng điền đúng thông tin NFT");
                // SỬA: Thêm /nft/ vào đường dẫn nếu validate thất bại
                request.getRequestDispatcher("/WEB-INF/views/nft/add.jsp").forward(request, response);
                return;
            }

            // Tạo NFT mới
            NFT nft = new NFT(name, description, imageUrl, price, new Timestamp(System.currentTimeMillis()),
                    creator, categoryCode, walletAddress, status);

            // Thêm vào database
            nftDAO.addNFT(nft);

            // Chuyển về trang danh sách NFT (Nên dùng ContextPath)
            response.sendRedirect(request.getContextPath() + "/nfts");

        } catch (NumberFormatException e) {
            // Xử lý khi giá (price) không phải là số
            request.setAttribute("error", "Giá phải là một số hợp lệ.");
            // SỬA: Thêm /nft/ vào đường dẫn nếu lỗi format
            request.getRequestDispatcher("/WEB-INF/views/nft/add.jsp").forward(request, response);
        }
    }
}