<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Weather App</title>
</head>
<body>

<h1> Weather Web App </h1>

<form action="myservlet" method="post">
    <input type="text" name="city" placeholder="Enter city" required>
    <button type="submit">Submit</button>
</form>

<hr>

<!-- Show result only when servlet sends data -->
<% if (request.getAttribute("weatherData") != null) { %>

    <h2> Weather Report for: <b>${city}</b></h2>

    <p>Date: ${date}</p>
    <p>Temperature: ${temperature} °C</p>
    <p>Condition: ${weatherCondition}</p>
    <p>Humidity: ${humidity}%</p>
    <p>Wind Speed: ${windSpeed} m/s</p>

<% } %>

</body>
</html>
