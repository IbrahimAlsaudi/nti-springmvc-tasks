 <%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Anime Not Found | AnimeHub</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', sans-serif;
            background: #10111b;
            color: #f8fafc;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        nav {
            display: flex;
            justify-content: space-between;
            align-items: center;
            padding: 22px 8%;
            background: #191a29;
            border-bottom: 1px solid #303147;
        }

        .logo {
            font-size: 26px;
            font-weight: 800;
            color: #a78bfa;
        }

        nav a {
            color: #cbd5e1;
            text-decoration: none;
            margin-left: 25px;
            transition: .3s;
        }

        nav a:hover {
            color: #a78bfa;
        }

        .container {
            flex: 1;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 40px 20px;
        }

        .error-card {
            background: #1c1d2c;
            border: 1px solid #303147;
            border-radius: 18px;
            padding: 55px 40px;
            text-align: center;
            max-width: 550px;
            width: 100%;
            box-shadow: 0 15px 40px rgba(0, 0, 0, .25);
        }

        .error-icon {
            font-size: 75px;
            margin-bottom: 20px;
        }

        .error-code {
            color: #a78bfa;
            font-size: 65px;
            font-weight: 800;
            margin-bottom: 10px;
        }

        h1 {
            font-size: 27px;
            margin-bottom: 15px;
        }

        .message {
            color: #a1a1b5;
            line-height: 1.7;
            margin-bottom: 30px;
        }

        .btn {
            display: inline-block;
            padding: 13px 28px;
            background: #8b5cf6;
            color: white;
            text-decoration: none;
            border-radius: 8px;
            font-weight: 600;
            transition: .3s;
        }

        .btn:hover {
            background: #7c3aed;
            transform: translateY(-3px);
        }

        footer {
            text-align: center;
            padding: 25px;
            color: #77788e;
            border-top: 1px solid #303147;
        }

        @media (max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 18px;
            }

            nav a {
                margin: 0 8px;
            }

            .error-card {
                padding: 40px 20px;
            }
        }
    </style>
</head>

<body>

<nav>
    <div class="logo">AnimeHub ✦</div>

    <div>
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/anime-list">Anime List</a>
        <a href="${pageContext.request.contextPath}/about-us">About Us</a>
    </div>
</nav>

<main class="container">

    <div class="error-card">

        <div class="error-icon">🔍</div>

        <div class="error-code">404</div>

        <h1>Anime Not Found!</h1>

        <p class="message">
            ${text}
        </p>

        <a class="btn"
           href="${pageContext.request.contextPath}/anime-list">
            Back to Anime List
        </a>

    </div>

</main>

<footer>
    &copy; 2026 AnimeHub. Made for anime lovers.
</footer>

</body>
</html>