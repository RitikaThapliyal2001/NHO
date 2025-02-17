<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.service.AbridgedHydrographicNoteLocalServiceUtil"%>
<%@page import="com.nho.service.model.AbridgedHydrographicNote"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.portal.kernel.model.Layout"%>
<%@page import="com.liferay.portal.kernel.util.WebKeys"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@ page import="com.liferay.portal.kernel.util.PortalUtil" %>
<link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
<script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>
<%
    ThemeDisplay themeDisplayInAbridged = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    Layout layoutInAbridgedForm = themeDisplayInAbridged.getLayout(); 
    String friendlyURLInAbridged = layoutInAbridgedForm.getFriendlyURL();
    System.out.println("Friendly URL: " + friendlyURLInAbridged);
        if ("/abridged-hydrographic-note".equals(friendlyURLInAbridged)) {
    	System.out.print("inside abridged hydrographic note form");
%>
<div id="content-box" class="container py-4">
<div id="abridged-hydrographic-content-box"></div>


        <div class="row mb-4">
            <h2 class="col-auto heading-color">Abridged Hydrographic form</h2>
        </div>
        <portlet:resourceURL var="showDataOfAbridgedInClickOfViewButtonUrl" id="/show/data/of/abridged/in/click/of/view/button"></portlet:resourceURL>
        <%
            List<AbridgedHydrographicNote> hydroAbridgeNoteDatas = null;
            try {
            	hydroAbridgeNoteDatas = AbridgedHydrographicNoteLocalServiceUtil.getAbridgedHydrographicNotes(-1, -1);
            } catch (Exception e) {
            }
        %>
        <!-- Table displaying registration form data -->
        <table id="abridge_form" class="table table-bordered table-striped table-hover">
            <thead>
                <tr>
                    <th>General Locality</th>
                    <th>Chart Affected</th>
                    <th>Edition no</th>
                    <th>ENC Affected</th>
                    <th>View</th>
                </tr>
            </thead>
            <tbody>
                <%
                    try {
                        for (AbridgedHydrographicNote data : hydroAbridgeNoteDatas) {
                            if (Validator.isNotNull(data)) {
                %>
                <tr>
                    <td><%=Validator.isNotNull(data)&&Validator.isNotNull(data.getGeneralLocality()) ?data.getGeneralLocality() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getChartAffected()) ?data.getChartAffected() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getEditionNumber()) ?data.getEditionNumber() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getEncAffected()) ?data.getEncAffected(): "Not Available" %></td>
                    <td>
                    <div class="d-flex">
                        <span>
                             <div id="view-btn" class="action-btn" onClick="showDataOfAbridgedInClickOfViewButton('<%=data.getAbridgedHydrographicNoteId()%>')" style="color: white;">
                                 View
                             </div>
                        </span>
                    </div>
                    </td>
                </tr>
                <% }
                      }
                    } catch (Exception e) {
                    }
                %>
            </tbody>
        </table>
<%--         <%@ include file="/preview/abridged-hydrographic-note-preview.jsp" %> --%>
        <!-- Initialize DataTable -->
        <script type="text/javascript">
            $(document).ready(function() {
                $('#abridge_form').DataTable({
                    responsive: true,
                    paging: true,
                    searching: true,
                    ordering: true
                });
            });
    /* For delete row on reject button click */
       function showDataOfAbridgedInClickOfViewButton(abridgedHydrographicNoteId){
           $.ajax({
               type : "POST",
               url : "${showDataOfAbridgedInClickOfViewButtonUrl}",
               data : {
                   "<portlet:namespace/>abridgedHydrographicNoteId" : abridgedHydrographicNoteId,
               },
               success : function(data) {
              	 debugger;
              	 if ($('#abridged-hydrographic-content-box').length) {
                     $('#content-box').empty();
                     $('#abridged-hydrographic-content-box').html(data);
                     $('#abridgedHydrographicFormContainer').removeClass("hide");
                     console.log('Content successfully updated.');
                 }else {
                     console.log('Element #abridged-hydrographic-content-box not found');
                 }
              	var dataOfAbridged =data.APP_DATA;
              	 var parsedData = typeof dataOfAbridged.abridgedHydrographicNoteData === "string"
                     ? JSON.parse(dataOfAbridged.abridgedHydrographicNoteData)
                     : dataOfAbridged.abridgedHydrographicNoteData;
                     console.log("dataOfAbridged is-----"+parsedData);
	                $("#general-locality").val(parsedData.generalLocality);
	                $("#chart-affected").val(parsedData.chartAffected);
	                $("#edition-num").val(parsedData.editionNumber);
	                $("#enc-affected").val(parsedData.EncAffected);
	                $("#latest-update-held").val(parsedData.latestUpdateHeld);
	                $("#datetime-local").val(parsedData.dateTimeOfObservation);
	                $("#details").val(parsedData.detailsOfChanges);
	                $("#latitude").val(parsedData.positionOfDangerLatitude);
	                $("#longitude").val(parsedData.positionOfDangerLongitude);
	                $("#datum").val(parsedData.datum);
	                $("#upload-doc-link")
	                .attr("href", dataOfAbridged.documentURL) 
	                .text("Download Signature")
	                .show();
	                /* $("#upload-doc").val(parsedData.datumUsed); */
	                $("#name-ship").val(parsedData.nameAndAddress);
	                $("#fax").val(parsedData.faxNum);
	                $("#email").val(parsedData.email);
	                $("#phone").val(parsedData.phoneNumber);
	                $("#abridgedHydrographicModal").removeClass('hide');
	                $("#abridgedHydrographicModal").modal('show');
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