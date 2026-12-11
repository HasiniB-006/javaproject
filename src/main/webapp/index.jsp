
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Vehicle Showroom | Dashboard</title>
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
                radial-gradient(ellipse at 10% 10%, rgba(0,255,255,0.09), transparent 35%),
                radial-gradient(ellipse at 90% 80%, rgba(150,50,255,0.10), transparent 35%),
                #08090e;
            color: white;
            min-height: 100vh;
        }

        nav {
            padding: 24px 8%;
            display: flex;
            justify-content: space-between;
            align-items: center;
            border-bottom: 1px solid #202431;
            background: rgba(10,12,20,0.8);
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
            margin-left: 28px;
            font-size: 14px;
        }

        nav a:hover {
            color: #00f5ff;
        }

        .hero {
            text-align: center;
            padding: 95px 20px 75px;
        }

        .tag {
            color: #00f5ff;
            letter-spacing: 4px;
            font-size: 12px;
            margin-bottom: 22px;
        }

        .hero h1 {
            font-size: clamp(36px, 5vw, 58px);
            margin-bottom: 20px;
        }

        .hero h1 span {
            color: #00f5ff;
            text-shadow: 0 0 20px rgba(0,245,255,0.3);
        }

        .hero p {
            color: #9ca6b8;
            max-width: 620px;
            margin: auto;
            line-height: 1.9;
            font-size: 15px;
        }

        .section {
            padding: 25px 8% 80px;
        }

        .section h2 {
            font-size: 27px;
            margin-bottom: 12px;
        }

        .section > p {
            color: #8993a7;
            margin-bottom: 35px;
            line-height: 1.7;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(230px, 1fr));
            gap: 22px;
        }

        .card {
            background: rgba(20,24,36,0.8);
            border: 1px solid #292f40;
            border-radius: 13px;
            padding: 30px;
            transition: 0.3s ease;
        }

        .card:hover {
            transform: translateY(-5px);
            border-color: #00e5ff;
            box-shadow: 0 0 22px rgba(0,229,255,0.12);
        }

        .number {
            color: #a855f7;
            font-size: 13px;
            letter-spacing: 2px;
            margin-bottom: 20px;
        }

        .card h3 {
            color: #00e5ff;
            font-size: 19px;
            margin-bottom: 14px;
        }

        .card p {
            color: #a3adbf;
            font-size: 14px;
            line-height: 1.8;
            min-height: 75px;
            margin-bottom: 22px;
        }

        .card a {
            display: inline-block;
            text-decoration: none;
            color: #00f5ff;
            border: 1px solid #00f5ff;
            border-radius: 5px;
            padding: 10px 16px;
            font-size: 12px;
            letter-spacing: 1px;
        }

        .card a:hover {
            background: #00f5ff;
            color: #08090e;
        }

        .coming {
            color: #a855f7;
            font-size: 12px;
            letter-spacing: 1px;
        }

        footer {
            border-top: 1px solid #202431;
            text-align: center;
            padding: 25px;
            color: #727d91;
            font-size: 13px;
        }

        @media(max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 18px;
            }

            nav a {
                margin: 0 8px;
            }
        }
    </style>
</head>

<body>

<nav>
    <div class="logo">AUTOZEN.</div>

    <div>
        <a href="index.jsp">Home</a>
        <a href="#modules">Modules</a>
        <a href="registration.jsp">Registration</a>
    </div>
</nav>

<section class="hero">

    <div class="tag">WELCOME TO YOUR SHOWROOM</div>

    <h1>
        Manage Smarter.<br>
        <span>Drive Forward.</span>
    </h1>

    <p>
        Welcome to your Vehicle Showroom Management System.
        Access essential showroom operations through one simple,
        organized platform designed to make vehicle management
        easier, faster and more efficient.
    </p>

</section>

<section class="section" id="modules">

    <h2>Explore Modules</h2>

    <p>
        Choose a service to get started.
        All your showroom operations, together in one place.
    </p>

    <div class="cards">

        <div class="card">
            <div class="number">01 / MODULE</div>
            <h3>Vehicle Details</h3>
            <p>
                Explore and manage vehicle information
                available in the showroom.
            </p>
            <span class="coming">COMING SOON</span>
        </div>

        <div class="card">
            <div class="number">02 / MODULE</div>
            <h3>Registration Calculator</h3>
            <p>
                Calculate regional registration charges
                and estimate the final vehicle cost.
            </p>
            <a href="registration.jsp">OPEN MODULE →</a>
        </div>

        <div class="card">
            <div class="number">03 / MODULE</div>
            <h3>Customer Management</h3>
            <p>
                Organize customer information and
                manage showroom customer records.
            </p>
            <span class="coming">COMING SOON</span>
        </div>

        <div class="card">
            <div class="number">04 / MODULE</div>
            <h3>Reports & Analytics</h3>
            <p>
                Access showroom reports and understand
                important business information.
            </p>
            <span class="coming">COMING SOON</span>
        </div>

    </div>

</section>

<footer>
    © 2026 VELOCITY | Vehicle Showroom Management System
</footer>

</body>
</html>
