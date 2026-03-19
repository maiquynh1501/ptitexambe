document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("user-login-form");
  if (!form) return;

  form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const username = form.username.value.trim();
    const password = form.password.value.trim();

    if (!username || !password) {
      alert("Vui lòng nhập đầy đủ thông tin");
      return;
    }

    try {
      const res = await fetch("http://localhost:8080/auth/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json"
        },
        body: JSON.stringify({
          username: username,
          password: password
        })
      });

      const data = await res.json();

      if (data.success) {
        alert("Login OK");

        localStorage.setItem("user", JSON.stringify(data.data.user));
        window.location.href = "user-home.html";
      } else {
        alert("Sai tài khoản hoặc mật khẩu");
      }

    } catch (err) {
      alert("Không kết nối được server");
      console.error(err);
    }
  });
});