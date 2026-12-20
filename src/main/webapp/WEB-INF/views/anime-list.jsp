<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %><%@ page import="java.util.List" %>
<%@ page import="ialsaudi.model.Anime" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Anime Collection | AnimeHub</title>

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

        .header {
            text-align: center;
            padding: 55px 20px 40px;
            background: linear-gradient(135deg, #20244a, #512c75);
        }

        .header h1 {
            font-size: 38px;
            margin-bottom: 12px;
        }

        .header p {
            color: #d0cce8;
            font-size: 16px;
        }

        .container {
            max-width: 1200px;
            margin: 40px auto;
            padding: 0 25px;
        }

        .section-title {
            font-size: 24px;
            margin-bottom: 25px;
        }

        .anime-grid {
            display: grid;
            grid-template-columns: repeat(auto-fill, minmax(260px, 1fr));
            gap: 22px;
        }

        .anime-link {
            text-decoration: none;
            color: inherit;
            display: block;
        }

        .anime-card {
            height: 100%;
            background: #1c2030;
            border: 1px solid #30364d;
            border-radius: 14px;
            padding: 25px;
            transition: transform 0.2s, border-color 0.2s;
        }

        .anime-card:hover {
            transform: translateY(-5px);
            border-color: #9875ff;
        }

        .anime-card h2 {
            color: #b69aff;
            font-size: 21px;
            margin-bottom: 18px;
        }

        .anime-info {
            margin: 12px 0;
            color: #c2c5d3;
            font-size: 14px;
        }

        .anime-info span {
            color: #ffffff;
            font-weight: 600;
        }

        .rating {
            display: inline-block;
            margin-top: 12px;
            padding: 7px 13px;
            background: #42351b;
            color: #ffd36a;
            border-radius: 20px;
            font-weight: bold;
            font-size: 14px;
        }

        .view-details {
            display: block;
            margin-top: 20px;
            color: #a78bfa;
            font-size: 13px;
            font-weight: 600;
        }

        .empty-message {
            text-align: center;
            background: #1c2030;
            border-radius: 14px;
            padding: 45px 20px;
            color: #b8bbca;
        }

        .footer {
            text-align: center;
            padding: 30px;
            color: #777e96;
            font-size: 13px;
        }

        @media (max-width: 600px) {
            nav {
                flex-direction: column;
                gap: 15px;
            }

            nav a {
                margin: 0 8px;
            }

            .header h1 {
                font-size: 29px;
            }

            .container {
                padding: 0 15px;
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

<header class="header">
    <h1>Anime Collection</h1>
    <p>Discover your favorite anime titles</p>
</header>

<main class="container">

    <h2 class="section-title">Explore Anime</h2>

    <%
        List<Anime> animeList =
                (List<Anime>) request.getAttribute("animeList");

        if (animeList != null && !animeList.isEmpty()) {
    %>

        <div class="anime-grid">

            <%
                for (Anime anime : animeList) {
            %>

                <a class="anime-link"
                   href="${pageContext.request.contextPath}/anime/<%= anime.getId() %>">

                    <div class="anime-card">

                        <h2><%= anime.getTitle() %></h2>

                        <div class="anime-info">
                            Genre: <span><%= anime.getGenre() %></span>
                        </div>

                        <div class="anime-info">
                            Release Year:
                            <span><%= anime.getReleaseYear() %></span>
                        </div>

                        <div class="anime-info">
                            Episodes:
                            <span><%= anime.getEpisodes() %></span>
                        </div>

                        <div class="rating">
                            ★ <%= anime.getRating() %> / 10
                        </div>

                        <span class="view-details">
                            View Details →
                        </span>

                    </div>

                </a>

            <%
                }
            %>

        </div>

    <%
        } else {
    %>

        <div class="empty-message">
            <h2>No anime found!</h2>
            <p>There are currently no anime titles to display.</p>
        </div>

    <%
        }
    %>

</main>

<footer class="footer">
    Anime Collection | Powered by Spring MVC
</footer>

</body>
</html>