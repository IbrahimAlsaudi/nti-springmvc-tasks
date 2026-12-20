
<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Anime Hub | Home</title>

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

        .hero {
            padding: 110px 8%;
            text-align: center;
            background: radial-gradient(circle at top, #38245e, #10111b 70%);
        }

        .hero h1 {
            font-size: clamp(38px, 6vw, 60px);
            margin-bottom: 20px;
        }

        .hero h1 span {
            color: #a78bfa;
        }

        .nav-links {
            display: flex;
            align-items: center;
            gap: 25px;
        }

        nav a {
            color: #cbd5e1;
            text-decoration: none;
            transition: .3s;
            margin-left: 0;
        }

        nav a:hover {
            color: #a78bfa;
        }

        nav .add-anime-btn {
            background: #8b5cf6;
            color: white;
            padding: 11px 20px;
            border-radius: 8px;
            font-weight: 600;
            transition: .3s;
        }

        nav .add-anime-btn:hover {
            background: #7c3aed;
            color: white;
            transform: translateY(-2px);
        }

        @media (max-width: 600px) {
            .nav-links {
                flex-wrap: wrap;
                justify-content: center;
                gap: 15px;
            }
        }

        .hero p {
            color: #c4c4d4;
            font-size: 17px;
            line-height: 1.8;
            max-width: 650px;
            margin: auto;
        }

        .btn {
            display: inline-block;
            margin-top: 30px;
            padding: 13px 30px;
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

        .featured {
            padding: 80px 8%;
            text-align: center;
        }

        .section-title {
            font-size: 30px;
            margin-bottom: 15px;
        }

        .section-description {
            color: #9293a8;
            font-size: 16px;
            line-height: 1.8;
            max-width: 600px;
            margin: auto;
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

            .hero {
                padding: 65px 6%;
            }
        }
    </style>
</head>

<body>
&#x20;\<nav>     \<div class="logo">AnimeHub ✦\</div>

```
<div class="nav-links">
    <a href="${pageContext.request.contextPath}/home">Home</a>
    <a href="${pageContext.request.contextPath}/anime-list">Anime List</a>
    <a href="${pageContext.request.contextPath}/about-us">About Us</a>

    <a class="add-anime-btn"
       href="${pageContext.request.contextPath}/add-anime">
        + Add Anime
    </a>
</div>
```

\</nav>


<section class="hero">
    <h1>Welcome to <span>AnimeHub!</span></h1>

    <p>
        Your ultimate destination for discovering amazing anime.
        Explore legendary adventures, unforgettable characters,
        and stories that will keep you watching.
    </p>

    <a class="btn"
       href="${pageContext.request.contextPath}/anime-list">
        Explore Anime →
    </a>
</section>

<section class="featured">

    <h2 class="section-title">Discover Your Next Anime</h2>

    <p class="section-description">
        Browse our anime collection and discover your next favorite series.
        From action-packed adventures to unforgettable fantasy stories,
        there's always something new to explore.
    </p>

    <a class="btn"
       href="${pageContext.request.contextPath}/anime-list">
        Browse Anime Collection →
    </a>

</section>

<footer>
    &copy; 2026 AnimeHub. Made for anime lovers.
</footer>

</body>
</html>
