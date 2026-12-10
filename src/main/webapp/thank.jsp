<!doctype html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" type="text/css" href="styles/main.css">
</head>

<body>
    <h1>Thank you for joining our email list</h1>

    <p>Here is the information you provided:</p>

    <label>Email:</label>
    <span>${user.email}</span><br>
    <label>First Name:</label>
    <span>${user.firstname}</span><br>
    <label>Last Name:</label>
    <span>${user.lastname}</span><br>

    <p>To enter another email address, click on the Back button
        in your browser or the Refresh button shown below.</p>

    <form action="${pageContext.request.contextPath}/index.jsp" method="get">
        <input type="submit" value="Return">
    </form>

</body>
</html>