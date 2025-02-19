<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<%@ page import="com.nho.service.service.RegistrationFormLocalServiceUtil" %>
<%@ page import="com.nho.service.model.RegistrationForm" %>
<%@ page import="java.util.List" %>
<%@ page import="com.liferay.portal.kernel.util.PortalUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Layout" %>
<!-- Bootstrap CSS -->
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
    #approveSuccessModal .modal-content,
    #rejectModal .modal-content {
        border-radius: 12px;
        border: none;
        box-shadow: 0 8px 16px rgba(0, 0, 0, 0.2);
    }

    #approveSuccessModal .modal-header,
    #rejectModal .modal-header {
        background-color: #002E72;
        color: white;
        border-top-left-radius: 12px;
        border-top-right-radius: 12px;
        text-align: center;
    }

    #approveSuccessModal .modal-title,
    #rejectModal .modal-title {
        font-weight: 700;
        font-size: 1.5rem; /* Increased heading size */
        margin: auto;
    }

    #approveSuccessModal .modal-body,
    #rejectModal .modal-body {
        text-align: center;
        padding: 2rem;
    }

    #approveSuccessModal .modal-body h4,
    #rejectModal .modal-body h4 {
        font-size: 1.8rem; /* Increased sub-heading size */
        font-weight: 700;
        color: #002E72;
    }

    .modal-body img {
        height: 225px;
        width: 300px;
        margin-bottom: 1rem;
    }

    #approveSuccessModal .modal-body p,
    #rejectModal .modal-body p {
        font-size: 1.2rem; /* Increased font size for details */
        color: #444;
        margin-bottom: 0.5rem;
    }

    #rejectModal .form-group label {
        font-size: 1.3rem; /* Increased label size */
        font-weight: 600;
    }

    #rejectModal .form-control {
        font-size: 1.1rem; /* Increased text area font size */
    }

    #approveSuccessModal .modal-footer,
    #rejectModal .modal-footer {
        border-top: none;
        padding-bottom: 1.5rem;
    }

    #approveSuccessModal .btn-primary,
    #rejectModal .btn-primary,
    #rejectModal .btn-danger,
    #rejectModal .btn-secondary {
        background-color: #002E72;
        border: none;
        padding: 0.8rem 2rem; /* Increased button padding */
        font-size: 1.1rem;
        border-radius: 8px;
    }

    #approveSuccessModal .btn-primary:hover,
    #rejectModal .btn-primary:hover,
    #rejectModal .btn-danger:hover,
    #rejectModal .btn-secondary:hover {
        background-color: #0045a4;
    }

    #rejectModal .btn-danger {
        background-color: #d9534f; /* Specific color for Reject button */
    }
</style>

<%
    ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    Layout layout = themeDisplay.getLayout(); 
    String friendlyURL = layout.getFriendlyURL();
    System.out.println("Friendly URL: " + friendlyURL);
    if ("/hydrographic-notes-admin".equals(friendlyURL)) {
        System.out.print("inside registration form");
%>

    <div id="content-box" class="container py-4">
        <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
        <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>

        <div class="row mb-4">
            <h2 class="col-auto heading-color">Hydrographic Notes</h2>
        </div>
        
        <portlet:resourceURL var="rejectRowInRegistrationFormDetailUrl" id="/reject/row/in/registration/form/detail"></portlet:resourceURL>
        
        <%
            List<RegistrationForm> registrationFormDatass = null;
            try {
                registrationFormDatass = RegistrationFormLocalServiceUtil.getRegistrationForms(-1, -1);
            } catch (Exception e) {
            }
        %>

        <!-- Table displaying registration form data -->
        <table id="hydrographic_notes" class="table table-bordered table-striped table-hover">
            <thead>
                <tr>
                    <th>Name of the Ship or Sender</th>
                    <th>Address</th>
                    <th>Email Address</th>
                    <th>Mobile Number</th>
                    <th>Approve</th>
                    <th>Reject</th>
                </tr>
            </thead>
            <tbody>
                <%
                    try {
                        for (RegistrationForm data : registrationFormDatass) {
                            if (Validator.isNotNull(data)) {
                %>
                <tr>
                    <td><%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNameOfTheShip()) ? data.getNameOfTheShip() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getAddress()) ? data.getAddress() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getEmailAddress()) ? data.getEmailAddress() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getMobileNumber()) ? data.getMobileNumber() : "Not Available" %></td>
                    <td>
                       <div class="d-flex">
                           <span>
                                <div class="action-btn approve-btn" data-id="<%=data.getRegistrationFormId()%>" style="color: white;">
                                    Approve
                                </div>
                           </span>
                       </div>
                    </td>
                    <td>
                       <div class="d-flex">
                           <span>
                                <div class="action-btn reject-btn" data-id="<%=data.getRegistrationFormId()%>" style="color: white;">
                                    Reject
                                </div>
                           </span>
                       </div>
                    </td>
                </tr>
                <%
                            }
                        }
                    } catch (Exception e) {
                    }
                %>
            </tbody>
        </table>

        <!-- Approve Success Modal -->
        <div class="modal fade hide" id="approveSuccessModal" tabindex="-1" role="dialog" aria-labelledby="approveSuccessModalLabel" aria-hidden="true">
             <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="approveSuccessModalLabel">Approval Successful</h5>
                        <button type="button" class="close" data-bs-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                    <img src="/documents/d/guest/checklist">
                        <h4>Registration Approved Successfully!</h4>
                        <p>ID: <span id="approvedId"></span></p>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-primary" data-bs-dismiss="modal">Close</button>
                    </div>
                </div>
            </div>
        </div>

        <!-- Reject Modal -->
        <div class="modal fade hide" id="rejectModal" tabindex="-1" role="dialog" aria-labelledby="rejectModalLabel" aria-hidden="true">
             <div class="modal-dialog modal-lg">
                <div class="modal-content">
                    <div class="modal-header">
                        <h5 class="modal-title" id="rejectModalLabel">Reject Registration</h5>
                        <button type="button" class="close" data-bs-dismiss="modal" aria-label="Close">
                            <span aria-hidden="true">&times;</span>
                        </button>
                    </div>
                    <div class="modal-body">
                    <img src="/documents/d/guest/3024051">
                        <form>
                            <div class="form-group">
                                <label for="rejectReason">Reason for Rejection</label>
                                <textarea class="form-control" id="rejectReason" rows="3"></textarea>
                            </div>
                        </form>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="button" class="btn btn-danger" onclick="confirmReject()">Reject</button>
                    </div>
                </div>
            </div>
        </div>

        <!-- Initialize DataTable and Modal Interactions -->
        <!-- Bootstrap JS and dependencies -->
<!-- <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script> -->
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.6/dist/umd/popper.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.min.js"></script>
        <script type="text/javascript">
            $(document).ready(function() {
                $('#hydrographic_notes').DataTable({
                    responsive: true,
                    paging: true,
                    searching: true,
                    ordering: true
                });

                // Handle Approve button click
                $('.approve-btn').click(function() {
                    var registrationFormId = $(this).data('id');
                    $('#approvedId').text(registrationFormId); // Set the dynamic ID
                    $('#approveSuccessModal').removeClass('hide');
                    $('#approveSuccessModal').modal('show');
                });

                // Handle Reject button click
                $('#rejectReason').on('input', function() {
                    if ($(this).val().trim() !== '') {
                        $('.btn-danger').prop('disabled', false);
                    } else {
                        $('.btn-danger').prop('disabled', true);
                    }
                });
                
                $('.reject-btn').click(function() {
                    var registrationFormId = $(this).data('id');
                    $('#rejectModal').removeClass("hide");
                    $('#rejectModal').data('id', registrationFormId).modal('show');
                    $('.btn-danger').prop('disabled', true);
                });
            });

            function confirmReject() {
                var registrationFormId = $('#rejectModal').data('id');
                var rejectReason = $('#rejectReason').val();

                $.ajax({
                    type: "POST",
                    url: "${rejectRowInRegistrationFormDetailUrl}",
                    data: {
                        "<portlet:namespace/>registrationFormId": registrationFormId,
                        "<portlet:namespace/>rejectReason": rejectReason
                    },
                    success: function(data) {
                        window.location.reload();
                    },
                    error: function(data) {
                        // Handle error
                    },
                });
            }
        </script>
    </div>

<%
    }
%>