<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>
<link rel="stylesheet" type="text/css" href="style.css">
</head>
<body>

    <div class="form-container">
        <h2>Register</h2>
        <form action="register" method="post" onsubmit="return validateForm()">

            <div class="input-group">
                <label>Name</label>
                <input type="text" name="name" required>
            </div>
            <div class="input-group">
                <label>Email</label>
                <input type="email" name="email" id="email" required>
            </div>
            <div class="input-group">
                <label>Password</label>
                <input type="password" name="password" required>
            </div>
            <div class="input-group">
                <label>Gender</label>
                <input type="radio" name="gender" value="Male" required> Male
                <input type="radio" name="gender" value="Female" required> Female
            </div>
            <div class="input-group">
                <label>City</label>
                <select name="city" required>
                    <option value="">Select City</option>
                    <option value="Delhi">Delhi</option>
                    <option value="Mumbai">Mumbai</option>
                    <option value="Mahendergarh">Mahendergarh</option>
                    <option value="Rewari">Rewari</option>
                </select>
            </div>
            <input type="submit" value="Register" class="btn">
        </form>
        <p>Already have an account? <a href="login">Login here</a></p>
    </div>

  

</body>
</html>