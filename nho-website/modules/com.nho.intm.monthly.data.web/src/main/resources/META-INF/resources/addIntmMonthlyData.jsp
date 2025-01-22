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
.INTM-Monthly-Data {
    padding: 20px;
    background-color: #fff;
    border: 1px solid #ddd;
    border-radius: 6px;
    box-shadow: 0 2px 4px rgba(0, 0, 0, 0.1);
}

.INTM-Monthly-Data .hndle {
    font-size: 1.5rem;
    font-weight: 600;
    color: #002e72;
    margin-bottom: 15px;
    text-align: center;
}

.INTM-Monthly-Data label {
    font-weight: bold;
    color: #002e72;
    font-size: 0.95rem;
}

.INTM-Monthly-Data select,
.INTM-Monthly-Data input[type="file"] {
    display: block;
    width: 100%;
    padding: 5px;
    font-size: 0.95rem;
    border: 1px solid #ccc;
    border-radius: 4px;
    background:none;
    margin-top: 5px;
    height:40px;
}

.INTM-Monthly-Data select:focus,
.INTM-Monthly-Data input[type="file"]:focus {
    outline: none;
    border-color: #0056b3;
}

.INTM-Monthly-Data .fieldAlert {
    font-size: 0.9rem;
    color: red;
    margin-top: 5px;
    display: none;
}

.attach-detailed-overview {
    display: block;
    margin-top: 10px;
    font-size: 0.95rem;
    color: #333;
}

.attach-detailed-overview .download-link {
    color: #0056b3;
    text-decoration: underline;
    font-weight: bold;
}

.nho-btn-group {
    display: flex;
    justify-content:center;
    gap: 15px;
    margin-top: 20px;
}

.nho-btn-group .btn {
    padding: 8px 20px;
    font-size: 1rem;
    border-radius: 4px;
    text-transform: uppercase;
    font-weight: bold;
}

.nho-btn-group .btn-primary {
    background-color: #0056b3;
    color: #fff;
    border: none;
}

.nho-btn-group .btn-primary:hover {
    background-color: #0041a8;
}

.nho-btn-group .btn-primary.sub {
    background-color: #fff;
    color: #0056b3;
    border: 1px solid #0056b3;
}

.nho-btn-group .btn-primary.sub:hover {
    background-color: #f1f1f1;
}
/* File Details Styling */
.intm-file-details {
    background-color: #f4f6f9;
    padding: 15px;
    border: 1px solid #002e72;
    border-radius: 5px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 10px;
    margin-bottom: 20px;
    box-shadow: 0 4px 10px rgba(0, 0, 0, 0.1); 
}

/* File Name Styling */
.intm-file-name {
    font-weight: bold;
    font-size: 16px;
    color: #002e72; /* Theme color for the file name */
    text-overflow: ellipsis;
    overflow: hidden;
    white-space: nowrap;
    flex: 1;
}

/* Download Button Styling */
.intm-download-btn {
    background-color: #002e72; /* Theme color */
    color: #fff;
    text-decoration: none;
    padding:8px;
    font-size: 13px;
    font-weight: 600;
    border-radius: 8px;
    border: none;
    transition: background-color 0.3s ease, transform 0.3s ease;
    display: inline-block;
    text-align: center;
    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.2); /
}

.intm-download-btn:hover {
    background-color: #001a4d; 
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3); 
    color:#fff;
}
</style>

<div class="INTM-Monthly-Data postbox">
    <h2 class="hndle heading-color py-3">INTM Monthly Data</h2>
    <div class="inside">
        <div class="row">
            <div class="col-md-4">
                <label for="bi_year">Year*</label>
                <select name="bi_year" id="bi_year" required="">
                    <option value="" hidden="">Select Year</option>
                    <option value="2024" <%= data != null && data.getYear().equals("2024") ? "selected" : "" %>>2024</option>
                    <option value="2023" <%= data != null && data.getYear().equals("2023") ? "selected" : "" %>>2023</option>
                    <option value="2022" <%= data != null && data.getYear().equals("2022") ? "selected" : "" %>>2022</option>
                    <option value="2021" <%= data != null && data.getYear().equals("2021") ? "selected" : "" %>>2021</option>
                    <option value="2020" <%= data != null && data.getYear().equals("2020") ? "selected" : "" %>>2020</option>
                    <option value="2019" <%= data != null && data.getYear().equals("2019") ? "selected" : "" %>>2019</option>
                </select>
                <p class="tab-form-sub-heading fieldAlert hide" id="yearValidation">Please Select Year</p>
            </div>
            <div class="col-md-4">
                <label for="edition">Edition*</label>
                <select name="edition" id="edition">
                    <option value="" hidden="">Select Edition</option>
                    <option value="1" <%= data != null && data.getEdition().equals("1") ? "selected" : "" %>>1</option>
                    <option value="2" <%= data != null && data.getEdition().equals("2") ? "selected" : "" %>>2</option>
                    <option value="3" <%= data != null && data.getEdition().equals("3") ? "selected" : "" %>>3</option>
                    <option value="4" <%= data != null && data.getEdition().equals("4") ? "selected" : "" %>>4</option>
                    <option value="5" <%= data != null && data.getEdition().equals("5") ? "selected" : "" %>>5</option>
                    <option value="6" <%= data != null && data.getEdition().equals("6") ? "selected" : "" %>>6</option>
                </select>
                <p class="tab-form-sub-heading fieldAlert hide" id="editionValidation">Please Select Edition</p>
            </div>
            <div class="col-md-4">
                <label for="bimonth_file">File Upload</label>
                <input id="file_upload_bimonth" name="<portlet:namespace/>file_upload_bimonth" type="file" value="" class="form-control" placeholder="File Upload" multiple="">
            </div>
            <% if (Validator.isNotNull(documentName) && Validator.isNotNull(data.getIntmMonthlyReportId())) { %>
            <div class="col-md-4">
                <label for="intm-file-name" class="intm-label">Uploaded Document</label>
                <div class="intm-file-details">
                    <span class="attach-detailed-overview"><%= documentName %></span>
                    <a href="<%= documentFileUrl %>" download="<%= documentName %>" class="intm-download-btn download-link">Download</a>
                </div>
            </div>
            <% } else { %>
            <div class="col-md-4">
                <span class="attach-detailed-overview"></span>
            </div>
            <% } %>
        </div>
        <div class="nho-btn-group">
            <%
            if (data == null) {
            %>
            <button type="submit" value="Save" id="submit" class="btn btn-primary" onClick="intmMonthlyData('<%= Validator.isNotNull(data) && Validator.isNotNull(data.getIntmMonthlyReportId()) ? data.getIntmMonthlyReportId() : "" %>');" name="submit">Save</button>
            <% }
            if (data != null) {
            %>
            <button type="submit" value="Save" id="submit" class="btn btn-primary" onClick="intmMonthlyData('<%= Validator.isNotNull(data) && Validator.isNotNull(data.getIntmMonthlyReportId()) ? data.getIntmMonthlyReportId() : "" %>');" name="submit">Update</button>
            <button type="button" class="btn btn-primary sub" id="intmMonthlyDataCancle">Cancel</button>
            <% } %>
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