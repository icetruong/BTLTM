<%@page import="java.util.List"%>
<%@page import="java.util.Base64"%>
<%@page import="Model.Bean.User"%>
<%@page import="Model.Bean.Account"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>VideoConnect - Welcome</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />

  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

  <style>
    :root{ --primary:#2F6FEB; --text:#0b1220; --muted:#667085; --bg:#f6f7fb; --card:#fff; }
    *{box-sizing:border-box}
    body{margin:0;font-family:system-ui,-apple-system,Segoe UI,Roboto,Helvetica,Arial,sans-serif;background:var(--bg);color:var(--text);}
    a{color:inherit;text-decoration:none}
    .nav{position:sticky; top:0; z-index:50; background:#fff; border-bottom:1px solid #eef0f4;}
    .nav .inner{
      max-width:1100px; margin:0 auto; display:flex; align-items:center; justify-content:space-between;
      padding:10px 16px; gap:16px;
    }
    .brand{display:flex; align-items:center; gap:10px;}
    .brand img{height:28px;}
     .brand .logo{
	    width:52px;
	    height:52px;
	    border-radius:14px;
	    background:var(--primary);
	    display:flex;
	    align-items:center;
	    justify-content:center;
	    color:#fff;
	    font-size:26px;
	}
        
    .menu{display:flex; align-items:center; gap:18px;}
    .menu a{padding:8px 10px; border-radius:10px; color:#1f2a44; font-weight:500}
    .menu a.active, .menu a:hover{background:#eef4ff; color:#2346c7;}

    .right{display:flex; align-items:center; gap:10px;}
    .btn{padding:8px 14px; border-radius:10px; font-weight:600; border:1px solid #e5e7ef; background:#fff;}
    .btn.primary{background:var(--primary); color:#fff;}

    .avatar-btn{display:flex; align-items:center; gap:6px; cursor:pointer; position:relative;}
    .avatar{width:34px; height:34px; border-radius:50%; object-fit:cover; border:1px solid #e6e9f2;}
    .caret{font-size:12px; color:#98a2b3;}
    .dropdown{
      position:absolute; right:0; top:48px; background:#fff; border:1px solid #eef0f4;
      border-radius:12px; box-shadow:0 12px 24px rgba(16,24,40,.08); min-width:210px;
      display:none; overflow:hidden;
    }
    .dropdown a{
      display:flex; align-items:center; gap:10px; padding:10px 12px; color:#1f2a44;
    }
    .dropdown a:hover{background:#f6f8ff;}

    .content{max-width:1100px; margin:24px auto; padding:0 16px;}
    .friends {
    margin-top: 10px;
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
    gap: 14px;
  }
  .friend-card {
    display: flex;
    align-items: center;
    gap: 12px;
    padding: 10px 12px;
    background:#fff;
    border:1px solid #eef0f4;
    border-radius:12px;
    box-shadow:0 6px 16px rgba(16,24,40,.06);
    transition: transform .08s ease;
  }
  .friend-card:hover { transform: translateY(-2px); background:#fdfdff; }
  .friend-avatar {
    width:44px; height:44px; border-radius:50%;
    object-fit:cover; border:1px solid #e6e9f2;
    flex-shrink:0;
  }
  .friend-name { font-weight:600; color:#1f2a44; }
  .empty-hint { color:#667085; font-size:14px; margin-top:6px; }
  </style>
</head>
<body>
<%
    // Lấy session dữ liệu
    User u = (User) request.getSession().getAttribute("user");
%>
<header class="nav">
  <div class="inner">
    <!-- Logo -->
    <a class="brand" href="HomeServlet">
      <span class="logo"><i class="fa-solid fa-video"></i></span>
      <span style="font-weight:700;color:#1f2a44;">VideoConnect</span>
    </a>

    <!-- Menu giữa -->
    <nav class="menu">
      <a href="HomeServlet" class="active">Trang chủ</a>
      <a href="FriendSearchServlet">Tìm bạn bè</a>
      <a href="HandleInviteRequestServlet">Lời mời kết bạn</a>
    </nav>

    <!-- Phần phải -->
    <div class="right">

      <% if (u != null) {
    	  
	String avatar = Base64.getEncoder().encodeToString(u.getAvatar());%>
      <!-- ĐÃ ĐĂNG NHẬP -->
      <div class="avatar-btn" id="avatarBtn">
         <img class="avatar" src="data:image/jpeg;base64,<%= avatar %>" alt="avatar">
        <i class="fa-solid fa-caret-down caret"></i>

        <div class="dropdown" id="dropdownMenu">
          <a href="ProfileServlet?userID=<%=u.getId().toString()%>"><i class="fa-regular fa-user"></i> Thông tin cá nhân</a>
          <a href="LogoutServlet"><i class="fa-solid fa-arrow-right-from-bracket"></i> Đăng xuất</a>
        </div>
      </div>

      <% } 
      else 
      { %>
      <!-- CHƯA ĐĂNG NHẬP -->
      <a class="btn" href="LoginServlet">Đăng nhập</a>
      <a class="btn primary" href="RegisterServlet">Đăng ký</a>
      <% } %>

    </div>
  </div>
</header>

<main class="content">
	<%
    List<User> friends = (List<User>) request.getAttribute("friends");
	%>
	<%=friends %>
  <h2>Chào mừng đến với VideoConnect 👋</h2>
  <h3>Danh sách bạn bè</h3>
<div class="friends">
	<%
    if (friends != null && !friends.isEmpty()) {
        for (User fu : friends) {
            String fName = fu.getDisplayName();
            String fID = fu.getId().toString();
            String fAvatar = Base64.getEncoder().encodeToString(fu.getAvatar());
	%>
    <a class="friend-card" href="ProfileServlet?userID=<%= fID %>">
        <img class="friend-avatar" src="data:image/jpeg;base64,<%= fAvatar %>" alt="avatar">
        <span class="friend-name"><%= fName %></span>
    </a>
    <form action="HomeServlet" method="post" style="display:inline;">
        <input type="hidden" name="targetId" value="<%= fID %>"/>
        <button class="btn" name="delete" type="submit">Hủy kết bạn</button>
    </form>
	<%
        }
    } else {
	%>
    <div class="empty-hint">Bạn chưa có bạn bè nào. Hãy vào “Tìm bạn bè” để gửi lời mời nhé.</div>
	<%
    }
	%>
</div>
</main>

<script>
  const btn = document.getElementById('avatarBtn');
  const dd = document.getElementById('dropdownMenu');

  if (btn && dd) {
    btn.onclick = function(e){
      e.stopPropagation();
      dd.style.display = dd.style.display === 'block' ? 'none' : 'block';
    }
    document.onclick = function(){
      dd.style.display = 'none';
    }
  }
</script>

</body>
</html>
