<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login | Smart Ticket System</title>

    <style>
        * {
            box-sizing: border-box;
        }

        :root {
            --header-height: 60px;
            --footer-height: 55px;
        }

        body {
            margin: 0;
            font-family: Arial, Helvetica, sans-serif;
            min-height: 100vh;

            background-image: url("image/background.png");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
        }

        /* ================= HEADER ================= */
        header {
            height: var(--header-height);
            background: linear-gradient(90deg, #1f2937, #374151);
            color: white;
            padding: 0 40px;
            display: flex;
            align-items: center;
            font-size: 20px;
            font-weight: bold;
        }

        /* ================= MAIN ================= */
        .main-container {
            min-height: calc(100vh - var(--header-height) - var(--footer-height));
            display: flex;
            justify-content: center;
            align-items: center;
        }

        /* ================= LOGIN BOX ================= */
        .login-box {
            width: 380px;
            background: rgba(255, 255, 255, 0.85);
            border-radius: 14px;
            padding: 30px;
            box-shadow: 0 15px 40px rgba(0,0,0,0.25);
        }

        .login-box h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #1f2937;
        }

        .login-box label {
            display: block;
            margin-bottom: 6px;
            font-weight: bold;
            color: #374151;
        }

        .login-box input {
            width: 100%;
            padding: 12px;
            margin-bottom: 18px;
            border-radius: 6px;
            border: 1px solid #cbd5e1;
            font-size: 14px;
        }

        .login-box button {
            width: 100%;
            padding: 12px;
            background-color: #2563eb;
            color: white;
            border: none;
            border-radius: 6px;
            font-size: 15px;
            font-weight: bold;
            cursor: pointer;
        }

        .login-box button:hover {
            background-color: #1d4ed8;
        }

        .login-box p {
            text-align: center;
            margin-top: 18px;
            font-size: 14px;
        }

        .login-box a {
            color: #2563eb;
            font-weight: bold;
            text-decoration: none;
        }

        .login-box a:hover {
            text-decoration: underline;
        }

        /* ================= ERROR MESSAGE ================= */
        .error {
            color: red;
            text-align: center;
            font-weight: bold;
            margin-bottom: 15px;
        }

        /* ================= FOOTER ================= */
        footer {
            height: var(--footer-height);
            background-color: #111827;
            color: #d1d5db;
            position: fixed;
            bottom: 0;
            left: 0;
            width: 100%;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
            font-weight: bold;
        }
    </style>
</head>

<body>

<!-- ===== HEADER ===== -->
<header>
    ABC Company
</header>

<!-- ===== MAIN CONTENT ===== -->
<div class="main-container">
    <div class="login-box">
        <h2>Login</h2>

        <!-- Error Message -->
        <%
            String error = request.getParameter("error");
            if ("invalid".equals(error)) {
        %>
            <div class="error">Invalid Username or Password</div>
        <%
            }
        %>

        <form action="<%= request.getContextPath() %>/login" method="post">

            <label>Username</label>
            <input type="text" name="username" required>

            <label>Password</label>
            <input type="password" name="password" required>

            <button type="submit">Login</button>
        </form>

        <p>
            Don’t have an account?
            <a href="signup.jsp">Sign Up</a>
        </p>
    </div>
</div>

<!-- ===== FOOTER ===== -->
<footer>
    © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
</footer>

</body>
</html>
