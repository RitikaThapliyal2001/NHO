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
    .nho-btn-group{
    gap:10px;        
    }
</style>
    <div id="intm_notice_form_meta_box" class="postbox-intm-single-notices-form">
        <h2 class="hndle heading-color py-3">Intm Single Notice</h2>
        <div class="inside">
            <form id="intmSingleNoticesForm" class="intm-single-notices-form">
                <div class="row">
                    <div class="col-md-4">
                        <label for="bi_year">Year*</label>
                        <select name="bi_year" id="bi_year" onchange="getEditionByYear()" required>
                            <option>Choose Year</option>
                            <%
                            List<String> distinctyears = IntmMonthlyReportLocalServiceUtil.getDistinctYears();
                            for(String year : distinctyears){%>
                                <option value="<%=year%>" <%=data!=null &&data.getYear().equals(year)?"selected":""%>><%=year%></option>
                            <%}%>
                        </select>
                        <p class="tab-form-sub-heading fieldAlert hide" id="yearValidation" style="color: red;">Please Enter Notice NO.</p>
                    </div>
                    <div class="col-md-4">
                        <label for="bimonth_id">Edition*</label>
                        <select name="bimonth_id" id="bimonth_id">
                        </select>
                        <p class="tab-form-sub-heading fieldAlert hide" id="editionValidation" style="color: red;">Please Enter Notice NO.</p>
                    </div>
                    <div class="col-md-4">
                        <label for="notice_no">Notice No:</label>
                        <input name="notice_no" type="text" id="notice_no" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNoticeNum())?data.getNoticeNum():"" %>">
                         <p class="tab-form-sub-heading fieldAlert hide" id="noticeNoValidation" style="color: red;">Please Enter Notice NO.</p>
                        <label for="P_&_T">P & T</label>
                        <input type="checkbox" name="pnt" id="pnt" value="pnt">
                    </div>
                    <div class="col-md-6 old_notice_num hide">
                        <label>Please enter Old Notice Details</label>
                         <input type="text" id="old_notice_num" value="">
                    </div>
                    <div class="col-md-6">
                        <label for="chart_no">Chart No.:</label>
                        <input type="text" id="chart_no" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getChartNum())?data.getChartNum():"" %>">
                       <p class="tab-form-sub-heading fieldAlert hide" id="chartNoValidation" style="color: red;">Please Enter Chart No.</p>
                    </div>
                    <div class="col-md-6">
                        <label for="notice_file">Upload Notice:</label>
                        <input name="<portlet:namespace/>notice_file" type="file" id="notice_file" accept="application/pdf"  multiple="">
                    </div>
                     <%if (Validator.isNotNull(documentName) && Validator.isNotNull(data.getIntmSingleNoticeId())){%>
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
				 <%if(data==null){ %>
				<button type="button" id="submit"  class="btn btn-primary sub" onClick="intmSignleNoticeData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmSingleNoticeId())?data.getIntmSingleNoticeId():""%>');" name="submit">
					Save
				</button>
				<%}if(data!=null){ %>
				<button type="button" id="submit"  class="btn btn-primary sub" onClick="intmSignleNoticeData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmSingleNoticeId())?data.getIntmSingleNoticeId():""%>');" name="submit">
					Update
				</button>
		        <button type="button" class="btn btn-primary sub" id="intmSingleNoticeDataCancle">
				 Cancel
			    </button>
			    <%} %>
			</div>
			</div>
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