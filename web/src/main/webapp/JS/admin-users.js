const changeStatus = (accountNumber) =>{
    fetch('http://localhost:8080/national-banking-system/admin/changeStatus', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({ accountNumber })
    })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                alert('User status updated successfully!');
                window.location.reload();

            } else {
                $('#error-message').text(data.message || 'User status updated failed.');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            $('#error-message').text('An error occurred. Please try again.');
        });
    console.log("after went to java");
}