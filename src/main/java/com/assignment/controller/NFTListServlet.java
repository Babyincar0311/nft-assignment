package com.assignment.controller;
import com.assignment.dao.NFTDAO;
import com.assignment.model.NFT;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/nfts")
public class NFTListServlet extends HttpServlet {

    private NFTDAO nftDAO = new NFTDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Lấy tham số page và limit
        int page = 1;
        int limit = 10;
        try {
            if (request.getParameter("page") != null)
                page = Integer.parseInt(request.getParameter("page"));
            if (request.getParameter("limit") != null)
                limit = Integer.parseInt(request.getParameter("limit"));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }

        // Lấy danh sách NFT đang bán
        List<NFT> nfts = nftDAO.getNFTs(page, limit);
        request.setAttribute("nfts", nfts);
        request.setAttribute("currentPage", page);
        request.setAttribute("limit", limit);

        // Chuyển tiếp đến JSP
        request.getRequestDispatcher("/WEB-INF/views/nft/list.jsp").forward(request, response);
    }
}
