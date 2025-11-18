<!doctype html>
<html>

<head>
    <meta charset="utf-8">
    <title>Murach's Java Servlets and JSP</title>
    <link rel="stylesheet" href="main.css" type="text/css" />
</head>
<%--hehe--%>

<body>
<h1>Thanks for joining our email list</h1>
<p>Here is the information that you entered:</p>
<label>Email:</label>
<span>${user.email}</span><br>
<label>First Name:</label>
<span>${user.firstName}</span><br>
<label>Last Name:</label>
<span>${user.lastName}</span><br>
<label>Date of Birth:</label>
<span>${user.dateOfBirth}</span><br>
<label>Heard About Us From:</label>
<span>${user.hearAboutUs}</span><br>
<label>Want Announcements:</label>
<span>${user.wantAnnouncements ? 'Yes' : 'No'}</span><br>
<label>Want Emails:</label>
<span>${user.wantEmails ? 'Yes' : 'No'}</span><br>
<label>Contact Method:</label>
<span>${user.contactMethod}</span><br>
<p>To enter another email address, click on the Back
    button in your browser or the Return button shown
    below.
</p>
<form action="" method="get">
    <input type="hidden" name="action" value="join">
    <input type="submit" value="Return">
</form>
</body>

</html>