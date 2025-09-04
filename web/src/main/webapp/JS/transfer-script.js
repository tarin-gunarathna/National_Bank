$(document).ready(function () {
    let transferType = 'normal';

    $('#normalTransferBtn').on('click', function() {
        transferType = 'normal';
    });

    $('#scheduleTransferBtn').on('click', function() {
        transferType = 'schedule';
    });

    $('#scheduleForm').on('submit', function (e) {
        e.preventDefault();

        const sourceAccountNo = parseInt($('#sourceAccountNo').val());
        const destinationAccountNo = parseInt($('#destinationAccountNo').val());
        const amount = parseFloat($('#amount').val());

        if (!sourceAccountNo || !destinationAccountNo || !amount || amount <= 0) {
            $('#confirmation').text('Please fill all fields with valid values.').css('color', 'red');
            return;
        }

        if (transferType === 'normal') {
            // Immediate Transfer
            fetch('http://localhost:8080/national-banking-system/fundTransfer', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ sourceAccountNo, destinationAccountNo, amount })
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        $('#confirmation').text(data.message).css('color', 'green');
                    } else {
                        $('#confirmation').text(data.message).css('color', 'red');
                    }
                })
                .catch(error => {
                    console.error('Immediate Transfer Error:', error);
                    $('#confirmation').text('An error occurred during transfer.').css('color', 'red');
                });

        } else if (transferType === 'schedule') {
            // Scheduled Transfer
            const date = $('#date').val();
            const time = $('#time').val();

            console.log("wadee shedul eka 01");

            if (!date || !time) {
                $('#confirmation').text('Please select both date and time for the scheduled transfer.').css('color', 'red');
                return;
            }
            console.log("wadee shedul eka 02");

            fetch('http://localhost:8080/national-banking-system/scheduleTransfer', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ sourceAccountNo, destinationAccountNo, amount, date, time })
            })
                .then(response => response.json())
                .then(data => {
                    if (data.success) {
                        $('#confirmation').text(data.message).css('color', 'green');
                        $('#scheduleForm')[0].reset();
                        $('#destinationDetails').hide();
                        $('#scheduleFields').hide();
                        $('#scheduleCheckbox').prop('checked', false);
                    } else {
                        $('#confirmation').text(data.message).css('color', 'red');
                    }
                })
                .catch(error => {
                    console.error('Scheduled Transfer Error:', error);
                    $('#confirmation').text('Error occurred while scheduling transfer.').css('color', 'red');
                });
        }
    });



    // Destination Account Lookup
    $('#destinationAccountNo').on('input', function () {
        const accountNo = $(this).val();

        if (accountNo.length >= 4) {
            fetch(`http://localhost:8080/national-banking-system/lookup-account?accountNo=${accountNo}`)
                .then(response => response.json())
                .then(data => {
                    if (data.found) {
                        $('#destName').text(data.name);
                        $('#destMobile').text(data.mobile);
                        $('#destEmail').text(data.email);
                        $('#destinationDetails').show();
                    } else {
                        $('#destinationDetails').hide();
                    }
                })
                .catch(error => {
                    console.error("Lookup error:", error);
                    $('#destinationDetails').hide();
                });
        } else {
            $('#destinationDetails').hide();
        }
    });
});
