<%@page import="java.util.Map"%>
<%@page import="java.util.List"%>
<%@page import="java.util.Base64"%>
<%@page import="Model.Bean.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Tìm bạn bè - VideoConnect</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
  <style>
    :root{ --primary:#2F6FEB; --text:#0b1220; --muted:#667085; --bg:#f6f7fb; --card:#fff; }
    *{box-sizing:border-box}
    body{margin:0;font-family:system-ui,-apple-system,Segoe UI,Roboto,Helvetica,Arial,sans-serif;background:var(--bg);color:var(--text);}
    a{color:inherit;text-decoration:none}

    .wrap{max-width:1100px;margin:20px auto;padding:0 16px;}
    .toolbar{display:flex;gap:10px;align-items:center;margin-bottom:14px;}
    .toolbar input[type="text"]{
      width:280px;padding:10px 12px;border:1px solid #e2e6ef;border-radius:10px;font-size:14px;outline:none;
    }
    .toolbar button{
      padding:10px 14px;border:none;border-radius:10px;background:var(--primary);color:#fff;font-weight:600;cursor:pointer;
    }

    .grid{ display:grid;grid-template-columns:repeat(auto-fill,minmax(220px,1fr));gap:14px; }
    .card{
      background:#fff;border:1px solid #eef0f4;border-radius:14px;padding:14px;
      box-shadow:0 8px 18px rgba(16,24,40,.06);display:flex;gap:12px;align-items:center;
    }
    .avatar{width:56px;height:56px;border-radius:50%;object-fit:cover;border:1px solid #e6e9f2;flex-shrink:0;}
    .name{font-weight:700;color:#1f2a44;}
    .sub{font-size:12px;color:#667085;margin-top:2px;}
    .actions{margin-left:auto;display:flex;gap:6px;flex-wrap:wrap;}
    .btn{
      padding:8px 10px;border:1px solid #e5e7ef;border-radius:10px;background:#fff;cursor:pointer;font-weight:600;
    }
    .pill{
      padding:8px 10px;border-radius:999px;background:#eff4ff;border:1px solid #dbe4ff;color:#2143c5;font-weight:700;
    }
    .empty{color:#667085;font-size:14px;margin-top:10px;}
  </style>
</head>
<body>
<div class="wrap">

  <!-- Thanh tìm kiếm -->
  <form class="toolbar" action="FriendSearchServlet" method="get">
    <input type="text" name="q" placeholder="Nhập tên cần tìm..." value="<%= request.getParameter("q")!=null?request.getParameter("q"):"" %>"/>
    <button type="submit"><i class="fa-solid fa-magnifying-glass"></i> Tìm kiếm</button>
  </form>

  <%
    List<User> users = (List<User>) request.getAttribute("users");
    Map<String,String> relations = (Map<String,String>) request.getAttribute("relations");
    User me = (User) session.getAttribute("user");
    String myId = (me!=null && me.getId()!=null) ? me.getId().toString() : null;
  %>

  <div class="grid">
  <%
    if (users != null && !users.isEmpty()) {
        for (User u : users) {
            if (u == null || u.getId() == null) continue;
            String uid  = u.getId().toString();
            // Ẩn chính mình
            if (myId != null && myId.equals(uid)) continue;

            String name = (u.getDisplayName()!=null && !u.getDisplayName().isEmpty()) ? u.getDisplayName() : "(Chưa đặt tên)";
            String avatarSrc;
            if (u.getAvatar()!=null && u.getAvatar().length>0) {
                String b64 = Base64.getEncoder().encodeToString(u.getAvatar());
                avatarSrc = "data:image/jpeg;base64,"+b64;
            } else {
                avatarSrc = request.getContextPath()+"/assets/default-avatar.jpg";
            }

            String st = (relations!=null) ? relations.get(uid) : null;
  %>
    <div class="card">
      <img class="avatar" src="<%= avatarSrc %>" alt="avatar">
      <div>
        <div class="name"><%= name %></div>
        <div class="sub"><%= uid %></div>
      </div>

      <div class="actions">
        <a class="btn" href="ProfileServlet?userID=<%= uid %>">Xem</a>

        <%
          if ("FRIEND".equals(st)) {
        %>
            <span class="pill">Bạn bè</span>
            <form action="FriendSearchServlet" method="post" style="display:inline;">
              <input type="hidden" name="targetId" value="<%= uid %>"/>
              <button class="btn" name="delete" type="submit">Hủy kết bạn</button>
            </form>
        <%
          } else if ("INVITEME".equals(st)) {
        %>
            <form action="FriendSearchServlet" method="post" style="display:inline;">
              <input type="hidden" name="targetId" value="<%= uid %>"/>
              <button class="btn" name="accept" type="submit">Chấp nhận</button>
            </form>
            <form action="FriendSearchServlet" method="post" style="display:inline;">
              <input type="hidden" name="targetId" value="<%= uid %>"/>
              <button class="btn" name="reject" type="submit">Từ chối</button>
            </form>
        <%
          } else if ("MEINVITE".equals(st)) {
        %>
            <span class="pill">Đang chờ chấp nhận</span>
            <form action="FriendSearchServlet" method="post" style="display:inline;">
              <input type="hidden" name="targetId" value="<%= uid %>"/>
              <button class="btn" name="delete" type="submit">Hủy lời mời</button>
            </form>
        <%
          } else {
            // NONE
        %>
            <form action="FriendSearchServlet" method="post" style="display:inline;">
              <input type="hidden" name="targetId" value="<%= uid %>"/>
              <button class="btn" name="add" type="submit">Kết bạn</button>
            </form>
        <%
          }
        %>
      </div>
    </div>
  <%
        }
    } else {
  %>
    <div class="empty">Không tìm thấy người dùng nào.</div>
  <%
    }
  %>
  </div>
</div>
</body>
</html>
