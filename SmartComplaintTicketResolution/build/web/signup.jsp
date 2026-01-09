<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Sign Up | Smart Ticket System</title>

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

            background-image: url("image/background.png");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;

            min-height: 100vh;
        }

        /* ===== HEADER ===== */
        header {
            height: var(--header-height);
            background: linear-gradient(90deg, #1f2937, #374151);
            color: white;
            padding: 0 40px;
            display: flex;
            align-items: center;
            font-size: 22px;
            font-weight: bold;
        }

        /* ===== CENTER AREA ===== */
        .signup-container {
            height: calc(100vh - var(--header-height) - var(--footer-height));
            display: flex;
            align-items: center;
            justify-content: center;
        }

        /* ===== SIGNUP BOX ===== */
        .signup-box {
            width: 400px;
            background: rgba(255, 255, 255, 0.25);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            border-radius: 14px;
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
            padding: 30px;
        }

        .signup-box h2 {
            text-align: center;
            margin-bottom: 25px;
            color: #111827;
        }

        .signup-box label {
            display: block;
            font-weight: bold;
            margin-bottom: 6px;
            color: #1f2937;
        }

        .signup-box input,
        .signup-box select {
            width: 100%;
            padding: 12px;
            margin-bottom: 18px;
            border-radius: 6px;
            border: 1px solid #cbd5f5;
            font-size: 14px;
        }

        .signup-box input[type="submit"] {
            background-color: #2563eb;
            color: white;
            border: none;
            font-weight: bold;
            cursor: pointer;
        }

        .signup-box input[type="submit"]:hover {
            background-color: #1d4ed8;
        }

        .signup-box p {
            text-align: center;
            margin-top: 18px;
        }

        .signup-box a {
            color: #1d4ed8;
            font-weight: bold;
            text-decoration: none;
        }

        .signup-box a:hover {
            text-decoration: underline;
        }

        /* ===== FIXED FOOTER ===== */
        footer {
            height: var(--footer-height);
            position: fixed;
            bottom: 0;
            left: 0;
            width: 100%;
            background-color: #111827;
            color: #d1d5db;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
        }
    </style>
</head>

<body>

    <!-- Header -->
    <header>
        ABC Company
    </header>

    <!-- Centered Signup Form -->
    <div class="signup-container">
        <div class="signup-box">

            <h2>Create Account</h2>

            <form action="SignupServlet" method="post">
                <label>Username</label>
                <input type="text" name="username" required>

                <label>Password</label>
                <input type="password" name="password" required>

                <label>Role</label>
                <select name="role" required>
                    <option value="USER">User</option>
                    <option value="ENGINEER">Engineer</option>
                    <option value="ADMIN">Admin</option>
                </select>

                <input type="submit" value="Register">
            </form>

            <p>
                Already have an account?
                <a href="login.jsp">Back to Login</a>
            </p>

        </div>
    </div>

    <!-- Footer -->
    <footer>
        © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
    </footer>

</body>
</html>
