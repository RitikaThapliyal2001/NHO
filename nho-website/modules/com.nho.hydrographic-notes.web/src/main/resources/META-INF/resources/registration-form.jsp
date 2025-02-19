<portlet:resourceURL var="registrationFormDataUrl" id="/registration/form"></portlet:resourceURL>
<portlet:resourceURL var="checkRegistrationIdUrl" id="/check/registration/id"></portlet:resourceURL>

<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    .registration-container {
        max-width: 1366px;
        margin: 3rem auto;
        background-color: #fff;
        border-radius: 12px;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.3);
        overflow: hidden;
        padding: 2rem;
    }

    .registration-heading {
        text-align: center;
        font-size: 30px;
        color: #002E72;
        text-transform: uppercase;
        font-weight: 700;
        margin-bottom: 2rem;
    }

    .registration-content {
        display: flex;
        flex-wrap: wrap;
    }

    .registration-image {
        flex: 1;
        display: flex;
        align-items: center;
        justify-content: center;
        padding: 1rem;
    }

    .registration-image img {
        max-width: 100%;
        height: auto;
        object-fit: cover;
    }

    .registration-form-container {
        flex: 1;
        padding: 5rem;
    }

    .form-label {
        font-weight: 600;
        color: #002E72;
        font-size: 1rem;
    }

    .form-control {
        padding: 0.75rem;
        font-size: 0.95rem;
        border-radius: 6px;
        border: 1px solid #ccc;
    }

    .form-control:focus {
        border-color: #002E72;
        box-shadow: 0 0 5px rgba(0, 46, 114, 0.5);
    }

    .btn-register {
        background-color: #002E72;
        color: white;
        border: none;
        padding: 0.7rem 1.2rem;
        font-size: 1rem;
        border-radius: 6px;
        cursor: pointer;
        width: 100%;
        margin-top: 1.2rem;
        transition: background-color 0.3s;
    }

    .btn-register:hover {
        background-color: #0045a4;
    }

    .form-footer {
        text-align: center;
        margin-top: 1.5rem;
        font-size: 0.85rem;
        color: #666;
    }

    .form-footer a {
        color: #002E72;
        text-decoration: none;
    }

    .form-footer a:hover {
        text-decoration: underline;
    }

    .login-form-container {
        max-width: 500px;
        margin: auto;
        padding: 2rem;
        background: #fff;
        border-radius: 12px;
        box-shadow: 0 4px 8px rgba(0, 0, 0, 0.2);
        text-align: center;
    }

    #registrationSuccessModal .modal-content,
    #invalidRegistrationIdModal .modal-content {
        border-radius: 12px;
        border: none;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
    }

    #registrationSuccessModal .modal-header,
    #invalidRegistrationIdModal .modal-header {
        background-color: #002E72;
        color: white;
        border-top-left-radius: 12px;
        border-top-right-radius: 12px;
        text-align: center;
    }

    #registrationSuccessModal .modal-title,
    #invalidRegistrationIdModal .modal-title {
        font-weight: 700;
        font-size: 1.2rem;
        margin: auto;
    }

    #registrationSuccessModal .modal-body,
    #invalidRegistrationIdModal .modal-body {
        text-align: center;
        padding: 2rem;
    }

    #registrationSuccessModal .modal-body img,
    #invalidRegistrationIdModal .modal-body img {
        height: 225px;
        width: 300px;
        margin-bottom: 1rem;
    }

    #registrationSuccessModal .modal-body h4,
    #invalidRegistrationIdModal .modal-body h4 {
        font-size: 1.4rem;
        font-weight: 700;
        color: #002E72;
    }

    #registrationSuccessModal .modal-body p,
    #invalidRegistrationIdModal .modal-body p {
        font-size: 1rem;
        color: #444;
        margin-bottom: 0;
    }

    #registrationSuccessModal .modal-footer,
    #invalidRegistrationIdModal .modal-footer {
        border-top: none;
        padding-bottom: 1.5rem;
    }

    #registrationSuccessModal .btn-primary,
    #invalidRegistrationIdModal .btn-primary {
        background-color: #002E72;
        border: none;
        padding: 0.6rem 1.5rem;
        font-size: 1rem;
        border-radius: 6px;
    }

    #registrationSuccessModal .btn-primary:hover,
    #invalidRegistrationIdModal .btn-primary:hover {
        background-color: #0045a4;
    }

    /* Responsive Adjustments */
    @media (max-width: 768px) {
        .registration-content {
            flex-direction: column;
        }

        .registration-image {
            display: none;
        }

        #registrationSuccessModal .modal-body,
        #invalidRegistrationIdModal .modal-body {
            padding: 1.5rem;
        }
    }
</style>

<!-- Registration Form -->
<div class="container" id="registrationForm">
    <div class="registration-container">
        <h1 class="registration-heading">Registration Form</h1>
        <div class="registration-content">
            <div class="registration-image">
                <img src="/documents/d/guest/rb_4374" alt="Registration">
            </div>
            <div class="registration-form-container">
                <div id="registration-form">
                    <form class="registration-form needs-validation" method="post" novalidate>
                        <div class="mb-4">
                            <label for="registration-ship-name" class="form-label">Name of the Ship or Sender</label>
                            <input type="text" id="registration-ship-name" name="ship-name" class="form-control" placeholder="Enter name" required>
                            <div class="invalid-feedback">Please enter the name of the ship or sender.</div>
                        </div>
                        <div class="mb-4">
                            <label for="registration-address" class="form-label">Address</label>
                            <textarea id="registration-address" name="address" class="form-control" rows="3" placeholder="Enter address" required></textarea>
                            <div class="invalid-feedback">Please enter an address.</div>
                        </div>
                        <div class="mb-4">
                            <label for="registration-email" class="form-label">E-mail Address</label>
                            <input type="email" id="registration-email" name="email" class="form-control" placeholder="Enter email" required>
                            <div class="invalid-feedback">Please enter a valid email address.</div>
                        </div>
                        <div class="mb-4">
                            <label for="registration-mobile" class="form-label">Mobile Number</label>
                            <input type="tel" id="registration-mobile" name="mobile" class="form-control" placeholder="Enter mobile number" required pattern="[0-9]{10}">
                            <div class="invalid-feedback">Please enter a valid 10-digit mobile number.</div>
                        </div>
                        <button type="submit" class="btn btn-register">Register</button>
                    </form>
                    <div class="form-footer">
                        Already Registered? <a href="#" id="show-login">Login here</a>
                    </div>
                </div>
                <div id="login-form" style="display: none;">
                    <div class="login-form-container">
                        <h2 class="registration-heading">Login</h2>
                        <form class="needs-validation" novalidate>
                            <div class="mb-4">
                                <label class="form-label">Registered ID</label>
                                <input type="text" id="check-registration-id" class="form-control" required>
                                <div class="invalid-feedback">Please enter your registered ID.</div>
                            </div>
                            <button class="btn btn-register">Login</button>
                        </form>
                        <div class="form-footer">
                            <a href="#" id="show-registration">Back to Registration</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Registration Success Modal -->
<div class="modal fade hide" id="registrationSuccessModal" tabindex="-1" aria-labelledby="registrationSuccessModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="registrationSuccessModalLabel">Registration Submitted</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <img src="/documents/d/guest/9462114">
                <h4>Registration Successful!</h4>
                <p>You will be notified once the admin reviews and approves your request. Please keep your ID confidential.</p>
            </div>
            <div class="modal-footer justify-content-center">
                <button type="button" class="btn btn-primary" data-bs-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<!-- Invalid Registration ID Modal -->
<div class="modal fade hide" id="invalidRegistrationIdModal" tabindex="-1" aria-labelledby="invalidRegistrationIdModalLabel" aria-hidden="true">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="invalidRegistrationIdModalLabel">Invalid Registration ID</h5>
                <button type="button" class="btn-close btn-close-white" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <img src="/documents/d/guest/no-data-concept-illustration">
                <h4>Registration ID Not Found</h4>
                <p>The registration ID you entered does not exist. Please check the ID and try again.</p>
            </div>
            <div class="modal-footer justify-content-center">
                <button type="button" class="btn btn-primary" data-bs-dismiss="modal">Close</button>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS and dependencies -->
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.min.js"></script>

<script>
$(document).ready(function() {
    // Toggle between registration and login forms
    $('#show-login').click(function(e) {
        e.preventDefault();
        $('#registration-form').hide();
        $('#login-form').show();
    });

    $('#show-registration').click(function(e) {
        e.preventDefault();
        $('#login-form').hide();
        $('#registration-form').show();
    });

    // Ensure modals are properly closed when clicking outside or pressing ESC
    $('#registrationSuccessModal').on('hidden.bs.modal', function () {
        console.log("Registration Success Modal Closed");
    });

    $('#invalidRegistrationIdModal').on('hidden.bs.modal', function () {
        console.log("Invalid Registration ID Modal Closed");
    });

    // Form validation and submission
    (function () {
        'use strict';
        var forms = document.querySelectorAll('.needs-validation');
        Array.prototype.slice.call(forms).forEach(function (form) {
            form.addEventListener('submit', function (event) {
                if (!form.checkValidity()) {
                    event.preventDefault();
                    event.stopPropagation();
                } else {
                    event.preventDefault();
                    if (form.classList.contains('registration-form')) {
                        registrationFormData(event);
                    } else {
                        checkRegistrationId(event);
                    }
                }
                form.classList.add('was-validated');
            }, false);
        });
    })();

    function registrationFormData(event) {
        var nameOfTheShip = $("#registration-ship-name").val();
        var address = $("#registration-address").val();
        var emailAddress = $("#registration-email").val();
        var mobileNumber = $("#registration-mobile").val();

        $.ajax({
            type: "POST",
            url: "${registrationFormDataUrl}",
            data: {
                "<portlet:namespace/>nameOfTheShip": nameOfTheShip,
                "<portlet:namespace/>address": address,
                "<portlet:namespace/>emailAddress": emailAddress,
                "<portlet:namespace/>mobileNumber": mobileNumber,
                "<portlet:namespace/>status": "pending",
            },
            success: function(data) {
                var result = data.APP_DATA;
                $('#registrationSuccessModal').removeClass('hide');
                $('#registrationSuccessModal').modal('show');
                $(".registration-form")[0].reset();
            },
            error: function() {
                alert("An error occurred. Please try again.");
            }
        });
    }

    function checkRegistrationId(event) {
        var registrationId = $("#check-registration-id").val();
        $.ajax({
            type: "POST",
            url: "${checkRegistrationIdUrl}",
            data: {
                "<portlet:namespace/>registrationId": registrationId
            },
            success: function(data) {
                var result = data.APP_DATA;
                if (data.isRegistered) {
                    $("#abridgedHydrographicFormContainer").removeClass("hide");
                    $("#registrationForm").addClass("hide");
                } else {
                	$('#invalidRegistrationIdModal').removeClass('hide');
                    $('#invalidRegistrationIdModal').modal('show');
                }
            },
            error: function() {
            	$('#invalidRegistrationIdModal').removeClass('hide');
                $('#invalidRegistrationIdModal').modal('show');
            }
        });
    }
});
</script>