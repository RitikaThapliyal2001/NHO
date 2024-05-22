<%@ include file="/init.jsp" %>
<portlet:resourceURL var="uplaodDocumentInIntmSingleNoticeUrl" id="/upload/doc/in/intm/single/notice"></portlet:resourceURL>
<div class="add-new-button d-flex justify-content-between mb-2 ">
<h2 class="heading-color">INTM Single Notice </h2>
<button class="btn btn-primary" type="button" id="add-new">Add new</button>
</div>
<%@ include file="/table.jsp" %>

    <div id="intm_notice_form_meta_box" class="postbox-intm-single-notices-form hide">
        <h2 class="hndle"><span>Chart Data</span></h2>
        <div class="inside">
            <form id="intmSingleNoticesForm" class="intm-single-notices-form">
                <div class="row">
                    <div class="col-md-6">
                        <label for="bi_year">Year</label>
                        <select name="bi_year" id="bi_year" onchange="show_notice(this.value)" required>
                            <option>Choose Year</option>
                            <option value="2024">2024</option>
                            <option value="2023">2023</option>
                            <option value="2022">2022</option>
                            <option value="2021">2021</option>
                            <option value="2020">2020</option>
                            <option value="2019">2019</option>
                            <option value="2018">2018</option>
                            <option value="2017">2017</option>
                        </select>
                    </div>
                    <div class="col-md-6">
                        <label for="bimonth_id">Edition</label>
                        <select name="bimonth_id" id="bimonth_id">
                            <option value="549">1/2017</option>
                                <option value="550">2/2017</option>
                                <option value="551">3/2017</option>
                                <option value="552">4/2017</option>
                                <option value="553">5/2017</option>
                                <option value="554">6/2017</option>
                                <option value="555">7/2017</option>
                                <option value="556">8/2017</option>
                                <option value="558">9/2017</option>
                                <option value="559">10/2017</option>
                                <option value="560">11/2017</option>
                                <option value="561">12/2017</option>
                                <option value="562">13/2017</option>
                                <option value="563">14/2017</option>
                                <option value="564">15/2017</option>
                        </select>
                    </div>
                    <div class="col-md-6">
                        <label for="notice_no">Notice No:</label>
                        <input name="notice_no" type="text" id="notice_no" value="079">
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
                        <input type="text" id="chart_no">
                    </div>
                    <div class="col-md-6">
                        <label for="notice_file">Upload Notice:</label>
                        <input name="<portlet:namespace/>notice_file" type="file" id="notice_file" accept="application/pdf"  multiple="">
                    </div>
                </div>
                <div class="col-md-6">
					<div class="d-flex align-items-center h-100">
					<button type="button" id="submit"  class="btn btn-primary sub" onClick="uplaodDocumentInIntmMonth('notice_file','Intm Sigle Notice Supported Documents')" name="submit">
						save
					</button>
				</div>
				   </div>
            </form>
        </div>
    </div>

<script>
/*for fetch the value from jQuery for backend ritika thapliyal*/
/* function intmSingleNoticeData(){
	year= $("#bi_year").val();
	edition= $("#bimonth_id").val();
	noticeNum= $("#notice_no").val();
	chartNum= $("#chart_no").val();
	 $.ajax({
	   type: "POST",
	   url: "${intmSigleNoticeDataUrl}",
	   data: {
		   "<portlet:namespace/>year": year,
		   "<portlet:namespace/>edition": edition,
		   "<portlet:namespace/>noticeNum": noticeNum,
		   "<portlet:namespace/>chartNum": chartNum,
	   },
	   success: function (data) {
		   $(".add-new-button").removeClass("hide");
		   $(".postbox-intm-single-notices-form").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
	    },});
} */



/*save file in document and media folder and fetch the value from jQuery of the forms field for backend code by ritika thapliyal*/
function uplaodDocumentInIntmMonth(fileID,folderName){
	year= $("#bi_year").val();
	edition= $("#bimonth_id").val();
	noticeNum= $("#notice_no").val();
	chartNum= $("#chart_no").val();
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInIntmSingleNoticeUrl}",
        dataType: 'text',
        data: {
           "<portlet:namespace/>year": year,
 		   "<portlet:namespace/>edition": edition,
 		   "<portlet:namespace/>noticeNum": noticeNum,
 		   "<portlet:namespace/>chartNum": chartNum,
           "<portlet:namespace/>fileID": fileID,
           "<portlet:namespace/>command": "fileUpload",
           "<portlet:namespace/>folderName": folderName,
       },
       	async: false,
        success: function (data, status) {
           $(".add-new-button").removeClass("hide");
   		   $(".postbox-intm-single-notices-form").addClass("hide");
   		   $(".table-nowrap").removeClass("hide");
   		   window.location.reload();
        },
        error: function (data, status, e) {
        }
    });
}

/*for show form in the click of add button and code by ritika thapliyal*/
$("#add-new").click(function () {
	$(".table-nowrap").addClass("hide");
	$(".postbox-intm-single-notices-form").removeClass("hide");
	$(".add-new-button").addClass("hide");
});
</script>