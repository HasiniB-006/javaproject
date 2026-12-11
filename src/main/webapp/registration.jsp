
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>AUTOZEN | Registration Calculator</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: 'Segoe UI', sans-serif;
        }

        body {
            min-height: 100vh;
            background:
                radial-gradient(circle at 15% 15%, rgba(0, 229, 255, 0.12), transparent 35%),
                radial-gradient(circle at 85% 85%, rgba(155, 89, 255, 0.13), transparent 35%),
                #08090e;
            color: #f5f7ff;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 30px 15px;
        }

        .container {
            width: 100%;
            max-width: 560px;
            background: rgba(18, 21, 32, 0.94);
            border: 1px solid rgba(0, 229, 255, 0.22);
            border-radius: 20px;
            padding: 38px;
            box-shadow: 0 0 40px rgba(0, 229, 255, 0.07);
        }

        .brand {
            color: #00e5ff;
            font-size: 15px;
            font-weight: 800;
            letter-spacing: 4px;
            margin-bottom: 25px;
        }

        h1 {
            font-size: 30px;
            margin-bottom: 10px;
        }

        .description {
            color: #9ba5b8;
            line-height: 1.6;
            margin-bottom: 30px;
            font-size: 14px;
        }

        label {
            display: block;
            margin-bottom: 9px;
            font-size: 14px;
            color: #dce4f2;
            font-weight: 600;
        }

        input, select {
            width: 100%;
            padding: 14px;
            margin-bottom: 23px;
            border-radius: 9px;
            border: 1px solid #30394b;
            background: #0c101a;
            color: white;
            outline: none;
            font-size: 14px;
        }

        input:focus, select:focus {
            border-color: #00e5ff;
            box-shadow: 0 0 10px rgba(0, 229, 255, 0.15);
        }

        select option {
            background: #101522;
            color: white;
        }

        button {
            width: 100%;
            padding: 15px;
            border: none;
            border-radius: 9px;
            background: linear-gradient(100deg, #00d9f5, #8c5bff);
            color: #08090e;
            font-size: 15px;
            font-weight: 800;
            cursor: pointer;
            transition: 0.25s;
        }

        button:hover {
            transform: translateY(-2px);
            box-shadow: 0 0 22px rgba(0, 229, 255, 0.25);
        }

        .back {
            display: block;
            text-align: center;
            margin-top: 24px;
            color: #00e5ff;
            text-decoration: none;
            font-size: 14px;
        }

        .back:hover {
            color: #a98aff;
        }

        .note {
            margin-top: 22px;
            text-align: center;
            color: #737f94;
            font-size: 12px;
        }

        @media (max-width: 500px) {
            .container {
                padding: 27px 22px;
            }

            h1 {
                font-size: 25px;
            }
        }
    </style>
</head>

<body>
    <div class="container">

        <div class="brand">AUTOZEN.</div>

        <h1>Registration Calculator</h1>

        <p class="description">
            Estimate your vehicle registration charges based on your
            selected region. Get a clear breakdown of your estimated
            total vehicle cost.
        </p>

        <form action="calculateRegistration" method="post">

            <label>Vehicle Name</label>
            <input type="text" name="vehicleName"
                   placeholder="e.g. Hyundai Creta" required>

            <label>Vehicle Price (₹)</label>
            <input type="number" name="price"
                   placeholder="Enter vehicle price"
                   min="0.01" step="0.01" required>

            <label>Select Registration Region</label>
            <select name="region" required>
                <option value="">Choose your region</option>
                <option value="Karnataka">Karnataka</option>
                <option value="Tamil Nadu">Tamil Nadu</option>
                <option value="Maharashtra">Maharashtra</option>
                <option value="Delhi">Delhi</option>
            </select>

            <button type="submit">Calculate Final Cost →</button>

        </form>

        <a class="back" href="index.jsp">← Back to Home</a>

        <p class="note">AUTOZEN · Smarter Vehicle Cost Estimation</p>

    </div>
</body>
</html>
