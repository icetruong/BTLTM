<%@page import="java.util.Base64"%>
<%@page import="Model.Bean.User"%>
<%@page import="Model.Bean.Account"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Hồ sơ cá nhân - VideoConnect</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
  <style>
    :root{ --primary:#2F6FEB; --text:#0b1220; --muted:#667085; --bg:#f6f7fb; --card:#fff; }
    *{ box-sizing:border-box }
    body{ margin:0; font-family:system-ui,-apple-system,Segoe UI,Roboto,Helvetica,Arial,sans-serif;
          background:var(--bg); color:var(--text); }
    .wrap{ max-width:900px; margin:28px auto; padding:0 16px; }
    .card{
      background:var(--card); border:1px solid #eef0f4; border-radius:16px;
      box-shadow:0 10px 24px rgba(16,24,40,.06); padding:20px 22px;
    }
    .header{display:flex; align-items:center; gap:16px; margin-bottom:16px;}
    .avatar{width:92px; height:92px; border-radius:50%; object-fit:cover; border:1px solid #e6e9f2;}
    h1{font-size:22px; margin:0;}
    .muted{color:var(--muted); font-size:14px;}
    .grid{display:grid; grid-template-columns:1fr 1fr; gap:14px;}
    .item{padding:12px 14px; border:1px solid #eef0f4; border-radius:12px; background:#fff;}
    .label{font-size:12px; color:#667085; margin-bottom:6px;}
    .value{font-size:15px;}
    @media (max-width:720px){ .grid{grid-template-columns:1fr;} .header{flex-direction:column; align-items:flex-start;} }
    .back{ display:inline-flex; align-items:center; gap:8px; margin-bottom:12px;
           text-decoration:none; color:#1f2a44; font-weight:600; }
    .back:hover{ color:#2346c7; }
  </style>
</head>
<body>
<%
    Account acc = (Account) request.getAttribute("account");
    User user = (User) request.getAttribute("user");

    // Chuẩn bị avatar Base64 nếu có
    String avatarB64 = null;
    if (user != null && user.getAvatar() != null && user.getAvatar().length > 0) {
        avatarB64 = Base64.getEncoder().encodeToString(user.getAvatar());
    }

    // Lấy trường hiển thị
    String email = (acc != null && acc.getUsername() != null) ? acc.getUsername() : "(chưa có)";
    String displayName = (user != null && user.getDisplayName() != null) ? user.getDisplayName() : "(chưa có)";
    String address = (user != null && user.getAddress() != null) ? user.getAddress() : "(chưa có)";
    String genderText = "(chưa chọn)";
    if (user != null) {
        // boolean gender: true = Nam, false = Nữ (đi theo cách bạn đang dùng)
        genderText = user.getGender() ? "Nam" : "Nữ";
    }
%>

<div class="wrap">
  <a class="back" href="Welcome.jsp"><i class="fa-solid fa-arrow-left"></i> Quay lại Trang chủ</a>

  <div class="card">
    <div class="header">
      <% if (avatarB64 != null) { %>
        <img class="avatar" src="data:image/jpeg;base64,<%= avatarB64 %>" alt="avatar">
      <% } else { %>
        <img class="avatar" src="assets/default-avatar.jpg" alt="avatar">
      <% } %>

      <div>
        <h1><%= displayName %></h1>
        <div class="muted"><i class="fa-regular fa-envelope"></i> <%= email %></div>
      </div>
    </div>

    <div class="grid">
      <div class="item">
        <div class="label">Email</div>
        <div class="value"><%= email %></div>
      </div>

      <div class="item">
        <div class="label">Tên hiển thị</div>
        <div class="value"><%= displayName %></div>
      </div>

      <div class="item">
        <div class="label">Giới tính</div>
        <div class="value"><%= genderText %></div>
      </div>

      <div class="item" style="grid-column:1/-1">
        <div class="label">Địa chỉ</div>
        <div class="value"><%= address %></div>
      </div>
    </div>
  </div>
</div>
</body>
</html>
