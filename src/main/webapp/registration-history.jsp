
<%@ page import="java.sql.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>AUTOZEN | Registration History</title>

    <style>
        * {
            box-sizing: border-box;
            font-family: 'Segoe UI', sans-serif;
        }

        body {
            margin: 0;
            min-height: 100vh;
            padding: 45px 20px;
            background:
                radial-gradient(circle at 15% 15%, rgba(0,229,255,.12), transparent 35%),
                radial-gradient(circle at 85% 85%, rgba(155,89,255,.13), transparent 35%),
                #08090e;
            color: #f5f7ff;
        }

        .container {
            max-width: 1100px;
            margin: auto;
        }

        .brand {
            color: #00e5ff;
            font-size: 15px;
            font-weight: 800;
            letter-spacing: 4px;
            margin-bottom: 25px;
        }

        h1 {
            font-size: 32px;
            margin-bottom: 10px;
        }

        .description {
            color: #9ba5b8;
            margin-bottom: 30px;
        }

        .table-card {
            background: #121520;
            border: 1px solid rgba(0,229,255,.25);
            border-radius: 16px;
            padding: 22px;
            overflow-x: auto;
            box-shadow: 0 0 35px rgba(0,229,255,.06);
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 750px;
        }

        th {
            color: #00e5ff;
            text-align: left;
            padding: 16px 12px;
            border-bottom: 1px solid #354052;
            font-size: 13px;
        }

        td {
            padding: 16px 12px;
            border-bottom: 1px solid #293142;
            color: #dce4f2;
            font-size: 14px;
        }

        tr:hover td {
            background: rgba(0,229,255,.04);
        }

        .total {
            color: #00e5ff;
            font-weight: 700;
        }

        .empty {
            text-align: center;
            padding: 35px;
            color: #9ba5b8;
        }

        .back {
            display: inline-block;
            margin-top: 25px;
            padding: 13px 22px;
            border-radius: 9px;
            background: linear-gradient(100deg,#00d9f5,#8c5bff);
            color: #08090e;
            text-decoration: none;
            font-weight: 800;
        }

        .error {
            color: #ff8585;
            text-align: center;
            padding: 20px;
        }
    </style>
</head>

<body>
<div class="container">

    <div class="brand">AUTOZEN.</div>

    <h1>Registration History</h1>

    <p class="description">
        View your previously calculated vehicle registration costs.
    </p>

    <div class="table-card">

        <table>
            <tr>
                <th>ID</th>
                <th>Vehicle Name</th>
                <th>Vehicle Price</th>
                <th>Region</th>
                <th>Rate</th>
                <th>Registration Charge</th>
                <th>Final Cost</th>
            </tr>

            <%
               String dbPath = System.getenv("AUTOZEN_SQLITE_PATH");

if (dbPath == null || dbPath.isBlank()) {
    dbPath = "registration.db";
}

String url = "jdbc:sqlite:" + dbPath;
                boolean found = false;

                try {
                    Class.forName("org.sqlite.JDBC");

                    try (Connection con = DriverManager.getConnection(url);
                         Statement stmt = con.createStatement();
                         ResultSet rs = stmt.executeQuery(
                             "SELECT * FROM registration_history ORDER BY id DESC")) {

                        while (rs.next()) {
                            found = true;
            %>

            <tr>
                <td><%= rs.getInt("id") %></td>
                <td><%= rs.getString("vehicle_name") %></td>
                <td>₹ <%= String.format("%.2f", rs.getDouble("price")) %></td>
                <td><%= rs.getString("region") %></td>
                <td><%= rs.getDouble("rate") %>%</td>
                <td>₹ <%= String.format("%.2f", rs.getDouble("charge")) %></td>
                <td class="total">
                    ₹ <%= String.format("%.2f", rs.getDouble("final_cost")) %>
                </td>
            </tr>

            <%
                        }
                    }

                    if (!found) {
            %>
                <tr>
                    <td colspan="7" class="empty">
                        No registration records found yet.
                    </td>
                </tr>
            <%
                    }

                } catch (Exception e) {
            %>
                <tr>
                    <td colspan="7" class="error">
                        Unable to load registration history.
                        Please check the database connection.
                    </td>
                </tr>
            <%
                    e.printStackTrace();
                }
            %>

        </table>
    </div>

    <a href="registration.jsp" class="back">
        ← Back to Registration
    </a>

    <a href="index.jsp" class="back">
        Back to Home
    </a>

</div>
</body>
</html>
