<!DOCTYPE html>
<html>
<head>
    <title>JSP Implicit Objects Demo Form</title>
</head>
<body>
    <h2>User Information Portal</h2>
    <!-- Submitting form data to process.jsp using POST method -->
    <form action="process.jsp" method="POST">
        <label for="username">Enter Your Name:</label>
        <input type="text" id="username" name="username" required>
        <br><br>
        <input type="submit" >
    </form>
</body>
</html>
