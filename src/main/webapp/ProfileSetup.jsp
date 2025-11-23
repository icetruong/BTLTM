<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Hoàn thiện hồ sơ</title>
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <link rel="stylesheet"
        href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css"/>
  <style>
    :root{ --primary:#2F6FEB; --text:#0b1220; --muted:#667085; --bg:#f3f5f8; --card:#fff; }
    *{box-sizing:border-box}
    body{margin:0;background:var(--bg);color:var(--text);
      font-family:system-ui,-apple-system,Segoe UI,Roboto,Helvetica,Arial,sans-serif;}
    .wrap{min-height:100vh;display:flex;align-items:center;justify-content:center;padding:24px;}
    .card{width:100%;max-width:520px;background:var(--card);border-radius:20px;
      box-shadow:0 12px 32px rgba(16,24,40,.08);padding:28px 34px;}
    h1{font-size:24px;text-align:center;margin:8px 0 18px;}
    .row{display:grid;grid-template-columns:1fr;gap:14px;}
    .field{position:relative;}
    .field input[type="text"], .field input[type="file"], .field textarea{
      width:100%;padding:12px;border:1px solid #e2e6ef;border-radius:12px;font-size:15px;
      outline:none;background:#fff;transition:.15s;}
    .field input:focus, .field textarea:focus{border-color:#2F6FEB;box-shadow:0 0 0 3px rgba(47,111,235,.12)}
    .gender{display:flex;align-items:center;gap:20px;padding:6px 2px;color:#0b1220;}
    .btn{width:100%;border:0;border-radius:12px;padding:14px;font-weight:600;background:#2F6FEB;
      color:#fff;font-size:16px;cursor:pointer;box-shadow:0 6px 14px rgba(47,111,235,.25);margin-top:8px;}
    .preview{display:flex;align-items:center;gap:12px;margin-bottom:6px;}
    .preview img{width:64px;height:64px;border-radius:50%;object-fit:cover;border:1px solid #e2e6ef;}
  </style>
</head>
<body>
<div class="wrap">
  <div class="card">
    <h1>Thêm thông tin cá nhân</h1>

    <!-- Sau khi đăng ký thành công, chuyển qua trang này để bổ sung thông tin -->
    <form action="ProfileServlet" method="post" enctype="multipart/form-data">

      <!-- Avatar -->
      <div class="field">
		  <div class="preview">
		    <img id="avatarPreview"
		         src="${pageContext.request.contextPath}/assets/default-avatar.jpg"
		         alt="avatar"
		         style="width:64px;height:64px;border-radius:50%;object-fit:cover;border:1px solid #e2e6ef;">
		    <div>
		      <label><strong>Đổi ảnh đại diện</strong></label><br/>
		      <input type="file" name="avatar" accept="image/*" />
		    </div>
		  </div>
		</div>

      <!-- Tên hiển thị -->
      <div class="field">
        <input type="text" name="displayName" placeholder="Tên hiển thị" required />
      </div>

      <!-- Giới tính -->
      <div class="gender">
        <label><input type="radio" name="gender" value="1"> Nam</label>
        <label><input type="radio" name="gender" value="0"> Nữ</label>
      </div>

      <!-- Địa chỉ -->
      <div class="field">
        <textarea name="address" rows="3" placeholder="Địa chỉ"></textarea>
      </div>

      <button class="btn" type="submit">Lưu thông tin</button>
    </form>
  </div>
</div>

<script>
  // Preview avatar khi chọn file
  const input = document.querySelector('input[type="file"][name="avatar"]');
  const img = document.getElementById('avatarPreview');
  input?.addEventListener('change', (e)=>{
    const file = e.target.files && e.target.files[0];
    if(!file) return;
    const reader = new FileReader();
    reader.onload = ev => img.src = ev.target.result;
    reader.readAsDataURL(file);
  });
</script>
</body>
</html>
