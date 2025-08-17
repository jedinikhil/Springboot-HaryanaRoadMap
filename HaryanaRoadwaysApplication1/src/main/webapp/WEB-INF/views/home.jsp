<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Haryana Roadways - Route Finder</title>
    <link rel="stylesheet" href="css/home-style.css">
</head>
<body>
    <div class="form-container">
        <div class="header">
            <h1>🚍 Haryana Route Planner</h1>
        </div>
        <form action="findPath" method="post">
            <div class="form-row">
                <label for="start">From City:</label>
                <select name="start" id="start" required>
                    <option value="">-- Select Start City --</option>
                    <option>Ambala</option>
                    <option>Karnal</option>
                    <option>Panipat</option>
                </select>
            </div>

            <div class="form-row">
                <label for="end">To City:</label>
                <select name="end" id="end" required>
                    <option value="">-- Select Destination --</option>
                    <option>Chandigarh</option>
                    <option>Hisar</option>
                </select>
            </div>

            <div class="form-row">
                <label for="type">Optimization Criteria:</label>
                <select name="type" id="type" required>
                    <option value="distance">Shortest Distance</option>
                    <option value="time">Fastest Time</option>
                    <option value="cost">Lowest Cost</option>
                </select>
            </div>

            <button type="submit" class="btn-submit">Find Best Route</button>
        </form>
    </div>
</body>
</html>
