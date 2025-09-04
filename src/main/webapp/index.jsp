
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Game of Life</title>
    <link rel="stylesheet" href="styles.css">
    <meta name="viewport" content="width=device-width, initial-scale=1">
</head>
<body>
    <div class="container">
        <h1>Conway's Game of Life</h1>
        <form action="simulate" method="get" class="controls">
            <label>Rows <input type="number" name="rows" min="5" max="200" value="20"></label>
            <label>Cols <input type="number" name="cols" min="5" max="200" value="30"></label>
            <label>Steps <input type="number" name="steps" min="0" max="500" value="0"></label>
            <label>Seed (optional) <input type="number" name="seed" min="0"></label>
            <button type="submit">Generate</button>
        </form>
        <p class="hint">Set steps &gt; 0 to iterate before rendering. You can bookmark the URL with your params.</p>
    </div>
</body>
</html>
