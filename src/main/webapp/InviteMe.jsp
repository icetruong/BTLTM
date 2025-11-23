<%@page import="java.util.List"%>
<%@page import="java.util.Base64"%>
<%@page import="Model.Bean.User"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Lời mời kết bạn</title>
    <meta name="viewport" content="width=device-width, initial-scale=1" />

    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

    <style>
        :root{
            --primary:#2F6FEB;
            --text:#1f2a44;
            --muted:#667085;
            --bg:#f6f7fb;
        }

        body{
            margin:0;background:var(--bg);
            font-family:system-ui,-apple-system,Segoe UI,Roboto;
        }

        .wrap{
            max-width:900px;margin:24px auto;padding:0 16px;
        }

        h2{
            font-size:22px;font-weight:700;margin-bottom:20px;
            color:var(--text);
        }

        .list{
            display:grid;
            grid-template-columns:repeat(auto-fill,minmax(260px,1fr));
            gap:16px;
        }

        .card{
            display:flex;align-items:center;gap:14px;
            background:#fff;
            border:1px solid #e5e7ef;
            border-radius:14px;
            padding:12px;
            box-shadow:0 6px 18px rgba(0,0,0,0.05);
        }

        .avatar{
            width:56px;height:56px;border-radius:50%;
            object-fit:cover;border:1px solid #ddd;
            flex-shrink:0;
        }

        .name{
            font-weight:700;color:var(--text);
        }

        .actions{
            margin-left:auto;
            display:flex;flex-direction:column;gap:6px;
        }

        button{
            border:0;border-radius:10px;
            padding:8px 12px;font-weight:600;
            cursor:pointer;font-size:14px;
        }

        .accept{ background:var(--primary);color:#fff; }
        .reject{ background:#eee;color:#444; }

        .empty{
            margin-top:10px;color:var(--muted);
            font-size:15px;
        }
    </style>
</head>
<body>

<div class="wrap">

    <h2><i class="fa-solid fa-user-group"></i> Lời mời kết bạn</h2>

    <%
        List<User> requests = (List<User>) request.getAttribute("requests");
    %>

    <div class="list">
        <%
            if (requests != null && !requests.isEmpty()) {
                for (User u : requests) {
                    if (u == null) continue;

                    String name = u.getDisplayName();
                    String uid  = u.getId().toString();

                    String avatar;
                    if (u.getAvatar() != null && u.getAvatar().length > 0) {
                        avatar = "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(u.getAvatar());
                    } else {
                        avatar = "assets/default-avatar.jpg";
                    }
        %>

        <div class="card">
            <img class="avatar" src="<%= avatar %>" alt="avatar">

            <div class="name"><%= name %></div>

            <div class="actions">
                <form method="post" action="HandleInviteRequestServlet">
                    <input type="hidden" name="fromUser" value="<%= uid %>">
                    <button type="submit" name="accept" class="accept">Chấp nhận</button>
                </form>

                <form method="post" action="HandleInviteRequestServlet">
                    <input type="hidden" name="fromUser" value="<%= uid %>">
                    <button type="submit" name="reject" class="reject">Từ chối</button>
                </form>
            </div>
        </div>

        <%
                }
            } else {
        %>

        <div class="empty">Không có lời mời nào gửi đến bạn.</div>

        <% } %>
    </div>

</div>

</body>
</html>
