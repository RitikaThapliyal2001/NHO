<%@ include file="/init.jsp" %>
<portlet:resourceURL var="intmMothlyDataUrl" id="/intm/monthly/data"></portlet:resourceURL>
<portlet:resourceURL var="uplaodDocumentInIntmMonthUrl" id="/upload/document/in/intm/month"></portlet:resourceURL>
<div class="add-new-button  d-flex justify-content-between mb-2">
<h2 class="heading-color"></h2>>INTM Monthly Data </h2>
<button class="btn btn-primary" type="button" id="add-new">Add new</button>
</div>
<%@ include file="/table.jsp" %>
            <div class="INTM-Monthly-Data postbox hide">
                <h2 class="hndle"><span>INTM Monthly Data</span></h2>
                <div class="inside">
                    <form class="intmData">
                        <div class="row">
                            <div class="col-md-6">
                                <label for="bi_year">Year</label>
                                <select name="bi_year" id="bi_year" required="">
                                    <option>Select Year</option>
                                    <option value="2024">2024</option>
                                    <option value="2023">2023</option>
                                    <option value="2022">2022</option>
                                    <option value="2021">2021</option>
                                    <option value="2020">2020</option>
                                    <option value="2019">2019</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label for="edition">Edition</label>
                                <select name="edition" id="edition">
                                    <option value="1">1</option>
                                    <option value="2">2</option>
                                    <option value="3">3</option>
                                    <option value="4">4</option>
                                    <option value="5">5</option>
                                    <option value="6">6</option>
                                </select>
                            </div>
                            <div class="col-md-6">
                                <label for="bimonth_file">File Upload</label>
                                <input id="file_upload_bimonth" name="<portlet:namespace/>file_upload_bimonth" type="file" value="" class="code" placeholder="File Upload" multiple="">
                            </div>
                            <div class="col-md-6">
                                <div class="d-flex align-items-center h-100">
                                <button type="submit" value="Save" id="submit" class="btn btn-primary" onClick="intmMonthlyData();uplaodDocumentInIntmMonth('file_upload_bimonth','Intm Monthly Supported Documents');" name="submit">Save</button>
                            </div>
                            </div>


                        </div>
                </div>
            </form>

<script>
/*for fetch the value from jQuery for backend code by ritika thapliyal*/
function intmMonthlyData(){
	secureuri: false,
	fileID='file_upload_bimonth';
	year= $("#bi_year").val();
	edition= $("#edition").val();
	fileElementId: fileID,
	$.ajaxFileUpload({
	   type: "POST",
	   url: "${intmMothlyDataUrl}",
	   /* dataType: 'text', */
	   data: {
		   "<portlet:namespace/>year": year,
		   "<portlet:namespace/>edition": edition,
		   /* "<portlet:namespace/>command": fileUpload, */
		   "<portlet:namespace/>fileID": fileID,
	   },
	   success: function (data) {
	       $(".add-new-button").removeClass("hide");
		   $(".INTM-Monthly-Data").addClass("hide");
		   $(".table-nowrap").removeClass("hide");
		   window.location.reload();
	    },});
}

/*save file in document and media folder code by ritika thapliyal*/
function uplaodDocumentInIntmMonth(fileID,folderName){
	year= $("#bi_year").val();
	edition= $("#edition").val();
    $.ajaxFileUpload({
        secureuri: false,
        method: "POST",
        fileElementId: fileID,
        url: "${uplaodDocumentInIntmMonthUrl}",
        dataType: 'text',
        data: {
        	"<portlet:namespace/>year": year,
  		    "<portlet:namespace/>edition": edition,
            "<portlet:namespace/>fileID": fileID,
            "<portlet:namespace/>command": "fileUpload",
            "<portlet:namespace/>folderName": folderName,
       },
       	async: false,
        success: function (data, status) {
        },
        error: function (data, status, e) {
        }
    });
}

/*for show form in the click of add button and code by ritika thapliyal*/
$("#add-new").click(function () {
	$(".table-nowrap").addClass("hide");
	$(".INTM-Monthly-Data").removeClass("hide");
	$(".add-new-button").addClass("hide");
});
</script>