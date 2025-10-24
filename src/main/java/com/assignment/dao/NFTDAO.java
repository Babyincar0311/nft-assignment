package com.assignment.dao;

import com.assignment.model.NFT;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NFTDAO {

    // Lấy NFT đang bán với phân trang
    public List<NFT> getNFTs(int page, int limit) {
        List<NFT> list = new ArrayList<>();
        String sql = "SELECT * FROM nfts WHERE status='đang bán' ORDER BY created_at DESC LIMIT ? OFFSET ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, limit);
            ps.setInt(2, (page - 1) * limit);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                NFT nft = new NFT(
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("image_url"),
                        rs.getDouble("price"),
                        rs.getTimestamp("created_at"),
                        rs.getString("creator"),
                        rs.getString("category_code"),
                        rs.getString("wallet_address"),
                        rs.getString("status")
                );
                nft.setId(rs.getInt("id"));
                list.add(nft);
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public boolean addNFT(NFT nft) {
        String sql = "INSERT INTO nfts(name, description, image_url, price, created_at, creator, category_code, wallet_address, status) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nft.getName());
            ps.setString(2, nft.getDescription());
            ps.setString(3, nft.getImageUrl());
            ps.setDouble(4, nft.getPrice());
            ps.setTimestamp(5, nft.getCreatedAt());
            ps.setString(6, nft.getCreator());
            ps.setString(7, nft.getCategoryCode());
            ps.setString(8, nft.getWalletAddress());
            ps.setString(9, nft.getStatus());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateNFT(NFT nft) {
        String sql = "UPDATE nfts SET name=?, description=?, image_url=?, price=?, creator=?, category_code=?, wallet_address=?, status=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nft.getName());
            ps.setString(2, nft.getDescription());
            ps.setString(3, nft.getImageUrl());
            ps.setDouble(4, nft.getPrice());
            ps.setString(5, nft.getCreator());
            ps.setString(6, nft.getCategoryCode());
            ps.setString(7, nft.getWalletAddress());
            ps.setString(8, nft.getStatus());
            ps.setInt(9, nft.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean deleteNFT(int id) {
        String sql = "DELETE FROM nfts WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public NFT getNFTById(int id) {
        String sql = "SELECT * FROM nfts WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                NFT nft = new NFT(
                        rs.getString("name"),
                        rs.getString("description"),
                        rs.getString("image_url"),
                        rs.getDouble("price"),
                        rs.getTimestamp("created_at"),
                        rs.getString("creator"),
                        rs.getString("category_code"),
                        rs.getString("wallet_address"),
                        rs.getString("status")
                );
                nft.setId(rs.getInt("id"));
                return nft;
            }

        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }
}
