<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Raise Complaint</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background-image: url("<%=request.getContextPath()%>/image/background.png");
            background-size: cover;
            background-position: center;
            background-repeat: no-repeat;

            min-height: 100vh;

            /* ✅ IMPORTANT FIX */
            padding-top: 70px;   /* header height + gap */
            padding-bottom: 60px;/* footer height + gap */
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

        /* ---------- FORM CONTAINER ---------- */
        .container {
            background: rgba(255, 255, 255, 0.25);
            backdrop-filter: blur(12px);
            -webkit-backdrop-filter: blur(12px);
            width: 40%;
            margin: 40px auto;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.4);
        }

        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 20px;
        }

        label {
            font-weight: bold;
        }

        select, textarea, input[type="submit"] {
            width: 100%;
            padding: 10px;
            margin-top: 8px;
            margin-bottom: 15px;
            border-radius: 5px;
            border: 1px solid #ccc;
        }

        textarea {
            resize: none;
            height: 100px;
        }

        input[type="submit"] {
            background-color: #007BFF;
            color: white;
            border: none;
            font-size: 16px;
            cursor: pointer;
        }

        input[type="submit"]:hover {
            background-color: #0056b3;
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

<!-- ===== FORM ===== -->
<div class="container">
    <h2>Raise Complaint</h2>

    <form action="<%= request.getContextPath() %>/raiseTicket" method="post">

        <label>Category:</label>
        <select name="category" required>
            <option value="">-- Select Category --</option>
            <option>Server</option>
            <option>Network</option>
            <option>Software</option>
            <option>Hardware</option>
        </select>

        <label>Issue Description:</label>
        <textarea name="issue" required></textarea>

        <input type="submit" value="Raise Complaint">
    </form>
</div>

<!-- ===== FOOTER ===== -->
<footer>
    © 2026 ABC Company. All Rights Reserved | Privacy Policy | Terms & Conditions
</footer>

</body>
</html>
