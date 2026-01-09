<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ticket Raised</title>

    <!-- ✅ IMPORTANT FIX -->
    <meta charset="UTF-8">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background-image: url("image/background.png");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;
            min-height: 100vh;

            padding-top: 70px;
            padding-bottom: 60px;
        }

        /* ---------- HEADER ---------- */
        header {
            width: 100%;
            height: 60px;
            background: linear-gradient(90deg, #1f2937, #374151);
            color: white;
            display: flex;
            align-items: center;
            justify-content: flex-start;
            padding-left: 30px;
            font-size: 22px;
            font-weight: bold;
            position: fixed;
            top: 0;
            left: 0;
            z-index: 1000;
        }

        /* ---------- SUCCESS BOX ---------- */
        .success-container {
            width: 35%;
            margin: 120px auto;
            padding: 30px;
            text-align: center;
            background: rgba(255, 255, 255, 0.85);
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.4);
        }

        .success-container h2 {
            color: #16a34a;
            margin-bottom: 20px;
            font-size: 22px;
        }

        .success-container a {
            display: inline-block;
            margin: 10px;
            padding: 10px 18px;
            text-decoration: none;
            color: white;
            background-color: #2563eb;
            border-radius: 5px;
            font-size: 15px;
        }

        .success-container a:hover {
            background-color: #1e40af;
        }

        /* ---------- FOOTER ---------- */
        footer {
            width: 100%;
            height: 45px;
            position: fixed;
            bottom: 0;
            left: 0;
            background-color: #111827;
            color: #d1d5db;
            display: flex;
            align-items: center;
            justify-content: center;
            font-size: 14px;
            z-index: 1000;
        }
    </style>
</head>

<body>

<!-- ===== HEADER ===== -->
<header>
    ABC Company
</header>

<!-- ===== SUCCESS MESSAGE ===== -->
<div class="success-container">
    <h2> ✔ Complaint Raised Successfully</h2>

    <a href="userHome">Go to Home</a>
    <a href="raiseComplaint.jsp">Raise Another Ticket</a>
</div>

<!-- ===== FOOTER ===== -->
<footer>
    © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
</footer>

</body>
</html>
