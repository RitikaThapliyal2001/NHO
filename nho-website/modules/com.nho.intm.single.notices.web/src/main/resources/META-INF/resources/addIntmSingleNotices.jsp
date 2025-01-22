<%@page import="com.liferay.petra.string.StringPool"%>
<%@page import="com.liferay.document.library.util.DLURLHelperUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLAppLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLFileEntryLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.service.DLFolderLocalServiceUtil"%>
<%@page import="com.liferay.document.library.kernel.model.DLFolderConstants"%>
<%@page import="com.liferay.portal.kernel.repository.model.FileEntry"%>
<%@page import="com.liferay.document.library.kernel.model.DLFileEntry"%>
<%@page import="com.liferay.document.library.kernel.model.DLFolder"%>
<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IntmSingleNotice"%>
<%@page import="com.nho.service.service.IntmMonthlyReportLocalServiceUtil"%>
<%@page import="java.util.List"%>
<%@ include file="/init.jsp" %>

<portlet:resourceURL var="getEditionByYearUrl" id="/edition/year"></portlet:resourceURL>
<portlet:resourceURL var="intmSignleNoticeDataUrl" id="/intm/single/notice"></portlet:resourceURL>
<portlet:resourceURL var="uplaodDocumentInIntmSingleNoticeUrl" id="/upload/doc/in/intm/single/notice"></portlet:resourceURL>
<%
IntmSingleNotice data=null;
String selectedEdition ="";
if(Validator.isNotNull(request.getAttribute("data"))){
	data=(IntmSingleNotice)request.getAttribute("data");
	selectedEdition = data.getEdition();
}
DLFolder supportingDocumentFolder = null;
DLFolder supportingSubDocumentFolder = null;
List<DLFileEntry> attachedFileEntry=null;
FileEntry documentFileEntry=null;
String documentFileUrl="";
String documentName="";
if(Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmSingleNoticeId())){
	try{
	supportingDocumentFolder = DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(),DLFolderConstants.DEFAULT_PARENT_FOLDER_ID, "Intm Sigle Notice Supported Documents");
	supportingSubDocumentFolder= DLFolderLocalServiceUtil.getFolder(themeDisplay.getScopeGroupId(), supportingDocumentFolder.getFolderId(),String.valueOf(data.getIntmSingleNoticeId()));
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
.postbox-intm-single-notices-form {
    padding: 30px;
    background-color: #fff;
    border: 1px solid #ddd;
    border-radius: 6px;
    box-shadow: 0 2px 6px rgba(0, 0, 0, 0.1);
    width: 100%;
}

.postbox-intm-single-notices-form .hndle.heading-color {
    font-size: 1.8rem;
    font-weight: 600;
    text-align: center;
    margin-bottom: 20px;
    color: #002e72;
}

.postbox-intm-single-notices-form .intm-label {
    font-weight: bold;
    font-size: 1rem;
    color: #002e72;
    margin-bottom: 5px;
}

.postbox-intm-single-notices-form .form-control,
.postbox-intm-single-notices-form .form-select {
    padding: 8px;
    font-size: 1rem;
    border: 1px solid #002e72;
    border-radius: 5px;
    width: 100%;
    background: none;
    height: 48px;
    
}

.postbox-intm-single-notices-form .intm-checkbox {
    width: 20px;
    height: 20px;
}

.postbox-intm-single-notices-form .intm-alert {
    color: red;
    font-size: 0.9rem;
    margin-top: 5px;
}

.postbox-intm-single-notices-form .intm-btn {
    padding: 10px 25px;
    font-size: 1rem;
    border-radius: 5px;
    text-transform: uppercase;
    font-weight: bold;
    cursor: pointer;
    margin-top: 20px;
}

.postbox-intm-single-notices-form .intm-btn-primary {
    background-color: #002e72;
    color: white;
    border: none;
}

.postbox-intm-single-notices-form .intm-btn-primary:hover {
    background-color: #0041a8;
}

.postbox-intm-single-notices-form .intm-btn-secondary {
    background-color: white;
    color: #002e72;
    border: 1px solid #002e72;
}

.postbox-intm-single-notices-form .intm-btn-secondary:hover {
    background-color: #f1f1f1;
}

.postbox-intm-single-notices-form .intm-file-details {
    font-size: 1rem;
    color: #333;
    height: 48px;
}

.postbox-intm-single-notices-form .intm-download-link {
    color: #0041a8;
    text-decoration: none;
    margin-left: 10px;
    font-weight: bold;
}

.postbox-intm-single-notices-form .form-check-input {
    margin-left: 10px;
}

.postbox-intm-single-notices-form .old_notice_num input {
    width: 100%;
}

.postbox-intm-single-notices-form .row {
    margin-bottom: 20px;
}

.postbox-intm-single-notices-form .col-md-4 {
    margin-bottom: 20px;
}
.btn-outer-here{
 display:flex;
 justify-content:center;
 gap:20px;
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
<div id="intm_notice_form_meta_box" class="postbox-intm-single-notices-form">
    <h2 class="hndle heading-color py-3">Intm Single Notice</h2>
    <div class="inside">
        <form id="intmSingleNoticesForm" class="intm-single-notices-form">
            <div class="row">
                <div class="col-md-4">
                    <label for="bi_year" class="intm-label">Year*</label>
                    <select name="bi_year" id="bi_year" class="form-select intm-input" onchange="getEditionByYear()" required>
                        <option>Choose Year</option>
                        <%
                        List<String> distinctyears = IntmMonthlyReportLocalServiceUtil.getDistinctYears();
                        for(String year : distinctyears){%>
                            <option value="<%=year%>" <%=data!=null &&data.getYear().equals(year)?"selected":""%>><%=year%></option>
                        <%}%>
                    </select>
                    <p class="intm-alert fieldAlert hide" id="yearValidation">Please Enter Notice NO.</p>
                </div>
                <div class="col-md-4">
                    <label for="bimonth_id" class="intm-label">Edition*</label>
                    <select name="bimonth_id" id="bimonth_id" class="form-select intm-input"></select>
                    <p class="intm-alert fieldAlert hide" id="editionValidation">Please Enter Notice NO.</p>
                </div>
                <div class="col-md-4">
                    <label for="notice_no" class="intm-label">Notice No:</label>
                    <input name="notice_no" type="text" id="notice_no" class="form-control intm-input" 
                           value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNoticeNum())?data.getNoticeNum():"" %>">
                    <p class="intm-alert fieldAlert hide" id="noticeNoValidation">Please Enter Notice NO.</p>
                </div>
                
                <div class="col-md-4 old_notice_num hide">
                    <label for="old_notice_num" class="intm-label">Please enter Old Notice Details</label>
                    <input type="text" id="old_notice_num" class="form-control intm-input" value="">
                </div>
                <div class="col-md-4">
                    <label for="chart_no" class="intm-label">Chart No.:</label>
                    <input type="text" id="chart_no" class="form-control intm-input" 
                           value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():"" %>">
                    <p class="intm-alert fieldAlert hide" id="chartNoValidation">Please Enter Chart No.</p>
                </div>
                <div class="col-md-4">
                    <label for="notice_file" class="intm-label">Upload Notice:</label>
                    <input name="<portlet:namespace/>notice_file" type="file" id="notice_file" 
                           class="form-control intm-input" accept="application/pdf" multiple="">
                </div>
                <% if (Validator.isNotNull(documentName) && Validator.isNotNull(data.getIntmSingleNoticeId())) { %>
                    <div class="col-md-4">
					    <label for="intm-file-name" class="intm-label">Uploaded Document</label>
					    <div class="intm-file-details">
					        <span id="intm-file-name" class="intm-file-name"><%= documentName %></span>
					        <a href="<%= documentFileUrl %>" download="<%= documentName %>" class="intm-download-btn">Download</a>
					    </div>
					</div>

                <% } %>
                 <div class="col-md-4 d-flex flex-column">
                    <label for="pnt" class="intm-label me-2">P & T</label>
                    <input type="checkbox" name="pnt" id="pnt" class="form-check-input intm-checkbox" value="pnt">
                </div>
            </div>
            <div class="btn-outer-here">
                    <button type="button" id="submit" class="btn intm-btn intm-btn-primary" 
                            onClick="intmSignleNoticeData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmSingleNoticeId())?data.getIntmSingleNoticeId():""%>');" name="submit">
                        <% if (data == null) { %> Save <% } else { %> Update <% } %>
                    </button>
                    <% if (data != null) { %>
                        <button type="button" class="btn intm-btn intm-btn-secondary" id="intmSingleNoticeDataCancle">
                            Cancel
                        </button>
                    <% } %>
                </div>
        </form>
    </div>
</div>



<script>
/* for fetch the value from jQuery for backend code by ritika thapliyal*/
function intmSignleNoticeData(intmSingleNoticeId){
	year= $("#bi_year").val();
	edition= $("#bimonth_id").val();
	noticeNum= $("#notice_no").val();
	if($('#pnt').is(':checked')){
	        var checkboxStateOfPandT = 'checked';
	}else{
		var checkboxStateOfPandT = 'unChecked';
	}
	oldNoticeNum= $("#old_notice_num").val();
	chartNum= $("#chart_no").val();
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
		$("#bimonth_id").focus();
		submitForm= false;
	}else{
		$("#editionValidation").addClass("hide");
	}
	if(!noticeNum){
		$("#noticeNoValidation").removeClass("hide");
		$("#notice_no").focus();
		submitForm= false;
	}else{
		$("#noticeNoValidation").addClass("hide");
	}
	if(!chartNum){
		$("#chartNoValidation").removeClass("hide");
		$("#chart_no").focus();
		submitForm= false;
	}else{
		$("#chartNoValidation").addClass("hide");
	}
	if(submitForm){
	$.ajax({
	   type: "POST",
	   url: "${intmSignleNoticeDataUrl}",
	   data : {
		   "<portlet:namespace/>year": year,
 		   "<portlet:namespace/>edition": edition,
 		   "<portlet:namespace/>noticeNum": noticeNum,
 		   "<portlet:namespace/>checkboxStateOfPandT": checkboxStateOfPandT,
 		   "<portlet:namespace/>oldNoticeNum": oldNoticeNum,
 		   "<portlet:namespace/>chartNum": chartNum,
		   "<portlet:namespace/>intmSingleNoticeId": intmSingleNoticeId,
	   },
	   success: function (data) {
		   var result = data.APP_DATA;
	    	var intmSingleNoticeId = result["intmSingleNoticeId"];
	        $(".add-new-button").removeClass("hide");
	   		$(".postbox-intm-single-notices-form").addClass("hide");
	   		$(".table-nowrap").removeClass("hide");
	   		uplaodDocumentInIntmMonth('notice_file','Intm Sigle Notice Supported Documents',intmSingleNoticeId)
	    },});
}}

/*save file in document and media folder and fetch the value from jQuery of the forms field for backend code by ritika thapliyal*/
function uplaodDocumentInIntmMonth(fileID,folderName,intmSingleNoticeId){
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInIntmSingleNoticeUrl}",
        dataType: 'text',
        data: {
           "<portlet:namespace/>fileID": fileID,
           "<portlet:namespace/>command": "fileUpload",
           "<portlet:namespace/>folderName": folderName,
           "<portlet:namespace/>intmSingleNoticeId": intmSingleNoticeId,
       },
       	async: false,
        success: function (data, status) {
   		   window.location.reload();
        },
        error: function (data, status, e) {
        }
    });
}
        function getEditionByYear(){
        	debugger;
        	var yearSel = $("#bi_year").val();
        	console.log("yearSel-------------"+yearSel);
            $
            .ajax({
                type : "POST",
                url : "${getEditionByYearUrl}",
                data : {
                    "<portlet:namespace/>yearSel" : yearSel,
                },
                success : function(data) {
                    var selEdition = "<%=selectedEdition%>";
                	var editions = data.edition;
                	$("#bimonth_id").html("");
                	for(i=0;i<editions.length;i++){
                	    var temp = editions[i].split(":");
                	    if(selEdition == temp[0]){
                	       $("#bimonth_id").append("<option value='"+ temp[0] +"' selected >"+ temp[1]+ "</option> ");
                	    }else{
                	        $("#bimonth_id").append("<option value='"+ temp[0] +"' >"+ temp[1]+ "</option> ");
                	    }

                	}
                },
                error : function(data) {
                },
            });
        }
        $("#intmSingleNoticeDataCancle").click(function () {
        	window.location.reload();
        });
     
	$("#pnt").click(function() {
		if ($('#pnt').is(':checked')) {
			var checkboxStateOfPandT = 'checked';
			console.log('Checkbox is checked. State: ' + checkboxStateOfPandT);
			$(".old_notice_num").removeClass("hide");
		} else {
			var checkboxStateOfPandT = 'unChecked';
			$(".old_notice_num").addClass("hide");
			console.log('Checkbox is checked. State: ' + checkboxStateOfPandT);
		}
	});
</script>