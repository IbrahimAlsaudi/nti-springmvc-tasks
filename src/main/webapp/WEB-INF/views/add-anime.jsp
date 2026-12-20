<%@ page contentType="text/html;charset=UTF-8"
         language="java"
         isELIgnored="false" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html lang="en">
<head>
&#x20;   \<meta charset="UTF-8">
&#x20;   \<meta name="viewport" content="width=device-width, initial-scale=1.0">
&#x20;   \<title>Anime Hub | Add Anime\</title>
<style>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }

    body {
        font-family: 'Segoe UI', Tahoma, sans-serif;
        min-height: 100vh;
        background:
            radial-gradient(circle at top left, #31205c, transparent 40%),
            #10101a;
        color: #f4f1ff;
        display: flex;
        flex-direction: column;
    }

    nav {
        padding: 22px 8%;
        display: flex;
        justify-content: space-between;
        align-items: center;
        border-bottom: 1px solid #29263a;
    }

    .logo {
        font-size: 25px;
        font-weight: 800;
        color: #b794ff;
        letter-spacing: 1px;
    }

    nav a {
        color: #c9c3dc;
        text-decoration: none;
        margin-left: 25px;
        transition: 0.3s;
    }

    nav a:hover {
        color: #bd91ff;
    }

    main {
        width: 100%;
        max-width: 750px;
        margin: 55px auto;
        padding: 0 20px;
    }

    .form-card {
        background: rgba(29, 26, 44, 0.95);
        border: 1px solid #39314f;
        border-radius: 20px;
        padding: 40px;
        box-shadow: 0 20px 60px rgba(0, 0, 0, 0.35);
    }

    .heading {
        margin-bottom: 30px;
    }

    .heading .tag {
        color: #bd91ff;
        text-transform: uppercase;
        letter-spacing: 3px;
        font-size: 12px;
        font-weight: bold;
    }

    h1 {
        font-size: 34px;
        margin: 10px 0;
    }

    .subtitle {
        color: #aaa3bd;
        line-height: 1.6;
    }

    .form-group {
        margin-bottom: 22px;
    }

    label {
        display: block;
        margin-bottom: 9px;
        color: #ddd7ed;
        font-size: 14px;
        font-weight: 600;
    }

    input, textarea, select {
        width: 100%;
        padding: 14px 15px;
        border: 1px solid #48405d;
        border-radius: 10px;
        background: #171522;
        color: #fff;
        font-size: 15px;
        outline: none;
        transition: 0.3s;
    }

    input:focus, textarea:focus, select:focus {
        border-color: #ad7aff;
        box-shadow: 0 0 0 3px rgba(173, 122, 255, 0.13);
    }

    textarea {
        min-height: 120px;
        resize: vertical;
    }

    select {
        cursor: pointer;
    }

    .form-row {
        display: grid;
        grid-template-columns: 1fr 1fr;
        gap: 18px;
    }

    .actions {
        display: flex;
        gap: 15px;
        margin-top: 30px;
    }

    button, .cancel {
        flex: 1;
        padding: 15px;
        border-radius: 10px;
        font-size: 15px;
        font-weight: 700;
        cursor: pointer;
        text-align: center;
        text-decoration: none;
        transition: 0.3s;
    }

    button {
        border: none;
        color: white;
        background: linear-gradient(135deg, #9864ed, #6941c6);
    }

    button:hover {
        transform: translateY(-2px);
        box-shadow: 0 8px 25px rgba(152, 100, 237, 0.3);
    }

    .cancel {
        border: 1px solid #514963;
        color: #c9c3dc;
        background: transparent;
    }

    .cancel:hover {
        background: #292438;
    }

    footer {
        margin-top: auto;
        text-align: center;
        padding: 25px;
        color: #77718a;
        font-size: 13px;
    }

    @media (max-width: 600px) {
        .form-card {
            padding: 25px 20px;
        }

        .form-row {
            grid-template-columns: 1fr;
            gap: 0;
        }

        h1 {
            font-size: 27px;
        }

        nav {
            padding: 20px;
        }

        nav a {
            margin-left: 10px;
            font-size: 13px;
        }
    }
</style>


</head>

<body>

<nav>     <div class="logo">✦ ANIME HUB</div>     <div>         <a href="${pageContext.request.contextPath}/home">Home\</a>         <a href="${pageContext.request.contextPath}/anime-list">Anime List\</a>     </div> </nav>

<main>     <div class="form-card">

    <div class="heading">
        <span class="tag">Expand your collection</span>
        <h1>Add New Anime ✨</h1>
        <p class="subtitle">
            Got a new favorite? Add it to Anime Hub and share it with the community.
        </p>
    </div>

    <form action="${pageContext.request.contextPath}/anime/add" method="post">

        <div class="form-group">
            <label for="title">Anime Title</label>
            <input type="text" id="title" name="title"
                   placeholder="e.g. Attack on Titan" required>
        </div>

        <div class="form-group">
            <label for="description">Description</label>
            <textarea id="description" name="description"
                      placeholder="Tell us what this anime is about..." required></textarea>
        </div>

        <div class="form-row">
            <div class="form-group">
                <label for="episodes">Number of Episodes</label>
                <input type="number" id="episodes" name="episodes"
                       min="1" placeholder="e.g. 24" required>
            </div>

            <div class="form-group">
                <label for="rating">Rating</label>
                <input type="number" id="rating" name="rating"
                       min="0" max="10" step="0.1"
                       placeholder="e.g. 9.2">
            </div>

            <div class="form-group">
                <label for="releaseYear">Release Year</label>
                <input type="number" id="releaseYear" name="releaseYear"
                       min="1900" max="2100" placeholder="e.g. 2024" required>
            </div>
        </div>

        <div class="form-group">
            <label for="genre">Genre</label>
            <select id="genre" name="genre" required>
                <option value="" disabled selected>Select a genre</option>
                <option value="Action">Action</option>
                <option value="Adventure">Adventure</option>
                <option value="Comedy">Comedy</option>
                <option value="Drama">Drama</option>
                <option value="Fantasy">Fantasy</option>
                <option value="Romance">Romance</option>
                <option value="Sci-Fi">Sci-Fi</option>
                <option value="Thriller">Thriller</option>
            </select>
        </div>

        <div class="actions">
            <a class="cancel"
               href="${pageContext.request.contextPath}/anime-list">
                Cancel
            </a>

            <button type="submit">＋ Add Anime</button>
        </div>

    </form>
</div>

</main>

<footer>     © 2026 Anime Hub — Made for anime lovers. \</footer>

</body> \</html>
