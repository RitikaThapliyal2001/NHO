<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@page import="com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLFileEntryLocalService"%>
<%@page import="com.liferay.document.library.kernel.model.DLFileEntry"%>
<%@page import="com.liferay.document.library.kernel.model.DLFolderConstants"%>
<%@page import="com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLFolderLocalService"%>
<%@page import="com.liferay.document.library.kernel.model.DLFolder"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IntmMonthlyReport"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var="intmMothlyDataUrl" id="/intm/monthly/data"></portlet:resourceURL>
<portlet:resourceURL var="uplaodDocumentInIntmMonthUrl" id="/upload/document/in/intm/month"></portlet:resourceURL>
<%
IntmMonthlyReport data=null;
DLFolder supportingDocumentFolder = null;
DLFolder supportingSubDocumentFolder = null;
List<DLFileEntry> attachedFileEntry=null;
FileEntry documentFileEntry=null;
String documentFileUrl="";
String documentName="";
if(Validator.isNotNull(request.getAttribute("data"))){
	data=(IntmMonthlyReport)request.getAttribute("data");
} 
if(Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmMonthlyReportId())){
	try{
	supportingDocumentFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Intm Monthly Supported Documents");
	supportingSubDocumentFolder= DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), supportingDocumentFolder.getFolderId(),String.valueOf(data.getIntmMonthlyReportId()));
	attachedFileEntry = DLFileEntryLocalServiceUtil.getFileEntries(themeDisplay.getScopeGroupId(),supportingSubDocumentFolder.getFolderId());
}catch(Exception e){
}
if(attachedFileEntry != null) {
	for (DLFileEntry uploadedFile : attachedFileEntry) {
		documentFileEntry=DLAppLocalServiceUtil.getFileEntry(uploadedFile.getFileEntryId());
		documentName=documentFileEntry.getFileName();
		documentFileUrl=DLURLHelperUtil.getDownloadURL(documentFileEntry,documentFileEntry.getFileVersion(), themeDisplay, StringPool.BLANK, false, true);
	}
 } 
}
%>
<style>
    .nho-btn-group{
    gap:10px;        
    }
</style>
  <div class="INTM-Monthly-Data postbox">
                <h2 class="hndle heading-color py-3">INTM Monthly Data</h2>
                <div class="inside">
                        <div class="row">
                            <div class="col-md-6">
                                <label for="bi_year">Year*</label>
                                <select name="bi_year" id="bi_year" required="">
                                <option value="" hidden="">Select Year</option>
                                    <option value="2024"<%=data!=null &&data.getYear().equals("2024")?"selected":""%>>2024</option>
                                    <option value="2023"<%=data!=null &&data.getYear().equals("2023")?"selected":""%>>2023</option>
                                    <option value="2022"<%=data!=null &&data.getYear().equals("2022")?"selected":""%>>2022</option>
                                    <option value="2021"<%=data!=null &&data.getYear().equals("2021")?"selected":""%>>2021</option>
                                    <option value="2020"<%=data!=null &&data.getYear().equals("2020")?"selected":""%>>2020</option>
                                    <option value="2019"<%=data!=null &&data.getYear().equals("2019")?"selected":""%>>2019</option>
                                </select>
                                <p class="tab-form-sub-heading fieldAlert hide" id="yearValidation" style="color: red;">Please Select Year</p>  
                            </div>
                            <div class="col-md-6">
                                <label for="edition">Edition*</label>
                                <select name="edition" id="edition">
                                <option value="" hidden="">Select Edition</option>
                                    <option value="1"<%=data!=null &&data.getEdition().equals("1")?"selected":""%>>1</option>
                                    <option value="2"<%=data!=null &&data.getEdition().equals("2")?"selected":""%>>2</option>
                                    <option value="3"<%=data!=null &&data.getEdition().equals("3")?"selected":""%>>3</option>
                                    <option value="4"<%=data!=null &&data.getEdition().equals("4")?"selected":""%>>4</option>
                                    <option value="5"<%=data!=null &&data.getEdition().equals("5")?"selected":""%>>5</option>
                                    <option value="6"<%=data!=null &&data.getEdition().equals("6")?"selected":""%>>6</option>
                                </select>
                                <p class="tab-form-sub-heading fieldAlert hide" id="editionValidation" style="color: red;">Please Select Edition</p>  
                            </div>
                            <div class="col-md-6">
                                <label for="bimonth_file">File Upload</label>
                                <input id="file_upload_bimonth" name="<portlet:namespace/>file_upload_bimonth" type="file" value="" class="code" placeholder="File Upload" multiple="">
                            </div>
                            <% if (Validator.isNotNull(documentName) && Validator.isNotNull(data.getIntmMonthlyReportId())){%>
    <!-- Display document name -->
    <span class="attach-detailed-overview">
        <%= documentName %>
        <!-- Create the download link -->
        <a href="<%= documentFileUrl %>" download="<%= documentName %>" class="download-link">Download</a>
    </span>
<% } else { %>
    <span class="attach-detailed-overview"></span>
<% } %>

                            <div class="col-md-6">
                            <div class="d-flex align-items-center h-100 nho-btn-group">
                                	<%
						if (data == null) {
					           %>
                            <button type="submit" value="Save" id="submit" class="btn btn-primary" onClick="intmMonthlyData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmMonthlyReportId())?data.getIntmMonthlyReportId():""%>');" name="submit">Save</button>
						<%}
						if (data != null) {
					    %>
                         <button type="submit" value="Save" id="submit" class="btn btn-primary" onClick="intmMonthlyData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmMonthlyReportId())?data.getIntmMonthlyReportId():""%>');" name="submit">Update</button>
                            <button type="button" class="btn btn-primary sub" id="intmMonthlyDataCancle">
							Cancel
						    </button>
						    <%}%>
                            </div>
                            </div>
                        </div>
                </div>
  </div>
<script>
/* for fetch the value from jQuery for backend code by ritika thapliyal*/
function intmMonthlyData(intmMonthlyReportId){
	year= $("#bi_year").val();
	edition= $("#edition").val();
	/*apply validation in fields*/
	submitForm= true;
	if(!year){
		$("#yearValidation").removeClass("hide");
		$("#bi_year").focus();
		submitForm= false;
	}else{
		$("#yearValidation").addClass("hide");
	}
	if(!edition){
		$("#editionValidation").removeClass("hide");
		$("#edition").focus();
		submitForm= false;
	}else{
		$("#editionValidation").addClass("hide");
	}
	if(submitForm){
	$.ajax({
	   type: "POST",
	   url: "${intmMothlyDataUrl}",
	   data : {
		   "<portlet:namespace/>year": year,
		   "<portlet:namespace/>edition": edition,
		   "<portlet:namespace/>intmMonthlyReportId": intmMonthlyReportId,
	   },
	   success: function (data) {
		   var result = data.APP_DATA;
	    	var intmMonthlyReportId = result["intmMonthlyReportId"];
	       $(".add-new-button").removeClass("hide");
		   $(".INTM-Monthly-Data").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   uplaodDocumentInIntmMonth('file_upload_bimonth','Intm Monthly Supported Documents',intmMonthlyReportId);
	    },});
	}}

/*save file in document and media folder code by ritika thapliyal*/
function uplaodDocumentInIntmMonth(fileID,folderName,intmMonthlyReportId){
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInIntmMonthUrl}",
        dataType: 'text',
        data: {
            "<portlet:namespace/>fileID": fileID,
            "<portlet:namespace/>command": "fileUpload",
            "<portlet:namespace/>folderName": folderName,
            "<portlet:namespace/>intmMonthlyReportId": intmMonthlyReportId,
       },
       	async: false,
        success: function (data, status) {
        	window.location.reload();
        },
        error: function (data, status, e) {
        }
    });
}
$("#intmMonthlyDataCancle").click(function () {
	window.location.reload();
});
</script>