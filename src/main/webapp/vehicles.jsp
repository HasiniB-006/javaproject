
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="model.Vehicle" %>

<%
    List<Vehicle> vehicles =
        (List<Vehicle>) request.getAttribute("vehicles");

    String message =
        (String) session.getAttribute("message");

    session.removeAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>AUTOZEN | Vehicle Inventory</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background:
                radial-gradient(ellipse at 10% 10%, rgba(0,255,255,0.08), transparent 35%),
                radial-gradient(ellipse at 90% 80%, rgba(150,50,255,0.10), transparent 35%),
                #08090e;
            color: white;
            min-height: 100vh;
        }

        nav {
            padding: 22px 8%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #202431;
            background: rgba(10,12,20,0.9);
        }

        .logo {
            font-size: 23px;
            font-weight: bold;
            letter-spacing: 3px;
            color: #00f5ff;
        }

        nav a {
            color: #aeb6c7;
            text-decoration: none;
            margin-left: 25px;
            font-size: 14px;
        }

        nav a:hover {
            color: #00f5ff;
        }

        .container {
            width: 84%;
            margin: 55px auto;
        }

        .heading {
            margin-bottom: 30px;
        }

        .tag {
            color: #00f5ff;
            letter-spacing: 3px;
            font-size: 12px;
            margin-bottom: 12px;
        }

        h1 {
            font-size: 36px;
            margin-bottom: 10px;
        }

        .subtitle {
            color: #9ca6b8;
            line-height: 1.7;
        }

        .message {
            background: rgba(0,245,255,0.08);
            border: 1px solid #00aebb;
            color: #00f5ff;
            padding: 14px;
            border-radius: 7px;
            margin-bottom: 25px;
        }

        .panel {
            background: rgba(20,24,36,0.85);
            border: 1px solid #292f40;
            border-radius: 12px;
            padding: 28px;
            margin-bottom: 30px;
        }

        h2 {
            color: #00e5ff;
            font-size: 21px;
            margin-bottom: 22px;
        }

        .form-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 17px;
        }

        label {
            display: block;
            color: #aeb6c7;
            font-size: 13px;
            margin-bottom: 8px;
        }

        input, select {
            width: 100%;
            padding: 12px;
            background: #101522;
            border: 1px solid #343c50;
            border-radius: 6px;
            color: white;
            outline: none;
        }

        input:focus, select:focus {
            border-color: #00f5ff;
        }

        button {
            border: none;
            border-radius: 5px;
            padding: 12px 20px;
            cursor: pointer;
            font-weight: bold;
            transition: 0.2s;
        }

        .add-btn {
            margin-top: 20px;
            background: #00e5ff;
            color: #08090e;
        }

        .add-btn:hover {
            background: #a855f7;
            color: white;
        }

        .table-wrap {
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 750px;
        }

        th {
            text-align: left;
            color: #00f5ff;
            font-size: 12px;
            letter-spacing: 1px;
            padding: 15px 12px;
            border-bottom: 1px solid #343c50;
        }

        td {
            padding: 16px 12px;
            color: #c3ccdc;
            font-size: 14px;
            border-bottom: 1px solid #252b39;
        }

        tr:hover td {
            background: rgba(0,245,255,0.035);
        }

        .edit-form {
            display: flex;
            gap: 7px;
            align-items: center;
        }

        .edit-form input {
            width: 90px;
            padding: 8px;
        }

        .update-btn {
            background: #a855f7;
            color: white;
            padding: 9px 12px;
        }

        .delete-btn {
            background: #e5484d;
            color: white;
            padding: 9px 12px;
        }

        .empty {
            text-align: center;
            color: #8993a7;
            padding: 30px;
        }

        footer {
            text-align: center;
            padding: 25px;
            border-top: 1px solid #202431;
            color: #727d91;
            font-size: 13px;
        }

        @media(max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 15px;
            }

            .container {
                width: 92%;
            }

            h1 {
                font-size: 28px;
            }
        }
    </style>
</head>

<body>

<nav>
    <div class="logo">AUTOZEN.</div>
    <div>
        <a href="index.jsp">Home</a>
        <a href="registration.jsp">Registration</a>
    </div>
</nav>

<div class="container">

    <div class="heading">
        <div class="tag">SHOWROOM OPERATIONS</div>
        <h1>Vehicle Inventory</h1>
        <p class="subtitle">
            Manage showroom vehicles, pricing and stock information
            from one central dashboard.
        </p>
    </div>

    <% if (message != null) { %>
        <div class="message"><%= message %></div>
    <% } %>

<div class="panel">

    <h2>Search & Filter Vehicles</h2>

    <form action="vehicles" method="get">

        <div class="form-grid">

            <div>
                <label>Search Brand / Model</label>
                <input type="text" name="keyword"
                       placeholder="e.g. Toyota, Honda">
            </div>

            <div>
                <label>Vehicle Type</label>
                <select name="vehicleType">
                    <option value="All">All Types</option>
                    <option value="Car">Car</option>
                    <option value="Bike">Bike</option>
                    <option value="Truck">Truck</option>
                </select>
            </div>

            <div>
                <label>Maximum Price (₹)</label>
                <input type="number" name="maxPrice"
                       min="0" step="0.01"
                       placeholder="Price ceiling">
            </div>

            <div>
                <label>Minimum Engine CC</label>
                <input type="number" name="minEngineCC"
                       min="0" placeholder="e.g. 100">
            </div>

            <div>
                <label>Maximum Engine CC</label>
                <input type="number" name="maxEngineCC"
                       min="0" placeholder="e.g. 2000">
            </div>

        </div>

        <button class="add-btn" type="submit">
            SEARCH VEHICLES →
        </button>

        <a href="vehicles"
           style="color:#00f5ff; margin-left:15px;
                  text-decoration:none;">
            Clear Filters
        </a>

    </form>

</div>

    <div class="panel">
        <h2>+ Add New Vehicle</h2>

        <form action="vehicles" method="post">

            <input type="hidden" name="action" value="add">

            <div class="form-grid">

                <div>
                    <label>Vehicle Type</label>
                    <select name="vehicleType" required>
                        <option value="">Select Type</option>
                        <option value="Car">Car</option>
                        <option value="Bike">Bike</option>
                        <option value="Truck">Truck</option>
                    </select>
                </div>

                <div>
                    <label>Brand</label>
                    <input type="text" name="brand" required>
                </div>

                <div>
                    <label>Model</label>
                    <input type="text" name="model" required>
                </div>

                <div>
                    <label>Price (₹)</label>
                    <input type="number" name="price"
                           min="0.01" step="0.01" required>
                </div>

                <div>
                    <label>Engine CC</label>
                    <input type="number" name="engineCC"
                           min="0" required>
                </div>

                <div>
                    <label>Stock Quantity</label>
                    <input type="number" name="stockQuantity"
                           min="0" required>
                </div>

            </div>

            <button class="add-btn" type="submit">
                ADD VEHICLE →
            </button>

        </form>
    </div>

    <div class="panel">

        <h2>Available Vehicles</h2>

        <div class="table-wrap">

            <table>

                <thead>
                    <tr>
                        <th>ID</th>
                        <th>BRAND</th>
                        <th>MODEL</th>
                        <th>PRICE</th>
                        <th>ENGINE CC</th>
                        <th>STOCK</th>
                        <th>UPDATE</th>
                        <th>DELETE</th>
                    </tr>
                </thead>

                <tbody>

                <% if (vehicles != null && !vehicles.isEmpty()) {
                    for (Vehicle v : vehicles) { %>

                    <tr>

                        <td><%= v.getVehicleId() %></td>
                        <td><%= v.getBrand() %></td>
                        <td><%= v.getModel() %></td>
                        <td>₹ <%= String.format("%.2f", v.getPrice()) %></td>
                        <td><%= v.getEngineCC() %></td>
                        <td><%= v.getStockQuantity() %></td>

                        <td>
                            <form action="vehicles" method="post"
                                  class="edit-form">

                                <input type="hidden" name="action"
                                       value="update">

                                <input type="hidden" name="vehicleId"
                                       value="<%= v.getVehicleId() %>">

                                <input type="number" name="price"
                                       min="0.01" step="0.01"
                                       value="<%= v.getPrice() %>"
                                       required>

                                <input type="number" name="stockQuantity"
                                       min="0"
                                       value="<%= v.getStockQuantity() %>"
                                       required>

                                <button class="update-btn" type="submit">
                                    Save
                                </button>

                            </form>
                        </td>

                        <td>
                            <form action="vehicles" method="post"
                                  onsubmit="return confirm('Delete this vehicle?');">

                                <input type="hidden" name="action"
                                       value="delete">

                                <input type="hidden" name="vehicleId"
                                       value="<%= v.getVehicleId() %>">

                                <button class="delete-btn" type="submit">
                                    Delete
                                </button>

                            </form>
                        </td>

                    </tr>

                <%  }
                   } else { %>

                    <tr>
                        <td colspan="8" class="empty">
                            No vehicles found in the inventory.
                        </td>
                    </tr>

                <% } %>

                </tbody>

            </table>

        </div>
    </div>

</div>

<footer>
    © 2026 AUTOZEN | Vehicle Showroom Management System
</footer>

</body>
</html>
