<portlet:resourceURL var ="registrationFormDataUrl" id="/registration/form"></portlet:resourceURL>
<portlet:resourceURL var ="checkRegistrationIdUrl" id="/check/registration/id"></portlet:resourceURL>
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

        @media (max-width: 768px) {
            .registration-content {
                flex-direction: column;
            }

            .registration-image {
                display: none;
            }
        }
    </style>
    <div class="container" id="registrationForm">
        <div class="registration-container">
            <h1 class="registration-heading">Registration Form</h1>
            <div class="registration-content">
                <div class="registration-image">
                    <img src="./images/rb_4374.png" alt="Registration">
                </div>
                <div class="registration-form-container">
                    <div id="registration-form">
                        <form class="registration-form" method="post">
                            <div class="mb-4">
                                <label for="ship-name" class="form-label">Name of the Ship or Sender</label>
                                <input type="text" id="registration-ship-name" name="ship-name" class="form-control" placeholder="Enter name" required>
                            </div>
                            <div class="mb-4">
                                <label for="address" class="form-label">Address</label>
                                <textarea id="registration-address" name="address" class="form-control" rows="3" placeholder="Enter address" required></textarea>
                            </div>
                            <div class="mb-4">
                                <label for="email" class="form-label">E-mail Address</label>
                                <input type="email" id="registration-email" name="email" class="form-control" placeholder="Enter email" required>
                            </div>
                            <div class="mb-4">
                                <label for="mobile" class="form-label">Mobile Number</label>
                                <input type="tel" id="registration-mobile" name="mobile" class="form-control" placeholder="Enter mobile number" required>
                            </div>
                            <button type="submit" class="btn btn-register" onClick="registrationFormData()">Register</button>
                        </form>
                        <div class="form-footer">
                            Already Registered? <a href="#" id="show-login">Login here</a>
                        </div>
                    </div>
                    <div id="login-form" style="display: none;">
                        <div class="login-form-container">
                            <h2 class="registration-heading">Login</h2>
                            <form>
                                <div class="mb-4">
                                    <label class="form-label">Registered ID</label>
                                    <input type="text" id="check-registartion-id" class="form-control" required>
                                </div>
                                <button class="btn btn-register" onClick='checkRegistrationId();'>Login</button>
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
 <script>
    $(document).ready(function() {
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
    });

     function registrationFormData(){
      	nameOfTheShip = $("#registration-ship-name").val();
      	address = $("#registration-address").val();
      	emailAddress = $("#registration-email").val();
      	mobileNumber = $("#registration-mobile").val();
      	$.ajax({
      		type : "POST",
      		url : "${registrationFormDataUrl}",
      		data : {
      			"<portlet:namespace/>nameOfTheShip" : nameOfTheShip,
      			"<portlet:namespace/>address" : address,
      			"<portlet:namespace/>emailAddress" : emailAddress,
      			"<portlet:namespace/>mobileNumber" : mobileNumber,
      		},
      		success : function(data) {
      			window.location.reload();
      		},
      	});
      }
     function checkRegistrationId() {
    	    var registrationId = $("#check-registartion-id").val();
    	    $.ajax({
    	        type: "POST",
    	        url: "${checkRegistrationIdUrl}", 
    	        data: {
    	            "<portlet:namespace/>registrationId": registrationId 
    	        },
    	        success: function(data) {
    		        var result = data.APP_DATA;
    	            if (data.isRegistered) {
    	                // If the registration ID exists, show the registration form
    	                $("#abridgedHydrographicFormContainer").removeClass("hide");
    	                $("#registrationForm").addClass("hide");
    	            } else {
    	                alert("This registration ID does not exist.");
    	                $("#abridgedHydrographicFormContainer").hide();// Hide the form if ID doesn't exist
    	            }
    	        },
    	    });
    	}
</script>