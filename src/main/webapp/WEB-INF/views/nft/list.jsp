<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Danh sách NFT</title>
    <link rel="stylesheet" href="/NFTGallery/assets/bootstrap.min.css">
</head>
<body>
<div class="container mt-4">
    <h2>Danh sách NFT đang bán</h2>
    <table class="table table-bordered mt-3">
        <thead>
        <tr>
            <th>Thumbnail</th>
            <th>Tên NFT</th>
            <th>Giá</th>
            <th>Người tạo</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="nft" items="${nfts}">
            <tr>
                <td><img src="${nft.imageUrl}" alt="Thumbnail" width="100"></td>
                <td>${nft.name}</td>
                <td>${nft.price}</td>
                <td>${nft.creator}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>
</body>
</html>
