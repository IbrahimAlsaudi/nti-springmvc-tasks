<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ page import="ialsaudi.model.Anime" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Anime Details | AnimeHub</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background: #10121c;
            color: #f1f1f1;
            min-height: 100vh;
            display: flex;
            flex-direction: column;
        }

        nav {
            padding: 20px 8%;
            background: #191a29;
            border-bottom: 1px solid #303147;
            display: flex;
            justify-content: space-between;
            align-items: center;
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

        header {
            text-align: center;
            padding: 45px 20px;
            background: linear-gradient(135deg, #20244a, #512c75);
        }

        header h1 {
            font-size: 34px;
            margin-bottom: 10px;
        }

        header p {
            color: #d0cce8;
        }

        .container {
            width: 90%;
            max-width: 650px;
            margin: 55px auto;
        }

        .anime-card {
            background: #1c2030;
            border: 1px solid #30364d;
            border-radius: 16px;
            padding: 35px;
        }

        .anime-card h2 {
            color: #b69aff;
            font-size: 28px;
            margin-bottom: 25px;
        }

        .detail {
            display: flex;
            justify-content: space-between;
            gap: 15px;
            padding: 16px 0;
            border-bottom: 1px solid #30364d;
            color: #bfc3d3;
        }

        .detail span:last-child {
            color: white;
            font-weight: 600;
            text-align: right;
        }

        .rating {
            display: inline-block;
            margin-top: 25px;
            padding: 10px 18px;
            background: #42351b;
            color: #ffd36a;
            border-radius: 20px;
            font-weight: bold;
        }

        .back-link {
            display: inline-block;
            margin-top: 25px;
            color: #b69aff;
            text-decoration: none;
        }

        .back-link:hover {
            color: white;
        }

        footer {
            margin-top: auto;
            text-align: center;
            padding: 25px;
            color: #777e96;
        }

        @media (max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 15px;
            }

            nav a {
                margin: 0 8px;
            }

            .anime-card {
                padding: 25px;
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

<header>
    <h1>Anime Details</h1>
    <p>Explore your selected anime</p>
</header>

<main class="container">

    <%
        Anime anime = (Anime) request.getAttribute("anime");

        if (anime != null) {
    %>

        <div class="anime-card">

            <h2><%= anime.getTitle() %></h2>

            <div class="detail">
                <span>Genre</span>
                <span><%= anime.getGenre() %></span>
            </div>

            <div class="detail">
                <span>Release Year</span>
                <span><%= anime.getReleaseYear() %></span>
            </div>

            <div class="detail">
                <span>Episodes</span>
                <span><%= anime.getEpisodes() %></span>
            </div>

            <div class="rating">
                ★ <%= anime.getRating() %> / 10
            </div>

            <br>

            <a class="back-link"
               href="${pageContext.request.contextPath}/anime-list">
                ← Back to Anime List
            </a>

        </div>

    <%
        } else {
    %>

        <div class="anime-card">
            <h2>Anime not found</h2>
            <p>No anime details are available.</p>

            <a class="back-link"
               href="${pageContext.request.contextPath}/anime-list">
                ← Back to Anime List
            </a>
        </div>

    <%
        }
    %>

</main>

<footer>
    Anime Collection | Powered by Spring MVC
</footer>

</body>
</html>