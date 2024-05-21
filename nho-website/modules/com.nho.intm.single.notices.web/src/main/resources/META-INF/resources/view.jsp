<%@ include file="/init.jsp" %>
<portlet:resourceURL var="uplaodDocumentInIntmSingleNoticeUrl" id="/upload/doc/in/intm/single/notice"></portlet:resourceURL>
<div class="add-new-button">
<h2>INTM Single Notice <button type="button" id="add-new">Add new</button></h2>
</div>
<%@ include file="/table.jsp" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>INTM Monthly Data Form</title>
<style>
    .postbox-intm-single-notices-form{
        border: 1px solid #ccc;
    }

.intm-single-notices-form {
    margin: 20px auto;
    padding: 20px;
    border-radius: 5px;
}

.intm-single-notices-form .form-field {
    margin-bottom: 15px;
}

.intm-single-notices-form label {
    font-weight: bold;
}

.intm-single-notices-form select,
.intm-single-notices-form input[type="text"],
.intm-single-notices-form input[type="file"] {
    width: calc(100% - 10px);
    padding: 8px;
    font-size: 16px;
    border: 1px solid #ccc;
    border-radius: 5px;
}

.intm-single-notices-form input[type="text"]:focus,
.intm-single-notices-form select:focus,
.intm-single-notices-form input[type="file"]:focus {
    border-color: #007cba;
    box-shadow: 0 0 0 1px #007cba;
    outline: 2px solid transparent;
}

.button-primary {
    display: inline-block;
    margin-top: 20px;
    padding: 10px 20px;
    font-size: 16px;
    background-color: #007cba;
    color: #fff;
    border: none;
    border-radius: 5px;
    cursor: pointer;
}

.button-primary:hover {
    background-color: #005f85;
}

</style>
</head>
<body>
    <div id="intm_notice_form_meta_box" class="postbox-intm-single-notices-form hide">
        <h2 class="hndle"><span>Chart Data</span></h2>
        <div class="inside">
            <form id="intmSingleNoticesForm" class="intm-single-notices-form">
                <table cellspacing="2" cellpadding="5" style="width: 100%;" class="form-table">
                    <tbody>
                        <tr class="form-field">
                            <th><label for="bi_year">Year</label></th>
                            <td>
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
                            </td>
                            <th><label for="bimonth_id">Edition</label></th>
                            <td>
                                <span id="ntc"><select name="bimonth_id" id="bimonth_id">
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
                                </select></span>
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th><label for="notice_no">Notice No:</label></th>
                            <td>
                                <input name="notice_no" type="text" id="notice_no" value="079">
                                <input type="checkbox" name="pnt" id="pnt" value="1">P & T
                            </td>
                            <th><label>Old Notice Details</label></th>
                            <td>
                                <fieldset id="oldnoticebox" style="display:none;">
                                    <div><label>Notice No: </label><input type="text" name="pnt_old" id="pnt_old"></div>
                                    <div id="notice_log"></div>
                                </fieldset>
                            </td>
                        </tr>
                        <tr class="form-field">
                            <th><label for="chart_no">Chart No.:</label></th>
                            <td>
                                <input type="text" id="chart_no">
                                <div id="log"></div>
                            </td>
                            <th><label for="notice_file">Upload Notice:</label></th>
                            <td>
                                <input name="<portlet:namespace/>notice_file" type="file" id="notice_file" accept="application/pdf"  multiple="">

                            </td>
                        </tr>
                    </tbody>
                </table>
                <input type="submit" value="Save" id="submit" class="button-primary" onClick="uplaodDocumentInIntmMonth('notice_file','Intm Sigle Notice Supported Documents')" name="submit">
            </form>
        </div>
    </div>
</body>
</html>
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