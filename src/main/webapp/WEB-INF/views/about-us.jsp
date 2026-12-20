<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %><!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About Us | AnimeHub</title>

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #12111f;
            color: #f5f3ff;
            line-height: 1.7;
        }

        nav {
            padding: 20px 8%;
            background: #1d1b30;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        nav a {
            color: #c4b5fd;
            text-decoration: none;
            margin-left: 22px;
            transition: .3s;
        }

        nav a:hover {
            color: white;
        }

        .logo {
            font-size: 24px;
            font-weight: bold;
            color: #a78bfa;
        }

        main {
            max-width: 850px;
            margin: 80px auto;
            padding: 0 25px;
        }

        .content {
            background: #1d1b30;
            padding: 45px;
            border-radius: 16px;
            border: 1px solid #34304f;
        }

        h1 {
            color: #a78bfa;
            font-size: 38px;
        }

        h2 {
            color: #c4b5fd;
            margin-top: 30px;
        }

        p {
            color: #d1cde0;
        }

        footer {
            text-align: center;
            padding: 25px;
            color: #8d89a3;
        }

        @media (max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 15px;
            }

            nav a {
                margin: 0 8px;
            }

            .content {
                padding: 25px;
            }

            main {
                margin: 40px auto;
            }
        }
    </style>
</head>

<body>

<nav>
    <div class="logo">AnimeHub</div>

    <div>
        <a href="${pageContext.request.contextPath}/home">Home</a>
        <a href="${pageContext.request.contextPath}/anime-list">Anime List</a>
        <a href="${pageContext.request.contextPath}/about-us">About Us</a>
    </div>
</nav>

<main>
    <div class="content">

        <h1>About AnimeHub</h1>

        <p>
            Welcome to AnimeHub, your place to explore the amazing
            world of Japanese animation.
        </p>

        <h2>Our Website</h2>

        <p>
            AnimeHub is a simple platform designed for anime fans.
            It allows visitors to discover popular anime series,
            explore different genres, and learn more about their
            favorite shows.
        </p>

        <h2>Our Goal</h2>

        <p>
            Our goal is to make discovering anime easy and enjoyable
            by bringing interesting titles together in one place.
            Whether you are a long-time anime fan or just getting
            started, AnimeHub welcomes you!
        </p>

    </div>
</main>

<footer>
    &copy; 2026 AnimeHub. All rights reserved.
</footer>

</body>
</html>