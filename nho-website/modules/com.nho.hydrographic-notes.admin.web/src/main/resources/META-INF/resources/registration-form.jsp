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
                                <div id="approved-btn" class="action-btn" style="color: white;">
                                    Approved
                                </div>
                           </span>
                       </div>
                    </td>
                    <td>
                       <div class="d-flex">
                           <span>
                                <div id="reject-btn" class="action-btn" onClick="rejectRowInRegistrationFormDetail('<%=data.getRegistrationFormId()%>');" style="color: white;">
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

        <!-- Initialize DataTable -->
        <script type="text/javascript">
            $(document).ready(function() {
                $('#hydrographic_notes').DataTable({
                    responsive: true,
                    paging: true,
                    searching: true,
                    ordering: true
                });
            });

            /*  For delete row on reject button click */ 
         function rejectRowInRegistrationFormDetail(registrationFormId){
             $.ajax({
                 type : "POST",
                 url : "${rejectRowInRegistrationFormDetailUrl}",
                 data : {
                     "<portlet:namespace/>registrationFormId" : registrationFormId,
                 },
                 success : function(data) {
                     window.location.reload();
                 },
                 error : function(data) {
                 },
             });
         }
        </script>
    </div>
<%
    }
%>