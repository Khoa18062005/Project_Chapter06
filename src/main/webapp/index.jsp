<html>
<head>
    <title>Murach's Java Servlets and JSP</title>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="main.css" type="text/css"/>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
</head>
<body>
<%@ include file="header.html"%>
<form action="emailList" method="post">
    <input type="hidden" name="action" value="add">

    <label>First Name:</label>
    <input type="text" name="firstName" required><br>

    <label>Last Name:</label>
    <input type="text" name="lastName" required><br>

    <label>Email:</label>
    <input type="email" name="email" required><br>

    <label>Date of Birth:</label>
    <input type="date" name="dateOfBirth" required><br>

    <h1>How did you hear about us?</h1>
    <input type="radio"> Search ebgine
    <input type="radio"> Word of mouth
    <input type="radio"> Social Media
    <input type="radio"> Other
    <p id="last-text"><strong>Would you like to receive announcements <br> about new CDs and special offers</strong></p>
    <input type="checkbox" name="first">YES, I'd like that<br>
    <input type="checkbox" name="second">YES, please send me email announcements<br>
    Please contact me by:
    <select name="country">
        <option value="email-or-postal-mail-only" selected>Email or postal mail</option>
        <option value="email-only">Email only</option>
        <option value="postal-mail-only">Postal mail only</option>
    </select>
    <br>
    <label>&nbsp;</label>
    <input type="submit" value="Join Now" id="submit">
</form>
</body>
<%@ include file="footer.html"%>
</html>
