<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<%@ page import="com.nho.service.service.RegistrationFormLocalServiceUtil" %>
<%@ page import="com.nho.service.model.RegistrationForm" %>
<%@ page import="java.util.List" %>
<%@ page import="com.liferay.portal.kernel.util.PortalUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Layout" %>

<%
    ThemeDisplay themeDisplay = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    Layout layout = themeDisplay.getLayout(); 
    String friendlyURL = layout.getFriendlyURL();
    if ("/hydrographic-notes-admin".equals(friendlyURL)) {
%>

<!-- External Styles -->
<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">

<!-- Internal Styles -->
<style>
    /* General Modal Styles */
    .approval-modal .modal-content {
        border-radius: 12px;
        box-shadow: 0px 5px 15px rgba(0, 0, 0, 0.2);
        padding: 25px;
        margin: auto;
        text-align: center;
        border: none;
    }

    .approval-modal .modal-header {
        border-bottom: none;
        padding-bottom: 10px;
        text-align: center;
    }

    .approval-modal .modal-title {
        font-size: 24px; /* Increased font size */
        font-weight: bold;
        color: #333;
    }

    .approval-modal .close {
        background: none;
        border: none;
        font-size: 24px;
        color: #666;
        cursor: pointer;
    }

    .approval-modal .modal-body {
        font-size: 18px; /* Increased font size */
        color: #444;
        padding: 20px; /* Increased padding */
    }

    /* Success Image */
    .success-image {
        width: 500px;
        height: auto;
        margin: 20px auto;
    }

    /* Copy ID Section */
    .approval-modal-copy {
        display: flex;
        align-items: center;
        justify-content: space-between;
        background: #f8f8f8;
        border-radius: 8px;
        padding: 10px 15px;
        border: 1px solid #ddd;
        margin-top: 12px;
    }

    .approval-modal-copy input {
        flex: 1;
        font-size: 16px;
        font-weight: bold;
        border: none;
        background: transparent;
        outline: none;
        color: #333;
        text-align: center;
        margin:0px;
    }

    .approval-modal-copy .copy-btn {
        background: none;
        border: none;
        cursor: pointer;
        padding: 5px;
        transition: 0.3s ease;
    }

    .approval-modal-copy .copy-btn:hover {
        transform: scale(1.1);
    }

    .approval-modal-copy .copy-btn svg {
        width: 40px;
        height: 40px;
    }

    /* Tooltip */
    .tooltip-text {
        display: none;
        position: absolute;
        background: #333;
        color: #fff;
        padding: 5px 8px;
        border-radius: 5px;
        font-size: 12px;
        top: -30px;
        right: 0;
        white-space: nowrap;
    }

    .copy-btn:hover .tooltip-text {
        display: block;
    }

    /* Approve & Reject Buttons */
    .approve-btn, .reject-btn {
        display: flex;
        align-items: center;
        justify-content: center;
        gap: 6px;
        font-size: 14px;
        font-weight: 600;
        padding: 8px 14px;
        border: none;
        border-radius: 6px;
        cursor: pointer;
        transition: 0.3s ease;
        width: auto;
        min-width: 110px;
    }

    /* Approve Button */
    .approve-btn {
        background-color: #337AB7;
        color: #fff;
    }

    .approve-btn:hover {
        background-color: #0363A4;
    }

    /* Reject Button */
    .reject-btn {
        background-color: #E51C22;
        color: #fff;
    }

    .reject-btn:hover {
        background-color: #D9141C;
    }

    /* SVG Icons */
    .approve-btn svg, .reject-btn svg {
        width: 16px;
        height: 16px;
        fill: none;
    }
    
</style>

<!-- Content -->
<div id="content-box" class="container py-4">
    <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>

    <div class="row mb-4">
        <h2 class="col-auto heading-color">Hydrographic Notes</h2>
    </div>
    
    <portlet:resourceURL var="deleteRowInRegistrationFormDetailUrl" id="/delete/row/in/registration/form/detail"></portlet:resourceURL>

    <%
        List<RegistrationForm> registrationForms = RegistrationFormLocalServiceUtil.getRegistrationForms(-1, -1);
    %>

    <!-- Table -->
<table id="hydrographic_notes" class="table table-bordered table-hover">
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
            for (RegistrationForm data : registrationForms) {
                if (Validator.isNotNull(data)) {
        %>
        <tr>
            <td><%= Validator.isNotNull(data.getNameOfTheShip()) ? data.getNameOfTheShip() : "Not Available" %></td>
            <td><%= Validator.isNotNull(data.getAddress()) ? data.getAddress() : "Not Available" %></td>
            <td><%= Validator.isNotNull(data.getEmailAddress()) ? data.getEmailAddress() : "Not Available" %></td>
            <td><%= Validator.isNotNull(data.getMobileNumber()) ? data.getMobileNumber() : "Not Available" %></td>
           <td>
    <button class="btn approve-btn" data-id="<%= data.getRegistrationFormId() %>">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 20 20" class="approve-icon">
            <path d="M16.6667 5L7.50004 14.1667L3.33337 10" stroke="#fff" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"></path>
        </svg>
        Approve
    </button>
</td>
<td>
    <button class="btn reject-btn" onClick="deleteRow('<%=data.getRegistrationFormId()%>');">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 20 20" class="reject-icon">
            <path d="M15 5L5 15M5 5L15 15" stroke="#fff" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round"></path>
        </svg>
        Reject
    </button>
</td>
        </tr>
        <%
                }
            }
        %>
    </tbody>
</table>

   <!-- Modal -->
<div class="modal fade approval-modal" id="approvalModal" tabindex="-1">
    <div class="modal-dialog modal-lg">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title">Approval Successful</h5>
                <button type="button" class="close" data-dismiss="modal">
                    <span>&times;</span>
                </button>
            </div>
            <div class="modal-body">
                <!-- Success Image -->
                <img src="/documents/d/guest/checklist" alt="Success" class="success-image">
                <p>Your request has been successfully approved. You can now proceed with the next steps.</p>
                <p class="font-weight-bold">Approval ID:</p>
                <div class="approval-modal-copy">
                    <input type="text" id="approvedId" value="12345678" readonly>
                    <button class="copy-btn" onclick="copyId()">
                        <svg xmlns="http://www.w3.org/2000/svg" width="30px" height="30px" viewBox="0 0 24 24" fill="none">
                            <path d="M10 8V7C10 6.05719 10 5.58579 10.2929 5.29289C10.5858 5 11.0572 5 12 5H17C17.9428 5 18.4142 5 18.7071 5.29289C19 5.58579 19 6.05719 19 7V12C19 12.9428 19 13.4142 18.7071 13.7071C18.4142 14 17.9428 14 17 14H16M7 19H12C12.9428 19 13.4142 19 13.7071 18.7071C14 18.4142 14 17.9428 14 17V12C14 11.0572 14 10.5858 13.7071 10.2929C13.4142 10 12.9428 10 12 10H7C6.05719 10 5.58579 10 5.29289 10.2929C5 10.5858 5 11.0572 5 12V17C5 17.9428 5 18.4142 5.29289 18.7071C5.58579 19 6.05719 19 7 19Z" stroke="#464455" stroke-linecap="round" stroke-linejoin="round"/>
                        </svg>
                        <span class="tooltip-text">Copy</span>
                    </button>
                </div>
            </div>
        </div>
    </div>
</div>
    <!-- JavaScript -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/js/bootstrap.bundle.min.js"></script>
  <script>
        $(document).ready(function() {
            $('#hydrographic_notes').DataTable({
                responsive: true,
                paging: true,
                searching: true,
                ordering: true
            });

            // Approve button
            $('.approve-btn').click(function() {
                let approvalId = $(this).data('id');
                $('#approvedId').val(approvalId);
                $('#approvalModal').modal('show');
            });

            // Close modal
            $('.close').click(function() {
                $('#approvalModal').modal('hide');
            });
        });

        // Copy ID function
        function copyId() {
        let copyText = document.getElementById("approvedId");
        navigator.clipboard.writeText(copyText.value);
    }

        // Reject function
        function deleteRow(registrationFormId) {
            $.ajax({
                type: "POST",
                url: "${deleteRowInRegistrationFormDetailUrl}",
                data: {
                    "<portlet:namespace/>registrationFormId": registrationFormId,
                },
                success: function() {
                    window.location.reload();
                },
                error: function() {
                    alert("Error deleting record.");
                },
            });
        }
    </script>
</div>
<%
    }
%>