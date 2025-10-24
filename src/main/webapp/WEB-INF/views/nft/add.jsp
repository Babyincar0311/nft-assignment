<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <title>Thêm NFT</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Thêm NFT mới</h2>

    <!-- Hiển thị lỗi nếu validate không hợp lệ -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Form thêm NFT -->
    <form method="post">
        <div class="mb-3">
            <label>Tên NFT</label>
            <input type="text" name="name" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Mô tả</label>
            <textarea name="description" class="form-control"></textarea>
        </div>
        <div class="mb-3">
            <label>Ảnh URL</label>
            <input type="text" name="imageUrl" class="form-control">
        </div>
        <div class="mb-3">
            <label>Giá</label>
            <input type="number" step="0.01" name="price" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Tác giả</label>
            <input type="text" name="creator" class="form-control" required>
        </div>
        <div class="mb-3">
            <label>Danh mục</label>
            <select name="categoryCode" class="form-control">
                <option value="tranh_ky_thuat_so">Tranh kỹ thuật số</option>
                <option value="am_thanh">Âm thanh</option>
                <option value="video">Video</option>
                <option value="gif">GIF</option>
                <option value="3d_model">3D Model</option>
            </select>
        </div>
        <div class="mb-3">
            <label>Wallet Address</label>
            <input type="text" name="walletAddress" class="form-control">
        </div>
        <div class="mb-3">
            <label>Trạng thái</label>
            <select name="status" class="form-control">
                <option value="đang bán">Đang bán</option>
                <option value="đã bán">Đã bán</option>
                <option value="không bán">Không bán</option>
            </select>
        </div>
        <button type="submit" class="btn btn-success">Thêm NFT</button>
    </form>
</div>
</body>
</html>

