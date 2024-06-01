<%@page import="com.liferay.portal.kernel.util.Validator"%>
<%@page import="com.nho.service.model.IntmSingleNotice"%>
<%@ include file="/init.jsp" %>
<portlet:resourceURL var="intmSignleNoticeDataUrl" id="/intm/single/notice"></portlet:resourceURL>
<portlet:resourceURL var="uplaodDocumentInIntmSingleNoticeUrl" id="/upload/doc/in/intm/single/notice"></portlet:resourceURL>
<%
IntmSingleNotice data=null;
if(Validator.isNotNull(request.getAttribute("data"))){
	data=(IntmSingleNotice)request.getAttribute("data");
} %>
    <div id="intm_notice_form_meta_box" class="postbox-intm-single-notices-form">
        <h2 class="hndle heading-color py-3">Chart Data</h2>
        <div class="inside">
            <form id="intmSingleNoticesForm" class="intm-single-notices-form">
                <div class="row">
                    <div class="col-md-6">
                        <label for="bi_year">Year*</label>
                        <select name="bi_year" id="bi_year" onchange="show_notice(this.value)" required>
                            <option value="" hidden="">Select Year</option>
                            <option value="2024"<%=data!=null &&data.getYear().equals("2024")?"selected":""%>>2024</option>
                            <option value="2023"<%=data!=null &&data.getYear().equals("2023")?"selected":""%>>2023</option>
                            <option value="2022"<%=data!=null &&data.getYear().equals("2022")?"selected":""%>>2022</option>
                            <option value="2021"<%=data!=null &&data.getYear().equals("2021")?"selected":""%>>2021</option>
                            <option value="2020"<%=data!=null &&data.getYear().equals("2020")?"selected":""%>>2020</option>
                            <option value="2019"<%=data!=null &&data.getYear().equals("2019")?"selected":""%>>2019</option>
                            <option value="2018"<%=data!=null &&data.getYear().equals("2018")?"selected":""%>>2018</option>
                            <option value="2017"<%=data!=null &&data.getYear().equals("2017")?"selected":""%>>2017</option>
                        </select>
                        <p class="tab-form-sub-heading fieldAlert hide" id="yearValidation" style="color: red;">Please Select Year</p>
                    </div>
                    <div class="col-md-6">
                        <label for="bimonth_id">Edition*</label>
                        <select name="bimonth_id" id="bimonth_id">
                        <option value="" hidden="">Select Edition</option>
                            <option value="549"<%=data!=null &&data.getYear().equals("2024")?"selected":""%>>1/2017</option>
                                <option value="550"<%=data!=null &&data.getEdition().equals("550")?"selected":""%>>2/2017</option>
                                <option value="551"<%=data!=null &&data.getEdition().equals("551")?"selected":""%>>3/2017</option>
                                <option value="552"<%=data!=null &&data.getEdition().equals("552")?"selected":""%>>4/2017</option>
                                <option value="553"<%=data!=null &&data.getEdition().equals("553")?"selected":""%>>5/2017</option>
                                <option value="554"<%=data!=null &&data.getEdition().equals("554")?"selected":""%>>6/2017</option>
                                <option value="555"<%=data!=null &&data.getEdition().equals("555")?"selected":""%>>7/2017</option>
                                <option value="556"<%=data!=null &&data.getEdition().equals("556")?"selected":""%>>8/2017</option>
                                <option value="558"<%=data!=null &&data.getEdition().equals("558")?"selected":""%>>9/2017</option>
                                <option value="559"<%=data!=null &&data.getEdition().equals("559")?"selected":""%>>10/2017</option>
                                <option value="560"<%=data!=null &&data.getEdition().equals("560")?"selected":""%>>11/2017</option>
                                <option value="561"<%=data!=null &&data.getEdition().equals("561")?"selected":""%>>12/2017</option>
                                <option value="562"<%=data!=null &&data.getEdition().equals("562")?"selected":""%>>13/2017</option>
                                <option value="563"<%=data!=null &&data.getEdition().equals("563")?"selected":""%>>14/2017</option>
                                <option value="564"<%=data!=null &&data.getEdition().equals("564")?"selected":""%>>15/2017</option>
                        </select>
                        <p class="tab-form-sub-heading fieldAlert hide" id="editionValidation" style="color: red;">Please Select Edition</p>
                    </div>
                    <div class="col-md-6">
                        <label for="notice_no">Notice No:</label>
                        <input name="notice_no" type="text" id="notice_no" value="<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getNoticeNum())?data.getNoticeNum():"" %>">
                         <p class="tab-form-sub-heading fieldAlert hide" id="noticeNoValidation" style="color: red;">Please Enter Notice NO.</p>
                        <input type="checkbox" name="pnt" id="pnt" value="1">P & T
                    </div>
                    <div class="col-md-6">
                        <label>Old Notice Details</label>
                        <fieldset id="oldnoticebox" style="display:none;">
                            <div><label>Notice No: </label><input type="text" name="pnt_old" id="pnt_old"></div>
                            <div id="notice_log"></div>
                        </fieldset>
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
                </div>
                <div class="col-md-6">
					<div class="d-flex align-items-center h-100">
					<button type="button" id="submit"  class="btn btn-primary sub" onClick="intmSignleNoticeData('<%=Validator.isNotNull(data)&&Validator.isNotNull(data.getIntmSingleNoticeId())?data.getIntmSingleNoticeId():""%>');" name="submit">
						save
					</button>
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
</script>