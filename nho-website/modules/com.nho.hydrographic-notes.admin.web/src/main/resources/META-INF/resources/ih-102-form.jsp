<%@page import="com.nho.service.service.HydrographicNoteIhLocalServiceUtil"%>
<%@page import="com.nho.service.model.HydrographicNoteIh"%>
<%@page import="com.liferay.portal.kernel.theme.ThemeDisplay"%>
<%@ page import="com.liferay.portal.kernel.util.WebKeys" %>
<%@ page import="com.liferay.portal.kernel.util.Validator" %>
<%@ page import="com.nho.service.service.RegistrationFormLocalServiceUtil" %>
<%@ page import="com.nho.service.model.RegistrationForm" %>
<%@ page import="java.util.List" %>
<%@ page import="com.liferay.portal.kernel.util.PortalUtil" %>
<%@ page import="com.liferay.portal.kernel.model.Layout" %>
<%
    ThemeDisplay themeDisplayInIh = (ThemeDisplay) request.getAttribute(WebKeys.THEME_DISPLAY);
    Layout layoutInIh102Form = themeDisplayInIh.getLayout(); 
    String friendlyURLInIh = layoutInIh102Form.getFriendlyURL();
    System.out.println("Friendly URL: " + friendlyURLInIh);
        if ("/ih-102-form".equals(friendlyURLInIh)) {
    	System.out.print("inside registration form");
%>
<div id="content-box" class="container py-4">
<div id="ih-hydrographic-content-box"></div>
        <link rel="stylesheet" type="text/css" href="https://cdn.datatables.net/2.0.7/css/dataTables.dataTables.css">
        <script type="text/javascript" src="https://cdn.datatables.net/2.0.7/js/dataTables.js"></script>

        <div class="row mb-4">
            <h2 class="col-auto heading-color">Ih 102 form</h2>
        </div>
        <portlet:resourceURL var="showDataOfIhInClickOfViewButtonUrl" id="/show/data/of/ih/in/click/of/view/button"></portlet:resourceURL>
        <%
            List<HydrographicNoteIh> hydroGraphicNoteIhDatas = null;
            try {
            	hydroGraphicNoteIhDatas = HydrographicNoteIhLocalServiceUtil.getHydrographicNoteIhs(-1, -1);
            } catch (Exception e) {
            }
        %>
        <!-- Table displaying registration form data -->
        <table id="ih_102_Form" class="table table-bordered table-striped table-hover">
            <thead>
                <tr>
                    <th>Date</th>
                    <th>Ref. Number</th>
                    <th>Name of the Ship or Sender</th>
                    <th>Address</th>
                    <th>View</th>
                </tr>
            </thead>
            <tbody>
                <%
                    try {
                        for (HydrographicNoteIh data : hydroGraphicNoteIhDatas) {
                            if (Validator.isNotNull(data)) {
                %>
                <tr>
                    <td><%=Validator.isNotNull(data)&&Validator.isNotNull(data.getDate()) ? data.getDate() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getRefNumber()) ? data.getRefNumber() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getNameOfShip()) ? data.getNameOfShip() : "Not Available" %></td>
                    <td><%= Validator.isNotNull(data)&&Validator.isNotNull(data.getAddress()) ? data.getAddress() : "Not Available" %></td>
                    <td>
                    <div class="d-flex">
                        <span>
                             <div id="view-btn" class="action-btn" onClick="showDataOfIhInClickOfViewButton('<%=data.getHydrographicNoteIhId()%>')" style="color: white;">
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
        <%@ include file="/preview/ih-102-form-preview.jsp" %>
        
        <!-- Initialize DataTable -->
        <script type="text/javascript">
            $(document).ready(function() {
                $('#ih_102_Form').DataTable({
                    responsive: true,
                    paging: true,
                    searching: true,
                    ordering: true
                });
            });
            
    /* For delete row on reject button click */
       function showDataOfIhInClickOfViewButton(hydrographicNoteIhId){
           $.ajax({
               type : "POST",
               url : "${showDataOfIhInClickOfViewButtonUrl}",
               data : {
                   "<portlet:namespace/>hydrographicNoteIhId" : hydrographicNoteIhId,
               },
               success : function(data) {
              	 debugger;
              	 if ($('#ih-hydrographic-content-box').length) {
                     // Empty the content box before inserting new content
                     $('#content-box').empty();
                     

                     // Insert the new HTML into the content box
                     $('#ih-hydrographic-content-box').html(data);
                     $('.ih102-form-container').removeClass("hide");

                     // Log a success message if the content was inserted correctly
                     console.log('Content successfully updated.');
                 } else {
                     // Log an error if the target element is not found
                     console.log('Element #ih-hydrographic-content-box not found');
                 }
              	var dataOfhydro =data.APP_DATA;
              	 console.log("dataOfhydro is-----"+dataOfhydro);
              	   var parsedData =   typeof dataOfhydro === "string" ? JSON.parse(dataOfhydro) : dataOfhydro;
	                console.log("parsedData is-------"+parsedData.hydrographicNoteIhId);
	                $("#date").val(parsedData.date);
	                $("#refNumber").val(parsedData.refNumber);
	                $("#shipName").val(parsedData.nameOfShip);
	                $("#address").val(parsedData.address);
	                $("#tel").val(parsedData.telFaxEmailAddress);
	                $("#date-time").val(parsedData.observationDataAndTime);
	                $("#objectOfChanges").val(parsedData.objectOfChangesObserved);
	                $("#latitude").val(parsedData.geographicalPositionLatitude);
	                $("#longitude").val(parsedData.geographicalPositionLongitude);
	                $("#positionMethod").val(parsedData.positionMethod);
	                $("#datumUsed").val(parsedData.datumUsed);
	                $("#chartsAffected").val(parsedData.chartsAffected);
	                $("#encAffected").val(parsedData.encsAffected);
	                $("#latestNotices").val(parsedData.latestEditionOfIndian);
	                $("#tracingPlot").val(parsedData.tracingPlotPhotograph);
	                $("#latestUpdate").val(parsedData.latestUpdateDiskHeld);
	                $("#publicationAffected").val(parsedData.publicationAffectedEdition);
	                $("#pageOrLightNo").val(parsedData.pageNum);
	                $("#publicationsAffected").val(parsedData.publicationAffected);
	                $("#documentsAttached").val(parsedData.detailsOfDocuments);
	                $("#details").val(parsedData.details);
	                $("#limitations").val(parsedData.limitationsReporting);
	                
              	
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