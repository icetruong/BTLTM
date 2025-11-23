<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>VideoConnect - Đăng ký</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>

  <style>
    :root{ --primary:#2F6FEB; --text:#0b1220; --muted:#667085; --bg:#f3f5f8; --card:#fff; }
    *{box-sizing:border-box}
    body{margin:0;background:var(--bg);color:var(--text);
      font-family:system-ui,-apple-system,Segoe UI,Roboto,Helvetica,Arial,sans-serif;}
    .wrap{min-height:100vh;display:flex;align-items:center;justify-content:center;padding:24px;}
    .card{width:100%;max-width:430px;background:var(--card);border-radius:20px;
      box-shadow:0 12px 32px rgba(16,24,40,.08);padding:32px 34px;}
    .brand{text-align:center;margin-bottom:18px;}
    .brand .logo{width:52px;height:52px;border-radius:14px;background:#2F6FEB;
      display:flex;align-items:center;justify-content:center;margin:0 auto 10px;color:#fff;font-size:26px;}
    .brand-text{font-size:20px;font-weight:700;text-align:center;}
    h1{font-size:28px;line-height:1.2;margin:14px 0 18px;text-align:center;}
    .field{margin-bottom:14px;position:relative;}
    .field input{width:100%;padding:12px 44px;border:1px solid #e2e6ef;border-radius:12px;
      font-size:15px;background:#fff;outline:none;transition:.15s;}
    .field input:focus{border-color:#2F6FEB;box-shadow:0 0 0 3px rgba(47,111,235,.12)}
    .field .icon{position:absolute;left:14px;top:50%;transform:translateY(-50%);color:#98a2b3;font-size:16px;}
    .toggle{position:absolute;right:14px;top:50%;transform:translateY(-50%);
      cursor:pointer;color:#98a2b3;font-size:16px;}
    .btn{width:100%;border:0;border-radius:12px;padding:14px;font-weight:600;background:#2F6FEB;
      color:#fff;font-size:16px;cursor:pointer;box-shadow:0 6px 14px rgba(47,111,235,.25);margin-top:8px;}
    .link-under{text-align:center;margin:10px 0 18px;font-size:14px;}
    .link-under a{color:#2F6FEB;text-decoration:none;font-weight:600}
    .hint{color:#dc2626;font-size:14px;text-align:center;margin-bottom:12px;}
    .footer{text-align:center;margin-top:14px;font-size:13px;color:#667085;}
  </style>
</head>
<body>
<div class="wrap">
  <div class="card">

    <div class="brand">
      <div class="logo"><i class="fa-solid fa-video"></i></div>
      <div class="brand-text">VideoConnect</div>
    </div>

    <h1>Đăng ký</h1>

    <c:if test="${not empty error}">
      <div class="hint">${error}</div>
    </c:if>

    <!-- Đăng ký tài khoản -->
    <form id="registerForm" action="RegisterServlet" method="post" novalidate>
      <div class="field">
        <span class="icon"><i class="fa-regular fa-user"></i></span>
        <input type="text" name="username" placeholder="Nhập Email hoặc Username" required />
      </div>

      <div class="field">
        <span class="icon"><i class="fa-solid fa-lock"></i></span>
        <input type="password" id="password" name="password" placeholder="Mật khẩu" required />
        <span class="toggle" id="togglePwd1"><i class="fa-regular fa-eye"></i></span>
      </div>

      <div class="field">
        <span class="icon"><i class="fa-solid fa-lock"></i></span>
        <input type="password" id="confirm" name="confirmPassword" placeholder="Nhập lại mật khẩu" required/>
        <span class="toggle" id="togglePwd2"><i class="fa-regular fa-eye"></i></span>
      </div>

      <div class="link-under">
        <!-- Ở dưới là link Đăng nhập -->
        <a href="login.jsp">Đăng nhập</a>
      </div>

      <button class="btn" type="submit">Đăng ký</button>
    </form>

    <div class="footer">© <script>document.write(new Date().getFullYear())</script> VideoConnect</div>
  </div>
</div>

<script>
  // show/hide
  const pwd = document.getElementById('password');
  const cf = document.getElementById('confirm');
  document.getElementById('togglePwd1').onclick = () => {
    pwd.type = pwd.type === 'password' ? 'text' : 'password';
    event.currentTarget.innerHTML = pwd.type === 'password'
      ? '<i class="fa-regular fa-eye"></i>' : '<i class="fa-regular fa-eye-slash"></i>';
  };
  document.getElementById('togglePwd2').onclick = () => {
    cf.type = cf.type === 'password' ? 'text' : 'password';
    event.currentTarget.innerHTML = cf.type === 'password'
      ? '<i class="fa-regular fa-eye"></i>' : '<i class="fa-regular fa-eye-slash"></i>';
  };
</script>
</body>
</html>
