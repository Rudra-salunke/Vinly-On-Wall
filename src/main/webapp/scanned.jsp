<%--
  Created by IntelliJ IDEA.
  User: RUDRA
  Date: 29-11-2026
  Time: 10:15
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Now playing on the wall</title>
  <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <main class="scanned">
    <div class="scanned-card">
      <p class="scanned-label">Playing on the wall</p>
      <h1><c:out value="${album.title}"/></h1>
      <h2><c:out value="${album.artist}"/></h2>
    </div>
  </main>
</body>
</html>
