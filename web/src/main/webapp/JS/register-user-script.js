$(document).ready(function () {
    $('#registerForm').on('submit', function (e) {
        e.preventDefault();

        const name = $('#name').val();
        const username = $('#username').val();
        const email = $('#email').val();
        const contact = $('#contact').val();
        const password = $('#password').val();

        console.log("Before sending to backend:");
        console.log(name, username, email, contact, password);

        fetch('http://localhost:8080/national-banking-system/admin/registerUser', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ name, username, email, contact, password })
        })
            .then(response => response.json())
            .then(data => {
                if (data.success) {
                    alert('✅ User registered successfully!');
                    $('#statusMessage').text(data.message).removeClass('error').addClass('success');
                    $('#registerForm')[0].reset();
                } else {
                    $('#statusMessage').text(data.message || 'Registration failed.').removeClass('success').addClass('error');
                }
            })
            .catch(error => {
                console.error('Error:', error);
                $('#statusMessage').text('An error occurred. Please try again.').removeClass('success').addClass('error');
            });

        console.log("After sending to backend");
    });
});
