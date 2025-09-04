$(document).ready(function () {
    $('#login-form').on('submit', function (e) {
        e.preventDefault();

        const username = $('#username').val();
        const password = $('#password').val();

        console.log("before went to java");
        console.log(username+password);
        fetch('http://localhost:8080/national-banking-system/login', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ username, password })
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    alert('Login successful!');
                    window.location.replace(data.redirect);
                    console.log(data.redirect);
                } else {
                    $('#error-message').text(data.message || 'Login failed.');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                $('#error-message').text('An error occurred. Please try again.');
            });
        console.log("after went to java");
    });
});